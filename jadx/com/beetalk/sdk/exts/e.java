package com.beetalk.sdk.exts;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import s7.p;
import s7.q;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {
    public static final SharedPreferences a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "name");
        return com.beetalk.sdk.cache.c.f10156g.a(context, str);
    }

    public static final void b(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, boolean z5) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(broadcastReceiver, "receiver");
        Intrinsics.checkNotNullParameter(intentFilter, "filter");
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(broadcastReceiver, intentFilter, z5 ? 2 : 4);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    public static final boolean c(Context context, Intent intent) {
        Object b5;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            p.a aVar = s7.p.b;
            context.startActivity(intent);
            b5 = s7.p.b(Unit.a);
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            b5 = s7.p.b(q.a(th));
        }
        return s7.p.g(b5);
    }
}
