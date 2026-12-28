package com.beetalk.sdk.cache;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static volatile com.beetalk.sdk.cache.f f13257b;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.SharedPreferences f13258a;

    private f(android.content.Context context) {
        this.f13258a = context.getSharedPreferences("com.garena.android.msdk.PendingPayCachePreference", 0);
    }

    public static com.beetalk.sdk.cache.f a(android.content.Context context) {
        if (f13257b == null) {
            synchronized (com.beetalk.sdk.cache.f.class) {
                try {
                    if (f13257b == null) {
                        f13257b = new com.beetalk.sdk.cache.f(context);
                    }
                } finally {
                }
            }
        }
        return f13257b;
    }

    private long c(android.content.Context context, java.lang.String str) {
        return a(context).f13258a.getLong(str, 0L);
    }

    public long b(android.content.Context context) {
        if (com.beetalk.sdk.A0.s() == com.beetalk.sdk.A0.e.TEST) {
            return 50000L;
        }
        return a(context).f13258a.getLong("KEY_PENDING_COMMIT_REQUEST_INTERVAL", 86400000L);
    }

    public boolean d(android.content.Context context, java.lang.String str) {
        return java.lang.System.currentTimeMillis() - c(context, str) > b(context);
    }

    public void e(android.content.Context context, java.lang.String str) {
        android.content.SharedPreferences.Editor edit = a(context).f13258a.edit();
        edit.putLong(str, java.lang.System.currentTimeMillis());
        edit.apply();
    }
}
