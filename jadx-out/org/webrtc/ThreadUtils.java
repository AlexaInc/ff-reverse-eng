package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ThreadUtils {

    /* renamed from: org.webrtc.ThreadUtils$1CaughtException, reason: invalid class name */
    class C1CaughtException {

        /* renamed from: e, reason: collision with root package name */
        java.lang.Exception f30036e;

        C1CaughtException() {
        }
    }

    /* renamed from: org.webrtc.ThreadUtils$1Result, reason: invalid class name */
    class C1Result {
        public V value;

        C1Result() {
        }
    }

    public interface BlockingOperation {
        void run() throws java.lang.InterruptedException;
    }

    public static class ThreadChecker {
        private java.lang.Thread thread = java.lang.Thread.currentThread();

        public void checkIsOnValidThread() {
            if (this.thread == null) {
                this.thread = java.lang.Thread.currentThread();
            }
            if (java.lang.Thread.currentThread() != this.thread) {
                throw new java.lang.IllegalStateException("Wrong thread");
            }
        }

        public void detachThread() {
            this.thread = null;
        }
    }

    public static void awaitUninterruptibly(final java.util.concurrent.CountDownLatch countDownLatch) {
        executeUninterruptibly(new org.webrtc.ThreadUtils.BlockingOperation() { // from class: org.webrtc.ThreadUtils.2
            @Override // org.webrtc.ThreadUtils.BlockingOperation
            public void run() throws java.lang.InterruptedException {
                countDownLatch.await();
            }
        });
    }

    public static void checkIsOnMainThread() {
        if (java.lang.Thread.currentThread() != android.os.Looper.getMainLooper().getThread()) {
            throw new java.lang.IllegalStateException("Not on main thread!");
        }
    }

    static java.lang.StackTraceElement[] concatStackTraces(java.lang.StackTraceElement[] stackTraceElementArr, java.lang.StackTraceElement[] stackTraceElementArr2) {
        java.lang.StackTraceElement[] stackTraceElementArr3 = new java.lang.StackTraceElement[stackTraceElementArr.length + stackTraceElementArr2.length];
        java.lang.System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr3, 0, stackTraceElementArr.length);
        java.lang.System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, stackTraceElementArr.length, stackTraceElementArr2.length);
        return stackTraceElementArr3;
    }

    public static void executeUninterruptibly(org.webrtc.ThreadUtils.BlockingOperation blockingOperation) {
        boolean z9 = false;
        while (true) {
            try {
                blockingOperation.run();
                break;
            } catch (java.lang.InterruptedException unused) {
                z9 = true;
            }
        }
        if (z9) {
            java.lang.Thread.currentThread().interrupt();
        }
    }

    public static <V> V invokeAtFrontUninterruptibly(android.os.Handler handler, final java.util.concurrent.Callable<V> callable) {
        if (handler.getLooper().getThread() == java.lang.Thread.currentThread()) {
            try {
                return callable.call();
            } catch (java.lang.Exception e9) {
                throw new java.lang.RuntimeException(e9);
            }
        }
        final org.webrtc.ThreadUtils.C1Result c1Result = new org.webrtc.ThreadUtils.C1Result();
        final org.webrtc.ThreadUtils.C1CaughtException c1CaughtException = new org.webrtc.ThreadUtils.C1CaughtException();
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        handler.post(new java.lang.Runnable() { // from class: org.webrtc.ThreadUtils.3
            /* JADX WARN: Type inference failed for: r1v2, types: [V, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    org.webrtc.ThreadUtils.C1Result.this.value = callable.call();
                } catch (java.lang.Exception e10) {
                    c1CaughtException.f30036e = e10;
                }
                countDownLatch.countDown();
            }
        });
        awaitUninterruptibly(countDownLatch);
        if (c1CaughtException.f30036e == null) {
            return c1Result.value;
        }
        java.lang.RuntimeException runtimeException = new java.lang.RuntimeException(c1CaughtException.f30036e);
        runtimeException.setStackTrace(concatStackTraces(c1CaughtException.f30036e.getStackTrace(), runtimeException.getStackTrace()));
        throw runtimeException;
    }

    public static boolean joinUninterruptibly(java.lang.Thread thread, long j9) {
        long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
        boolean z9 = false;
        long j10 = j9;
        while (j10 > 0) {
            try {
                thread.join(j10);
                break;
            } catch (java.lang.InterruptedException unused) {
                j10 = j9 - (android.os.SystemClock.elapsedRealtime() - elapsedRealtime);
                z9 = true;
            }
        }
        if (z9) {
            java.lang.Thread.currentThread().interrupt();
        }
        return !thread.isAlive();
    }

    public static boolean awaitUninterruptibly(java.util.concurrent.CountDownLatch countDownLatch, long j9) {
        long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
        boolean z9 = false;
        long j10 = j9;
        boolean z10 = false;
        do {
            try {
                z9 = countDownLatch.await(j10, java.util.concurrent.TimeUnit.MILLISECONDS);
                break;
            } catch (java.lang.InterruptedException unused) {
                j10 = j9 - (android.os.SystemClock.elapsedRealtime() - elapsedRealtime);
                z10 = true;
            }
        } while (j10 > 0);
        if (z10) {
            java.lang.Thread.currentThread().interrupt();
        }
        return z9;
    }

    public static void joinUninterruptibly(final java.lang.Thread thread) {
        executeUninterruptibly(new org.webrtc.ThreadUtils.BlockingOperation() { // from class: org.webrtc.ThreadUtils.1
            @Override // org.webrtc.ThreadUtils.BlockingOperation
            public void run() throws java.lang.InterruptedException {
                thread.join();
            }
        });
    }

    public static void invokeAtFrontUninterruptibly(android.os.Handler handler, final java.lang.Runnable runnable) {
        invokeAtFrontUninterruptibly(handler, new java.util.concurrent.Callable<java.lang.Void>() { // from class: org.webrtc.ThreadUtils.4
            @Override // java.util.concurrent.Callable
            public java.lang.Void call() {
                runnable.run();
                return null;
            }
        });
    }
}
