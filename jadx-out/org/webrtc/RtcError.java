package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RtcError {
    private final org.webrtc.RtcException error;

    private RtcError(org.webrtc.RtcException rtcException) {
        this.error = rtcException;
    }

    @org.webrtc.CalledByNative
    public static org.webrtc.RtcError error(@androidx.annotation.NonNull java.lang.String str) {
        return new org.webrtc.RtcError(new org.webrtc.RtcException(str));
    }

    @org.webrtc.CalledByNative
    public static org.webrtc.RtcError success() {
        return new org.webrtc.RtcError(null);
    }

    public boolean isError() {
        return this.error != null;
    }

    public boolean isSuccess() {
        return this.error == null;
    }

    public void throwError() {
        org.webrtc.RtcException rtcException = this.error;
        if (rtcException != null) {
            throw rtcException;
        }
    }

    public org.webrtc.RtcException error() {
        return this.error;
    }
}
