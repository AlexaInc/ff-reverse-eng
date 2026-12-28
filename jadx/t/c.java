package t;

import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c extends e {

    /* renamed from: c, reason: collision with root package name */
    private static volatile c f23054c;

    /* renamed from: d, reason: collision with root package name */
    private static final Executor f23055d = new Executor() { // from class: t.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().c(runnable);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final Executor f23056e = new Executor() { // from class: t.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().a(runnable);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private e f23057a;

    /* renamed from: b, reason: collision with root package name */
    private final e f23058b;

    private c() {
        d dVar = new d();
        this.f23058b = dVar;
        this.f23057a = dVar;
    }

    public static Executor f() {
        return f23056e;
    }

    public static c g() {
        if (f23054c != null) {
            return f23054c;
        }
        synchronized (c.class) {
            try {
                if (f23054c == null) {
                    f23054c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f23054c;
    }

    @Override // t.e
    public void a(Runnable runnable) {
        this.f23057a.a(runnable);
    }

    @Override // t.e
    public boolean b() {
        return this.f23057a.b();
    }

    @Override // t.e
    public void c(Runnable runnable) {
        this.f23057a.c(runnable);
    }
}
