package com.beetalk.sdk.datadome;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import w0.C2433a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DataDomeCaptchaResultReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intent intent2 = new Intent("co.datadome.sdk.CAPTCHA_RESULT");
        if (intent.getExtras() != null) {
            intent2.putExtras(intent.getExtras());
        }
        C2433a.b(context).d(intent2);
    }
}
