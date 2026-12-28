package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B0 {

    /* renamed from: a, reason: collision with root package name */
    private final C f15196a = new C();

    /* renamed from: b, reason: collision with root package name */
    private final String f15197b;

    /* renamed from: c, reason: collision with root package name */
    private volatile Logger f15198c;

    B0(Class cls) {
        this.f15197b = cls.getName();
    }

    final Logger a() {
        Logger logger = this.f15198c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f15196a) {
            try {
                Logger logger2 = this.f15198c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f15197b);
                this.f15198c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
