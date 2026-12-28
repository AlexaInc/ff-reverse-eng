package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface SdpObserver {
    @org.webrtc.CalledByNative
    void onCreateFailure(java.lang.String str);

    @org.webrtc.CalledByNative
    void onCreateSuccess(org.webrtc.SessionDescription sessionDescription);

    @org.webrtc.CalledByNative
    void onSetFailure(java.lang.String str);

    @org.webrtc.CalledByNative
    void onSetSuccess();
}
