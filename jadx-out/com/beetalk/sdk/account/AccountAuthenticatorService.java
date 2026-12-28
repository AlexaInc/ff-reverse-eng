package com.beetalk.sdk.account;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AccountAuthenticatorService extends android.app.Service {
    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return new com.beetalk.sdk.account.a(this).getIBinder();
    }
}
