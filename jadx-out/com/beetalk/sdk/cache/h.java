package com.beetalk.sdk.cache;

/* loaded from: /home/user/ff_apk/classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private static volatile com.beetalk.sdk.cache.h f13261c;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.SharedPreferences f13262a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.SharedPreferences.Editor f13263b;

    private h(android.content.Context context) {
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("com.garena.msdk.common_cache", 0);
        this.f13262a = sharedPreferences;
        this.f13263b = sharedPreferences.edit();
    }

    public static com.beetalk.sdk.cache.h a(android.content.Context context) {
        if (f13261c == null) {
            synchronized (com.beetalk.sdk.cache.h.class) {
                try {
                    if (f13261c == null) {
                        f13261c = new com.beetalk.sdk.cache.h(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f13261c;
    }

    public java.lang.String b(java.lang.String str, java.lang.String str2) {
        return this.f13262a.getString(str, str2);
    }

    public void c(java.lang.String str, java.lang.String str2) {
        this.f13263b.putString(str, str2);
        this.f13263b.apply();
    }
}
