package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class M5 extends l4.N5 {

    /* renamed from: c, reason: collision with root package name */
    final transient int f27933c;

    /* renamed from: d, reason: collision with root package name */
    final transient int f27934d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ l4.N5 f27935e;

    M5(l4.N5 n52, int i9, int i10) {
        this.f27935e = n52;
        this.f27933c = i9;
        this.f27934d = i10;
    }

    @Override // l4.M4
    final int c() {
        return this.f27935e.d() + this.f27933c + this.f27934d;
    }

    @Override // l4.M4
    final int d() {
        return this.f27935e.d() + this.f27933c;
    }

    @Override // l4.M4
    final java.lang.Object[] e() {
        return this.f27935e.e();
    }

    @Override // l4.N5
    /* renamed from: f */
    public final l4.N5 subList(int i9, int i10) {
        l4.G1.c(i9, i10, this.f27934d);
        l4.N5 n52 = this.f27935e;
        int i11 = this.f27933c;
        return n52.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        l4.G1.a(i9, this.f27934d, "index");
        return this.f27935e.get(i9 + this.f27933c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27934d;
    }

    @Override // l4.N5, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int i9, int i10) {
        return subList(i9, i10);
    }
}
