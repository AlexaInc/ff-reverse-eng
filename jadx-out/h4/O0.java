package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class O0 extends h4.P0 {

    /* renamed from: d, reason: collision with root package name */
    final transient int f24398d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f24399e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ h4.P0 f24400f;

    O0(h4.P0 p02, int i9, int i10) {
        this.f24400f = p02;
        this.f24398d = i9;
        this.f24399e = i10;
    }

    @Override // h4.L0
    final int c() {
        return this.f24400f.d() + this.f24398d + this.f24399e;
    }

    @Override // h4.L0
    final int d() {
        return this.f24400f.d() + this.f24398d;
    }

    @Override // h4.L0
    final java.lang.Object[] e() {
        return this.f24400f.e();
    }

    @Override // h4.P0
    /* renamed from: f */
    public final h4.P0 subList(int i9, int i10) {
        h4.D0.c(i9, i10, this.f24399e);
        int i11 = this.f24398d;
        return this.f24400f.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        h4.D0.a(i9, this.f24399e, "index");
        return this.f24400f.get(i9 + this.f24398d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f24399e;
    }

    @Override // h4.P0, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int i9, int i10) {
        return subList(i9, i10);
    }
}
