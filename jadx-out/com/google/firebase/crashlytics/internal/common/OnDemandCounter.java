package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class OnDemandCounter {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f22035a = new java.util.concurrent.atomic.AtomicInteger();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f22036b = new java.util.concurrent.atomic.AtomicInteger();

    public int a() {
        return this.f22036b.get();
    }

    public int b() {
        return this.f22035a.get();
    }

    public void c() {
        this.f22036b.getAndIncrement();
    }

    public void d() {
        this.f22035a.getAndIncrement();
    }

    public void e() {
        this.f22036b.set(0);
    }
}
