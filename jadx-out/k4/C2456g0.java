package k4;

/* renamed from: k4.g0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2456g0 extends k4.AbstractC2467h0 {

    /* renamed from: d, reason: collision with root package name */
    final transient int f27046d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f27047e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ k4.AbstractC2467h0 f27048f;

    C2456g0(k4.AbstractC2467h0 abstractC2467h0, int i9, int i10) {
        this.f27048f = abstractC2467h0;
        this.f27046d = i9;
        this.f27047e = i10;
    }

    @Override // k4.AbstractC2412c0
    final int c() {
        return this.f27048f.d() + this.f27046d + this.f27047e;
    }

    @Override // k4.AbstractC2412c0
    final int d() {
        return this.f27048f.d() + this.f27046d;
    }

    @Override // k4.AbstractC2412c0
    final java.lang.Object[] e() {
        return this.f27048f.e();
    }

    @Override // k4.AbstractC2467h0
    /* renamed from: f */
    public final k4.AbstractC2467h0 subList(int i9, int i10) {
        k4.r.d(i9, i10, this.f27047e);
        int i11 = this.f27046d;
        return this.f27048f.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        k4.r.a(i9, this.f27047e, "index");
        return this.f27048f.get(i9 + this.f27046d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27047e;
    }

    @Override // k4.AbstractC2467h0, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int i9, int i10) {
        return subList(i9, i10);
    }
}
