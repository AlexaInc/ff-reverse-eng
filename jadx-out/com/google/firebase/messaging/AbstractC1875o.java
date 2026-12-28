package com.google.firebase.messaging;

/* renamed from: com.google.firebase.messaging.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class AbstractC1875o {
    private static java.util.concurrent.Executor a(java.lang.String str) {
        return new java.util.concurrent.ThreadPoolExecutor(0, 1, 30L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue(), new H3.a(str));
    }

    static java.util.concurrent.Executor b() {
        return a("Firebase-Messaging-File-Io");
    }

    static java.util.concurrent.ScheduledExecutorService c() {
        return new java.util.concurrent.ScheduledThreadPoolExecutor(1, new H3.a("Firebase-Messaging-Init"));
    }

    static java.util.concurrent.ExecutorService d() {
        return R5.b.a().a(new H3.a("Firebase-Messaging-Intent-Handle"), R5.c.HIGH_SPEED);
    }

    static java.util.concurrent.ExecutorService e() {
        return java.util.concurrent.Executors.newSingleThreadExecutor(new H3.a("Firebase-Messaging-Network-Io"));
    }

    static java.util.concurrent.ExecutorService f() {
        return java.util.concurrent.Executors.newSingleThreadExecutor(new H3.a("Firebase-Messaging-Task"));
    }

    static java.util.concurrent.ScheduledExecutorService g() {
        return new java.util.concurrent.ScheduledThreadPoolExecutor(1, new H3.a("Firebase-Messaging-Topics-Io"));
    }
}
