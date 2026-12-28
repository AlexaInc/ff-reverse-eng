package b3;

import f3.AbstractC1483a;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class n implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f9045a;

    static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final Runnable f9046a;

        a(Runnable runnable) {
            this.f9046a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f9046a.run();
            } catch (Exception e5) {
                AbstractC1483a.d("Executor", "Background execution failure.", e5);
            }
        }
    }

    n(Executor executor) {
        this.f9045a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f9045a.execute(new a(runnable));
    }
}
