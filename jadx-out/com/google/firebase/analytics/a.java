package com.google.firebase.analytics;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class a extends java.util.concurrent.ThreadPoolExecutor implements java.lang.AutoCloseable {
    a(com.google.firebase.analytics.FirebaseAnalytics firebaseAnalytics, int i9, int i10, long j9, java.util.concurrent.TimeUnit timeUnit, java.util.concurrent.BlockingQueue blockingQueue) {
        super(0, 1, 30L, timeUnit, blockingQueue);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        S.h.a(this);
    }
}
