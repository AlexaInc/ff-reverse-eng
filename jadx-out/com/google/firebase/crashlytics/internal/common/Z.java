package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.concurrent.ExecutorService f22050a = com.google.firebase.crashlytics.internal.common.E.c("awaitEvenIfOnMainThread task continuation executor");

    public static /* synthetic */ java.lang.Object a(java.util.concurrent.CountDownLatch countDownLatch, com.google.android.gms.tasks.Task task) {
        countDownLatch.countDown();
        return null;
    }

    public static java.lang.Object b(com.google.android.gms.tasks.Task task) {
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        task.continueWith(f22050a, new com.google.android.gms.tasks.Continuation() { // from class: com.google.firebase.crashlytics.internal.common.Y
            @Override // com.google.android.gms.tasks.Continuation
            public final java.lang.Object then(com.google.android.gms.tasks.Task task2) {
                return com.google.firebase.crashlytics.internal.common.Z.a(countDownLatch, task2);
            }
        });
        if (android.os.Looper.getMainLooper() == android.os.Looper.myLooper()) {
            countDownLatch.await(3000L, java.util.concurrent.TimeUnit.MILLISECONDS);
        } else {
            countDownLatch.await(4000L, java.util.concurrent.TimeUnit.MILLISECONDS);
        }
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.isCanceled()) {
            throw new java.util.concurrent.CancellationException("Task is already canceled");
        }
        if (task.isComplete()) {
            throw new java.lang.IllegalStateException(task.getException());
        }
        throw new java.util.concurrent.TimeoutException();
    }

    public static boolean c(java.util.concurrent.CountDownLatch countDownLatch, long j9, java.util.concurrent.TimeUnit timeUnit) {
        boolean z9 = false;
        try {
            long nanos = timeUnit.toNanos(j9);
            while (true) {
                try {
                    break;
                } catch (java.lang.InterruptedException unused) {
                    z9 = true;
                    nanos = (java.lang.System.nanoTime() + nanos) - java.lang.System.nanoTime();
                }
            }
            return countDownLatch.await(nanos, java.util.concurrent.TimeUnit.NANOSECONDS);
        } finally {
            if (z9) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }
}
