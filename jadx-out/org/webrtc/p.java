package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract /* synthetic */ class p {
    public static void a(org.webrtc.VideoProcessor videoProcessor, org.webrtc.VideoFrame videoFrame, org.webrtc.VideoProcessor.FrameAdaptationParameters frameAdaptationParameters) {
        org.webrtc.VideoFrame b9 = b(videoFrame, frameAdaptationParameters);
        if (b9 != null) {
            videoProcessor.onFrameCaptured(b9);
            b9.release();
        }
    }

    public static org.webrtc.VideoFrame b(org.webrtc.VideoFrame videoFrame, org.webrtc.VideoProcessor.FrameAdaptationParameters frameAdaptationParameters) {
        if (frameAdaptationParameters.drop) {
            return null;
        }
        return new org.webrtc.VideoFrame(videoFrame.getBuffer().cropAndScale(frameAdaptationParameters.cropX, frameAdaptationParameters.cropY, frameAdaptationParameters.cropWidth, frameAdaptationParameters.cropHeight, frameAdaptationParameters.scaleWidth, frameAdaptationParameters.scaleHeight), videoFrame.getRotation(), frameAdaptationParameters.timestampNs);
    }
}
