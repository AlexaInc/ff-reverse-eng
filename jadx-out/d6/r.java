package d6;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class r extends java.lang.ref.PhantomReference implements d6.C1906a.InterfaceC0294a {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Set f23380a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Runnable f23381b;

    /* synthetic */ r(java.lang.Object obj, java.lang.ref.ReferenceQueue referenceQueue, java.util.Set set, java.lang.Runnable runnable, d6.q qVar) {
        super(obj, referenceQueue);
        this.f23380a = set;
        this.f23381b = runnable;
    }

    @Override // d6.C1906a.InterfaceC0294a
    public final void a() {
        if (this.f23380a.remove(this)) {
            clear();
            this.f23381b.run();
        }
    }
}
