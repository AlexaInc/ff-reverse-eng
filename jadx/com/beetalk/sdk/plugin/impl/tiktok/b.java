package com.beetalk.sdk.plugin.impl.tiktok;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b extends BroadcastReceiver {
    private f a() {
        return (f) com.beetalk.sdk.plugin.c.k().l("tiktok.share");
    }

    public static b b(Activity activity) {
        b bVar = new b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.aweme.opensdk.action.stay.in.dy");
        com.beetalk.sdk.exts.e.b(activity, bVar, intentFilter, true);
        return bVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        f a5 = a();
        if (intent == null || !TextUtils.equals(intent.getAction(), "com.aweme.opensdk.action.stay.in.dy")) {
            a5.s();
        } else {
            a5.t();
        }
    }
}
