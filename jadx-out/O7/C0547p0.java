package O7;

/* renamed from: O7.p0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C0547p0 extends O7.AbstractC0554t0 {

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f3153f = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(O7.C0547p0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: e, reason: collision with root package name */
    private final O7.InterfaceC0545o0 f3154e;

    public C0547p0(O7.InterfaceC0545o0 interfaceC0545o0) {
        this.f3154e = interfaceC0545o0;
    }

    @Override // O7.InterfaceC0545o0
    public void b(java.lang.Throwable th) {
        if (f3153f.compareAndSet(this, 0, 1)) {
            this.f3154e.b(th);
        }
    }
}
