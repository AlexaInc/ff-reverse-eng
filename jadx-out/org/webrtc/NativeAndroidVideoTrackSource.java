package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
class NativeAndroidVideoTrackSource {
    private final long nativeAndroidVideoTrackSource;

    public NativeAndroidVideoTrackSource(long j9) {
        this.nativeAndroidVideoTrackSource = j9;
    }

    @org.webrtc.CalledByNative
    static org.webrtc.VideoProcessor.FrameAdaptationParameters createFrameAdaptationParameters(int i9, int i10, int i11, int i12, int i13, int i14, long j9, boolean z9) {
        return new org.webrtc.VideoProcessor.FrameAdaptationParameters(i9, i10, i11, i12, i13, i14, j9, z9);
    }

    private static native org.webrtc.VideoProcessor.FrameAdaptationParameters nativeAdaptFrame(long j9, int i9, int i10, int i11, long j10);

    private static native void nativeAdaptOutputFormat(long j9, int i9, int i10, java.lang.Integer num, int i11, int i12, java.lang.Integer num2, java.lang.Integer num3);

    private static native void nativeOnFrameCaptured(long j9, int i9, long j10, org.webrtc.VideoFrame.Buffer buffer);

    private static native void nativeSetIsScreencast(long j9, boolean z9);

    private static native void nativeSetState(long j9, boolean z9);

    public org.webrtc.VideoProcessor.FrameAdaptationParameters adaptFrame(org.webrtc.VideoFrame videoFrame) {
        return nativeAdaptFrame(this.nativeAndroidVideoTrackSource, videoFrame.getBuffer().getWidth(), videoFrame.getBuffer().getHeight(), videoFrame.getRotation(), videoFrame.getTimestampNs());
    }

    public void adaptOutputFormat(org.webrtc.VideoSource.AspectRatio aspectRatio, java.lang.Integer num, org.webrtc.VideoSource.AspectRatio aspectRatio2, java.lang.Integer num2, java.lang.Integer num3) {
        nativeAdaptOutputFormat(this.nativeAndroidVideoTrackSource, aspectRatio.width, aspectRatio.height, num, aspectRatio2.width, aspectRatio2.height, num2, num3);
    }

    public void onFrameCaptured(org.webrtc.VideoFrame videoFrame) {
        nativeOnFrameCaptured(this.nativeAndroidVideoTrackSource, videoFrame.getRotation(), videoFrame.getTimestampNs(), videoFrame.getBuffer());
    }

    public void setIsScreencast(boolean z9) {
        nativeSetIsScreencast(this.nativeAndroidVideoTrackSource, z9);
    }

    public void setState(boolean z9) {
        nativeSetState(this.nativeAndroidVideoTrackSource, z9);
    }
}
