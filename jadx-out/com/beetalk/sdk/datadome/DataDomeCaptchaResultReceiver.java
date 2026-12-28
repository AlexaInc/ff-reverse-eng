package com.beetalk.sdk.datadome;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DataDomeCaptchaResultReceiver extends android.content.BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        android.content.Intent intent2 = new android.content.Intent("co.datadome.sdk.CAPTCHA_RESULT");
        if (intent.getExtras() != null) {
            intent2.putExtras(intent.getExtras());
        }
        w0.C3355a.b(context).d(intent2);
    }
}
