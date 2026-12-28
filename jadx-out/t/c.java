package t;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c extends t.e {

    /* renamed from: c, reason: collision with root package name */
    private static volatile t.c f30763c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.concurrent.Executor f30764d = new java.util.concurrent.Executor() { // from class: t.a
        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable runnable) {
            t.c.g().c(runnable);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.concurrent.Executor f30765e = new java.util.concurrent.Executor() { // from class: t.b
        @Override // java.util.concurrent.Executor
        public final void execute(java.lang.Runnable runnable) {
            t.c.g().a(runnable);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private t.e f30766a;

    /* renamed from: b, reason: collision with root package name */
    private final t.e f30767b;

    private c() {
        t.d dVar = new t.d();
        this.f30767b = dVar;
        this.f30766a = dVar;
    }

    public static java.util.concurrent.Executor f() {
        return f30765e;
    }

    public static t.c g() {
        if (f30763c != null) {
            return f30763c;
        }
        synchronized (t.c.class) {
            try {
                if (f30763c == null) {
                    f30763c = new t.c();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return f30763c;
    }

    @Override // t.e
    public void a(java.lang.Runnable runnable) {
        this.f30766a.a(runnable);
    }

    @Override // t.e
    public boolean b() {
        return this.f30766a.b();
    }

    @Override // t.e
    public void c(java.lang.Runnable runnable) {
        this.f30766a.c(runnable);
    }
}
