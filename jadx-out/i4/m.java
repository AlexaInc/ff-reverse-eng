package i4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class m extends i4.n {

    /* renamed from: c, reason: collision with root package name */
    final transient int f24900c;

    /* renamed from: d, reason: collision with root package name */
    final transient int f24901d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ i4.n f24902e;

    m(i4.n nVar, int i9, int i10) {
        this.f24902e = nVar;
        this.f24900c = i9;
        this.f24901d = i10;
    }

    @Override // i4.k
    final java.lang.Object[] b() {
        return this.f24902e.b();
    }

    @Override // i4.k
    final int c() {
        return this.f24902e.c() + this.f24900c;
    }

    @Override // i4.k
    final int d() {
        return this.f24902e.c() + this.f24900c + this.f24901d;
    }

    @Override // i4.k
    final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        i4.h.a(i9, this.f24901d, "index");
        return this.f24902e.get(i9 + this.f24900c);
    }

    @Override // i4.n
    /* renamed from: h */
    public final i4.n subList(int i9, int i10) {
        i4.h.c(i9, i10, this.f24901d);
        i4.n nVar = this.f24902e;
        int i11 = this.f24900c;
        return nVar.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f24901d;
    }

    @Override // i4.n, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int i9, int i10) {
        return subList(i9, i10);
    }
}
