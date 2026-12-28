package com.beetalk.sdk.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.beetalk.sdk.A0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static volatile f f10174b;

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f10175a;

    private f(Context context) {
        this.f10175a = context.getSharedPreferences("com.garena.android.msdk.PendingPayCachePreference", 0);
    }

    public static f a(Context context) {
        if (f10174b == null) {
            synchronized (f.class) {
                try {
                    if (f10174b == null) {
                        f10174b = new f(context);
                    }
                } finally {
                }
            }
        }
        return f10174b;
    }

    private long c(Context context, String str) {
        return a(context).f10175a.getLong(str, 0L);
    }

    public long b(Context context) {
        if (A0.s() == A0.e.TEST) {
            return 50000L;
        }
        return a(context).f10175a.getLong("KEY_PENDING_COMMIT_REQUEST_INTERVAL", 86400000L);
    }

    public boolean d(Context context, String str) {
        return System.currentTimeMillis() - c(context, str) > b(context);
    }

    public void e(Context context, String str) {
        SharedPreferences.Editor edit = a(context).f10175a.edit();
        edit.putLong(str, System.currentTimeMillis());
        edit.apply();
    }
}
