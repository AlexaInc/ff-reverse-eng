package com.garena.pay.android.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static volatile com.garena.pay.android.helper.c f15091b;

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Handler f15092a = new android.os.Handler(android.os.Looper.getMainLooper());

    private c() {
    }

    public static com.garena.pay.android.helper.c a() {
        if (f15091b == null) {
            synchronized (com.garena.pay.android.helper.c.class) {
                try {
                    if (f15091b == null) {
                        f15091b = new com.garena.pay.android.helper.c();
                    }
                } finally {
                }
            }
        }
        return f15091b;
    }

    public void b(java.lang.Runnable runnable) {
        this.f15092a.post(runnable);
    }
}
