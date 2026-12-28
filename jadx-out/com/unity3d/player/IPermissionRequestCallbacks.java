package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface IPermissionRequestCallbacks {
    void onPermissionDenied(java.lang.String str);

    void onPermissionDeniedAndDontAskAgain(java.lang.String str);

    void onPermissionGranted(java.lang.String str);
}
