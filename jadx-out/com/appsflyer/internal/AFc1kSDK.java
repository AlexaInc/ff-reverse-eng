package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFc1kSDK extends java.util.concurrent.ThreadPoolExecutor implements java.lang.AutoCloseable {

    @org.jetbrains.annotations.NotNull
    private final java.util.Queue<java.lang.Runnable> getRevenue;

    public /* synthetic */ AFc1kSDK(int i9, int i10, long j9, java.util.concurrent.TimeUnit timeUnit, java.util.concurrent.BlockingQueue blockingQueue, java.util.Queue queue, int i11, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, i10, j9, timeUnit, blockingQueue, (i11 & 32) != 0 ? new java.util.LinkedList() : queue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrencyIso4217Code(java.util.Queue queue, java.lang.Runnable runnable, java.util.concurrent.ThreadPoolExecutor threadPoolExecutor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(queue, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnable, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(threadPoolExecutor, "");
        queue.add(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected final void afterExecute(@org.jetbrains.annotations.NotNull java.lang.Runnable runnable, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnable, "");
        super.afterExecute(runnable, th);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnable, "");
        if (th != null) {
            com.appsflyer.internal.AFh1ySDK.e$default(com.appsflyer.AFLogger.INSTANCE, com.appsflyer.internal.AFg1cSDK.AF_EXECUTOR, "Error while executing task: " + runnable, th, true, true, true, false, 64, null);
            return;
        }
        synchronized (this) {
            try {
                int size = this.getRevenue.size();
                for (int i9 = 0; i9 < size; i9++) {
                    java.lang.Runnable poll = this.getRevenue.poll();
                    if (poll != null) {
                        execute(poll);
                    }
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        S.h.a(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AFc1kSDK(int i9, int i10, long j9, @org.jetbrains.annotations.NotNull java.util.concurrent.TimeUnit timeUnit, @org.jetbrains.annotations.NotNull java.util.concurrent.BlockingQueue<java.lang.Runnable> blockingQueue, @org.jetbrains.annotations.NotNull final java.util.Queue<java.lang.Runnable> queue) {
        super(i9, i10, j9, timeUnit, blockingQueue, new java.util.concurrent.RejectedExecutionHandler() { // from class: com.appsflyer.internal.o
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(java.lang.Runnable runnable, java.util.concurrent.ThreadPoolExecutor threadPoolExecutor) {
                com.appsflyer.internal.AFc1kSDK.getCurrencyIso4217Code(queue, runnable, threadPoolExecutor);
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(timeUnit, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(blockingQueue, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(queue, "");
        this.getRevenue = queue;
    }
}
