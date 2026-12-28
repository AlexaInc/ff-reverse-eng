package com.android.billingclient.api;

import j$.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class I implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private final ThreadFactory f9550a;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicInteger f9551b;

    I(C0645g c0645g) {
        Objects.requireNonNull(c0645g);
        this.f9550a = Executors.defaultThreadFactory();
        this.f9551b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger = this.f9551b;
        Thread newThread = this.f9550a.newThread(runnable);
        newThread.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
        return newThread;
    }
}
