package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface VideoProcessor extends org.webrtc.CapturerObserver {

    public static class FrameAdaptationParameters {
        public final int cropHeight;
        public final int cropWidth;
        public final int cropX;
        public final int cropY;
        public final boolean drop;
        public final int scaleHeight;
        public final int scaleWidth;
        public final long timestampNs;

        public FrameAdaptationParameters(int i9, int i10, int i11, int i12, int i13, int i14, long j9, boolean z9) {
            this.cropX = i9;
            this.cropY = i10;
            this.cropWidth = i11;
            this.cropHeight = i12;
            this.scaleWidth = i13;
            this.scaleHeight = i14;
            this.timestampNs = j9;
            this.drop = z9;
        }
    }

    void onFrameCaptured(org.webrtc.VideoFrame videoFrame, org.webrtc.VideoProcessor.FrameAdaptationParameters frameAdaptationParameters);

    void setSink(org.webrtc.VideoSink videoSink);
}
