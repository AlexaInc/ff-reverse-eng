package S;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class h {
    public static /* synthetic */ void a(java.util.concurrent.ExecutorService executorService) {
        boolean isTerminated;
        if ((android.os.Build.VERSION.SDK_INT <= 23 || executorService != java.util.concurrent.ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            executorService.shutdown();
            boolean z9 = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, java.util.concurrent.TimeUnit.DAYS);
                } catch (java.lang.InterruptedException unused) {
                    if (!z9) {
                        executorService.shutdownNow();
                        z9 = true;
                    }
                }
            }
            if (z9) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }
}
