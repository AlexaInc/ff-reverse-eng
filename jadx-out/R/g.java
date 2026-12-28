package R;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g {

    private static class a implements java.util.concurrent.Executor {

        /* renamed from: a, reason: collision with root package name */
        private final android.os.Handler f3678a;

        a(android.os.Handler handler) {
            this.f3678a = (android.os.Handler) V.g.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable runnable) {
            if (this.f3678a.post((java.lang.Runnable) V.g.g(runnable))) {
                return;
            }
            throw new java.util.concurrent.RejectedExecutionException(this.f3678a + " is shutting down");
        }
    }

    public static java.util.concurrent.Executor a(android.os.Handler handler) {
        return new R.g.a(handler);
    }
}
