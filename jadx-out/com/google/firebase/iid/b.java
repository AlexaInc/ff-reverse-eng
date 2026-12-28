package com.google.firebase.iid;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.concurrent.Executor f22174a = com.google.firebase.iid.a.f22173a;

    static java.util.concurrent.Executor a() {
        return f22174a;
    }

    static java.util.concurrent.ExecutorService b() {
        return new java.util.concurrent.ThreadPoolExecutor(0, 1, 30L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue(), new H3.a("firebase-iid-executor"));
    }
}
