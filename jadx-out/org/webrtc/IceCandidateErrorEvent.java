package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class IceCandidateErrorEvent {
    public final java.lang.String address;
    public final int errorCode;
    public final java.lang.String errorText;
    public final int port;
    public final java.lang.String url;

    @org.webrtc.CalledByNative
    public IceCandidateErrorEvent(java.lang.String str, int i9, java.lang.String str2, int i10, java.lang.String str3) {
        this.address = str;
        this.port = i9;
        this.url = str2;
        this.errorCode = i10;
        this.errorText = str3;
    }
}
