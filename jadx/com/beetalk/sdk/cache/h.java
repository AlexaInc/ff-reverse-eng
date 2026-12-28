package com.beetalk.sdk.cache;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private static volatile h f10178c;

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f10179a;

    /* renamed from: b, reason: collision with root package name */
    private final SharedPreferences.Editor f10180b;

    private h(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.garena.msdk.common_cache", 0);
        this.f10179a = sharedPreferences;
        this.f10180b = sharedPreferences.edit();
    }

    public static h a(Context context) {
        if (f10178c == null) {
            synchronized (h.class) {
                try {
                    if (f10178c == null) {
                        f10178c = new h(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f10178c;
    }

    public String b(String str, String str2) {
        return this.f10179a.getString(str, str2);
    }

    public void c(String str, String str2) {
        this.f10180b.putString(str, str2);
        this.f10180b.apply();
    }
}
