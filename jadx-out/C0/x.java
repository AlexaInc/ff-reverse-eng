package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private final C0.r f390a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f391b;

    /* renamed from: c, reason: collision with root package name */
    private final s7.InterfaceC3236i f392c;

    static final class a extends G7.n implements kotlin.jvm.functions.Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final G0.k invoke() {
            return C0.x.this.d();
        }
    }

    public x(C0.r database) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(database, "database");
        this.f390a = database;
        this.f391b = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.f392c = s7.AbstractC3237j.a(new C0.x.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final G0.k d() {
        return this.f390a.f(e());
    }

    private final G0.k f() {
        return (G0.k) this.f392c.getValue();
    }

    private final G0.k g(boolean z9) {
        return z9 ? f() : d();
    }

    public G0.k b() {
        c();
        return g(this.f391b.compareAndSet(false, true));
    }

    protected void c() {
        this.f390a.c();
    }

    protected abstract java.lang.String e();

    public void h(G0.k statement) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(statement, "statement");
        if (statement == f()) {
            this.f391b.set(false);
        }
    }
}
