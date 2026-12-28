package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class VideoSource extends org.webrtc.MediaSource {
    private final org.webrtc.CapturerObserver capturerObserver;
    private boolean isCapturerRunning;
    private final org.webrtc.NativeAndroidVideoTrackSource nativeAndroidVideoTrackSource;
    private org.webrtc.VideoProcessor videoProcessor;
    private final java.lang.Object videoProcessorLock;

    public static class AspectRatio {
        public static final org.webrtc.VideoSource.AspectRatio UNDEFINED = new org.webrtc.VideoSource.AspectRatio(0, 0);
        public final int height;
        public final int width;

        public AspectRatio(int i9, int i10) {
            this.width = i9;
            this.height = i10;
        }
    }

    public VideoSource(long j9) {
        super(j9);
        this.videoProcessorLock = new java.lang.Object();
        this.capturerObserver = new org.webrtc.CapturerObserver() { // from class: org.webrtc.VideoSource.1
            public void onCapturerStarted(boolean z9) {
                org.webrtc.VideoSource.this.nativeAndroidVideoTrackSource.setState(z9);
                synchronized (org.webrtc.VideoSource.this.videoProcessorLock) {
                    try {
                        org.webrtc.VideoSource.this.isCapturerRunning = z9;
                        if (org.webrtc.VideoSource.this.videoProcessor != null) {
                            org.webrtc.VideoSource.this.videoProcessor.onCapturerStarted(z9);
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            }

            public void onCapturerStopped() {
                org.webrtc.VideoSource.this.nativeAndroidVideoTrackSource.setState(false);
                synchronized (org.webrtc.VideoSource.this.videoProcessorLock) {
                    try {
                        org.webrtc.VideoSource.this.isCapturerRunning = false;
                        if (org.webrtc.VideoSource.this.videoProcessor != null) {
                            org.webrtc.VideoSource.this.videoProcessor.onCapturerStopped();
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            }

            public void onFrameCaptured(org.webrtc.VideoFrame videoFrame) {
                org.webrtc.VideoProcessor.FrameAdaptationParameters adaptFrame = org.webrtc.VideoSource.this.nativeAndroidVideoTrackSource.adaptFrame(videoFrame);
                synchronized (org.webrtc.VideoSource.this.videoProcessorLock) {
                    try {
                        if (org.webrtc.VideoSource.this.videoProcessor != null) {
                            org.webrtc.VideoSource.this.videoProcessor.onFrameCaptured(videoFrame, adaptFrame);
                            return;
                        }
                        org.webrtc.VideoFrame b9 = org.webrtc.p.b(videoFrame, adaptFrame);
                        if (b9 != null) {
                            org.webrtc.VideoSource.this.nativeAndroidVideoTrackSource.onFrameCaptured(b9);
                            b9.release();
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.nativeAndroidVideoTrackSource = new org.webrtc.NativeAndroidVideoTrackSource(j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setVideoProcessor$0(org.webrtc.VideoFrame videoFrame) {
        this.nativeAndroidVideoTrackSource.onFrameCaptured(videoFrame);
    }

    private /* synthetic */ void lambda$setVideoProcessor$1(final org.webrtc.VideoFrame videoFrame) {
        runWithReference(new java.lang.Runnable() { // from class: org.webrtc.q
            @Override // java.lang.Runnable
            public final void run() {
                org.webrtc.VideoSource.this.lambda$setVideoProcessor$0(videoFrame);
            }
        });
    }

    public void adaptOutputFormat(int i9, int i10, int i11) {
        int max = java.lang.Math.max(i9, i10);
        int min = java.lang.Math.min(i9, i10);
        adaptOutputFormat(max, min, min, max, i11);
    }

    @Override // org.webrtc.MediaSource
    public void dispose() {
        setVideoProcessor(null);
        super.dispose();
    }

    public org.webrtc.CapturerObserver getCapturerObserver() {
        return this.capturerObserver;
    }

    long getNativeVideoTrackSource() {
        return getNativeMediaSource();
    }

    public void setIsScreencast(boolean z9) {
        this.nativeAndroidVideoTrackSource.setIsScreencast(z9);
    }

    public void setVideoProcessor(org.webrtc.VideoProcessor videoProcessor) {
        synchronized (this.videoProcessorLock) {
            try {
                org.webrtc.VideoProcessor videoProcessor2 = this.videoProcessor;
                if (videoProcessor2 != null) {
                    videoProcessor2.setSink(null);
                    if (this.isCapturerRunning) {
                        this.videoProcessor.onCapturerStopped();
                    }
                }
                this.videoProcessor = videoProcessor;
                if (videoProcessor != null) {
                    videoProcessor.setSink(new org.webrtc.VideoSink() { // from class: org.webrtc.r
                    });
                    if (this.isCapturerRunning) {
                        videoProcessor.onCapturerStarted(true);
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void adaptOutputFormat(int i9, int i10, int i11, int i12, int i13) {
        adaptOutputFormat(new org.webrtc.VideoSource.AspectRatio(i9, i10), java.lang.Integer.valueOf(i9 * i10), new org.webrtc.VideoSource.AspectRatio(i11, i12), java.lang.Integer.valueOf(i11 * i12), java.lang.Integer.valueOf(i13));
    }

    public void adaptOutputFormat(org.webrtc.VideoSource.AspectRatio aspectRatio, java.lang.Integer num, org.webrtc.VideoSource.AspectRatio aspectRatio2, java.lang.Integer num2, java.lang.Integer num3) {
        this.nativeAndroidVideoTrackSource.adaptOutputFormat(aspectRatio, num, aspectRatio2, num2, num3);
    }
}
