package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface AddIceObserver {
    @org.webrtc.CalledByNative
    void onAddFailure(java.lang.String str);

    @org.webrtc.CalledByNative
    void onAddSuccess();
}
