package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class p extends g4.q {

    /* renamed from: d, reason: collision with root package name */
    final transient int f24163d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f24164e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ g4.q f24165f;

    p(g4.q qVar, int i9, int i10) {
        this.f24165f = qVar;
        this.f24163d = i9;
        this.f24164e = i10;
    }

    @Override // g4.n
    final int c() {
        return this.f24165f.d() + this.f24163d + this.f24164e;
    }

    @Override // g4.n
    final int d() {
        return this.f24165f.d() + this.f24163d;
    }

    @Override // g4.n
    final java.lang.Object[] e() {
        return this.f24165f.e();
    }

    @Override // g4.q
    /* renamed from: f */
    public final g4.q subList(int i9, int i10) {
        g4.j.e(i9, i10, this.f24164e);
        g4.q qVar = this.f24165f;
        int i11 = this.f24163d;
        return qVar.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        g4.j.a(i9, this.f24164e, "index");
        return this.f24165f.get(i9 + this.f24163d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f24164e;
    }

    @Override // g4.q, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int i9, int i10) {
        return subList(i9, i10);
    }
}
