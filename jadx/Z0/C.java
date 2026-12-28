package Z0;

import a1.InterfaceExecutorC0433a;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C implements InterfaceExecutorC0433a {

    /* renamed from: b, reason: collision with root package name */
    private final Executor f3599b;

    /* renamed from: c, reason: collision with root package name */
    private Runnable f3600c;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayDeque f3598a = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    final Object f3601d = new Object();

    static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final C f3602a;

        /* renamed from: b, reason: collision with root package name */
        final Runnable f3603b;

        a(C c5, Runnable runnable) {
            this.f3602a = c5;
            this.f3603b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f3603b.run();
                synchronized (this.f3602a.f3601d) {
                    this.f3602a.a();
                }
            } catch (Throwable th) {
                synchronized (this.f3602a.f3601d) {
                    this.f3602a.a();
                    throw th;
                }
            }
        }
    }

    public C(Executor executor) {
        this.f3599b = executor;
    }

    void a() {
        Runnable runnable = (Runnable) this.f3598a.poll();
        this.f3600c = runnable;
        if (runnable != null) {
            this.f3599b.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f3601d) {
            try {
                this.f3598a.add(new a(this, runnable));
                if (this.f3600c == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a1.InterfaceExecutorC0433a
    public boolean l() {
        boolean z5;
        synchronized (this.f3601d) {
            z5 = !this.f3598a.isEmpty();
        }
        return z5;
    }
}
