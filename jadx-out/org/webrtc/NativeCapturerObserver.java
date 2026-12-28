package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
class NativeCapturerObserver implements org.webrtc.CapturerObserver {
    private final org.webrtc.NativeAndroidVideoTrackSource nativeAndroidVideoTrackSource;

    @org.webrtc.CalledByNative
    public NativeCapturerObserver(long j9) {
        this.nativeAndroidVideoTrackSource = new org.webrtc.NativeAndroidVideoTrackSource(j9);
    }

    public void onCapturerStarted(boolean z9) {
        this.nativeAndroidVideoTrackSource.setState(z9);
    }

    public void onCapturerStopped() {
        this.nativeAndroidVideoTrackSource.setState(false);
    }

    public void onFrameCaptured(org.webrtc.VideoFrame videoFrame) {
        org.webrtc.VideoProcessor.FrameAdaptationParameters adaptFrame = this.nativeAndroidVideoTrackSource.adaptFrame(videoFrame);
        if (adaptFrame == null) {
            return;
        }
        org.webrtc.VideoFrame.Buffer cropAndScale = videoFrame.getBuffer().cropAndScale(adaptFrame.cropX, adaptFrame.cropY, adaptFrame.cropWidth, adaptFrame.cropHeight, adaptFrame.scaleWidth, adaptFrame.scaleHeight);
        this.nativeAndroidVideoTrackSource.onFrameCaptured(new org.webrtc.VideoFrame(cropAndScale, videoFrame.getRotation(), adaptFrame.timestampNs));
        cropAndScale.release();
    }
}
