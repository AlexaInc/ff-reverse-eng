package com.garena.pay.android.helper;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static volatile c f12008b;

    /* renamed from: a, reason: collision with root package name */
    private final Handler f12009a = new Handler(Looper.getMainLooper());

    private c() {
    }

    public static c a() {
        if (f12008b == null) {
            synchronized (c.class) {
                try {
                    if (f12008b == null) {
                        f12008b = new c();
                    }
                } finally {
                }
            }
        }
        return f12008b;
    }

    public void b(Runnable runnable) {
        this.f12009a.post(runnable);
    }
}
