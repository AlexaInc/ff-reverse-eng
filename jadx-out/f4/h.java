package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class h extends f4.i {

    /* renamed from: d, reason: collision with root package name */
    final transient int f23882d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f23883e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ f4.i f23884f;

    h(f4.i iVar, int i9, int i10) {
        j$.util.Objects.requireNonNull(iVar);
        this.f23884f = iVar;
        this.f23882d = i9;
        this.f23883e = i10;
    }

    @Override // f4.d
    final java.lang.Object[] b() {
        return this.f23884f.b();
    }

    @Override // f4.d
    final int c() {
        return this.f23884f.c() + this.f23882d;
    }

    @Override // f4.d
    final int d() {
        return this.f23884f.c() + this.f23882d + this.f23883e;
    }

    @Override // f4.i
    /* renamed from: g */
    public final f4.i subList(int i9, int i10) {
        f4.s.d(i9, i10, this.f23883e);
        int i11 = this.f23882d;
        return this.f23884f.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        f4.s.b(i9, this.f23883e, "index");
        return this.f23884f.get(i9 + this.f23882d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23883e;
    }

    @Override // f4.i, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int i9, int i10) {
        return subList(i9, i10);
    }
}
