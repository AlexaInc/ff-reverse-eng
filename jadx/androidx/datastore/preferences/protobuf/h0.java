package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class h0 extends f0 {
    h0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public g0 g(Object obj) {
        return ((AbstractC0490t) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(g0 g0Var) {
        return g0Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(g0 g0Var) {
        return g0Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public g0 k(g0 g0Var, g0 g0Var2) {
        return g0.c().equals(g0Var2) ? g0Var : g0.c().equals(g0Var) ? g0.j(g0Var, g0Var2) : g0Var.i(g0Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public g0 n() {
        return g0.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, g0 g0Var) {
        p(obj, g0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, g0 g0Var) {
        ((AbstractC0490t) obj).unknownFields = g0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public g0 r(g0 g0Var) {
        g0Var.h();
        return g0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(g0 g0Var, l0 l0Var) {
        g0Var.p(l0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(g0 g0Var, l0 l0Var) {
        g0Var.r(l0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    void j(Object obj) {
        g(obj).h();
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    boolean q(X x5) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(g0 g0Var, int i5, int i6) {
        g0Var.n(k0.c(i5, 5), Integer.valueOf(i6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(g0 g0Var, int i5, long j5) {
        g0Var.n(k0.c(i5, 1), Long.valueOf(j5));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(g0 g0Var, int i5, g0 g0Var2) {
        g0Var.n(k0.c(i5, 3), g0Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(g0 g0Var, int i5, AbstractC0477f abstractC0477f) {
        g0Var.n(k0.c(i5, 2), abstractC0477f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(g0 g0Var, int i5, long j5) {
        g0Var.n(k0.c(i5, 0), Long.valueOf(j5));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.f0
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public g0 f(Object obj) {
        g0 g5 = g(obj);
        if (g5 != g0.c()) {
            return g5;
        }
        g0 k5 = g0.k();
        p(obj, k5);
        return k5;
    }
}
