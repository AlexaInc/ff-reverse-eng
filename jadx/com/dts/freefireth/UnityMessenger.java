package com.dts.freefireth;

import com.garena.unity.webview.IUnityMessenger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class UnityMessenger implements IUnityMessenger {
    private static UnityMessenger _I;

    UnityMessenger() {
    }

    public static UnityMessenger I() {
        if (_I == null) {
            _I = new UnityMessenger();
        }
        return _I;
    }

    @Override // com.garena.unity.webview.IUnityMessenger
    public void Send(String str, String str2, String str3) {
        FFMainActivity.FFSendToUnity(str, str2, str3);
    }
}
