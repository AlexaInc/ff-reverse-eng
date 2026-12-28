package Q0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class C implements Q0.A {

    /* renamed from: b, reason: collision with root package name */
    private final Q0.A f3355b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f3356c;

    public C(Q0.A delegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f3355b = delegate;
        this.f3356c = new java.lang.Object();
    }

    @Override // Q0.A
    public Q0.C0606y a(Y0.n id) {
        Q0.C0606y a9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.f3356c) {
            a9 = this.f3355b.a(id);
        }
        return a9;
    }

    @Override // Q0.A
    public boolean b(Y0.n id) {
        boolean b9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.f3356c) {
            b9 = this.f3355b.b(id);
        }
        return b9;
    }

    @Override // Q0.A
    public /* synthetic */ Q0.C0606y c(Y0.w wVar) {
        return Q0.AbstractC0607z.a(this, wVar);
    }

    @Override // Q0.A
    public Q0.C0606y d(Y0.n id) {
        Q0.C0606y d9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.f3356c) {
            d9 = this.f3355b.d(id);
        }
        return d9;
    }

    @Override // Q0.A
    public java.util.List remove(java.lang.String workSpecId) {
        java.util.List remove;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        synchronized (this.f3356c) {
            remove = this.f3355b.remove(workSpecId);
        }
        return remove;
    }
}
