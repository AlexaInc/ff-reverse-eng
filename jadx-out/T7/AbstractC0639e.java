package T7;

/* renamed from: T7.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0639e {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f4638a = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(T7.AbstractC0639e.class, java.lang.Object.class, "_next$volatile");

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f4639b = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(T7.AbstractC0639e.class, java.lang.Object.class, "_prev$volatile");
    private volatile /* synthetic */ java.lang.Object _next$volatile;
    private volatile /* synthetic */ java.lang.Object _prev$volatile;

    public AbstractC0639e(T7.AbstractC0639e abstractC0639e) {
        this._prev$volatile = abstractC0639e;
    }

    private final T7.AbstractC0639e d() {
        T7.AbstractC0639e h9 = h();
        while (h9 != null && h9.k()) {
            h9 = (T7.AbstractC0639e) f4639b.get(h9);
        }
        return h9;
    }

    private final T7.AbstractC0639e e() {
        T7.AbstractC0639e f9;
        T7.AbstractC0639e f10 = f();
        kotlin.jvm.internal.Intrinsics.c(f10);
        while (f10.k() && (f9 = f10.f()) != null) {
            f10 = f9;
        }
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.Object g() {
        return f4638a.get(this);
    }

    public final void c() {
        f4639b.set(this, null);
    }

    public final T7.AbstractC0639e f() {
        java.lang.Object g9 = g();
        if (g9 == T7.AbstractC0638d.f4637a) {
            return null;
        }
        return (T7.AbstractC0639e) g9;
    }

    public final T7.AbstractC0639e h() {
        return (T7.AbstractC0639e) f4639b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return f() == null;
    }

    public final boolean m() {
        return androidx.concurrent.futures.b.a(f4638a, this, null, T7.AbstractC0638d.f4637a);
    }

    public final void n() {
        java.lang.Object obj;
        if (l()) {
            return;
        }
        while (true) {
            T7.AbstractC0639e d9 = d();
            T7.AbstractC0639e e9 = e();
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4639b;
            do {
                obj = atomicReferenceFieldUpdater.get(e9);
            } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, e9, obj, ((T7.AbstractC0639e) obj) == null ? null : d9));
            if (d9 != null) {
                f4638a.set(d9, e9);
            }
            if (!e9.k() || e9.l()) {
                if (d9 == null || !d9.k()) {
                    return;
                }
            }
        }
    }

    public final boolean o(T7.AbstractC0639e abstractC0639e) {
        return androidx.concurrent.futures.b.a(f4638a, this, null, abstractC0639e);
    }
}
