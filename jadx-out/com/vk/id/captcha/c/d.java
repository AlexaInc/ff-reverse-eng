package com.vk.id.captcha.c;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final java.lang.String f23077a;

    /* renamed from: b, reason: collision with root package name */
    private volatile android.os.HandlerThread f23078b;

    /* renamed from: c, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private java.util.concurrent.atomic.AtomicInteger f23079c;

    public d(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.f23077a = str;
        this.f23079c = new java.util.concurrent.atomic.AtomicInteger();
    }

    @org.jetbrains.annotations.NotNull
    public final android.os.HandlerThread a() {
        android.os.HandlerThread handlerThread = this.f23078b;
        if (handlerThread != null) {
            this.f23079c.incrementAndGet();
            return handlerThread;
        }
        synchronized (this) {
            android.os.HandlerThread handlerThread2 = this.f23078b;
            if (handlerThread2 != null) {
                this.f23079c.incrementAndGet();
                return handlerThread2;
            }
            android.os.HandlerThread handlerThread3 = new android.os.HandlerThread(this.f23077a);
            handlerThread3.start();
            this.f23078b = handlerThread3;
            this.f23079c.incrementAndGet();
            return handlerThread3;
        }
    }

    public final void b() {
        if (this.f23078b == null) {
            this.f23079c.decrementAndGet();
            return;
        }
        synchronized (this) {
            try {
                if (this.f23079c.decrementAndGet() == 0) {
                    android.os.HandlerThread handlerThread = this.f23078b;
                    if (handlerThread != null) {
                        handlerThread.quit();
                    }
                    this.f23078b = null;
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
