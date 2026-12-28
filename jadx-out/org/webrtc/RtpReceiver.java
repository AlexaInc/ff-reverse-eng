package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RtpReceiver {
    private org.webrtc.MediaStreamTrack cachedTrack;
    private long nativeObserver;
    private long nativeRtpReceiver;

    public interface Observer {
        @org.webrtc.CalledByNative("Observer")
        void onFirstPacketReceived(org.webrtc.MediaStreamTrack.MediaType mediaType);
    }

    @org.webrtc.CalledByNative
    public RtpReceiver(long j9) {
        this.nativeRtpReceiver = j9;
        this.cachedTrack = org.webrtc.MediaStreamTrack.createMediaStreamTrack(nativeGetTrack(j9));
    }

    private void checkRtpReceiverExists() {
        if (this.nativeRtpReceiver == 0) {
            throw new java.lang.IllegalStateException("RtpReceiver has been disposed.");
        }
    }

    private static native java.lang.String nativeGetId(long j9);

    private static native org.webrtc.RtpParameters nativeGetParameters(long j9);

    private static native long nativeGetTrack(long j9);

    private static native void nativeSetFrameDecryptor(long j9, long j10);

    private static native long nativeSetObserver(long j9, org.webrtc.RtpReceiver.Observer observer);

    private static native void nativeUnsetObserver(long j9, long j10);

    public void SetObserver(org.webrtc.RtpReceiver.Observer observer) {
        checkRtpReceiverExists();
        long j9 = this.nativeObserver;
        if (j9 != 0) {
            nativeUnsetObserver(this.nativeRtpReceiver, j9);
        }
        this.nativeObserver = nativeSetObserver(this.nativeRtpReceiver, observer);
    }

    @org.webrtc.CalledByNative
    public void dispose() {
        checkRtpReceiverExists();
        this.cachedTrack.dispose();
        long j9 = this.nativeObserver;
        if (j9 != 0) {
            nativeUnsetObserver(this.nativeRtpReceiver, j9);
            this.nativeObserver = 0L;
        }
        org.webrtc.JniCommon.nativeReleaseRef(this.nativeRtpReceiver);
        this.nativeRtpReceiver = 0L;
    }

    long getNativeRtpReceiver() {
        checkRtpReceiverExists();
        return this.nativeRtpReceiver;
    }

    public org.webrtc.RtpParameters getParameters() {
        checkRtpReceiverExists();
        return nativeGetParameters(this.nativeRtpReceiver);
    }

    public java.lang.String id() {
        checkRtpReceiverExists();
        return nativeGetId(this.nativeRtpReceiver);
    }

    public void setFrameDecryptor(org.webrtc.FrameDecryptor frameDecryptor) {
        checkRtpReceiverExists();
        nativeSetFrameDecryptor(this.nativeRtpReceiver, frameDecryptor.getNativeFrameDecryptor());
    }

    public org.webrtc.MediaStreamTrack track() {
        return this.cachedTrack;
    }
}
