package A;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f11a = new java.util.concurrent.atomic.AtomicReference(B.b.a());

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f12b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Object f13c;

    public final java.lang.Object a() {
        long id = java.lang.Thread.currentThread().getId();
        return id == A.a.a() ? this.f13c : ((B.a) this.f11a.get()).b(id);
    }
}
