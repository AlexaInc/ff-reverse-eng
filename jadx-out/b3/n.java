package b3;

/* loaded from: /home/user/ff_apk/classes.dex */
class n implements java.util.concurrent.Executor {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f12011a;

    static class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Runnable f12012a;

        a(java.lang.Runnable runnable) {
            this.f12012a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f12012a.run();
            } catch (java.lang.Exception e9) {
                f3.AbstractC1953a.d("Executor", "Background execution failure.", e9);
            }
        }
    }

    n(java.util.concurrent.Executor executor) {
        this.f12011a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(java.lang.Runnable runnable) {
        this.f12011a.execute(new b3.n.a(runnable));
    }
}
