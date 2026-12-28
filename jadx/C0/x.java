package C0;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private final r f315a;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f316b;

    /* renamed from: c, reason: collision with root package name */
    private final s7.i f317c;

    static final class a extends G7.n implements Function0 {
        a() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final G0.k invoke() {
            return x.this.d();
        }
    }

    public x(r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "database");
        this.f315a = rVar;
        this.f316b = new AtomicBoolean(false);
        this.f317c = s7.j.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final G0.k d() {
        return this.f315a.f(e());
    }

    private final G0.k f() {
        return (G0.k) this.f317c.getValue();
    }

    private final G0.k g(boolean z5) {
        return z5 ? f() : d();
    }

    public G0.k b() {
        c();
        return g(this.f316b.compareAndSet(false, true));
    }

    protected void c() {
        this.f315a.c();
    }

    protected abstract String e();

    public void h(G0.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "statement");
        if (kVar == f()) {
            this.f316b.set(false);
        }
    }
}
