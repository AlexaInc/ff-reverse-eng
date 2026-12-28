package j4;

/* renamed from: j4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2342e extends j4.AbstractC2343f {

    /* renamed from: d, reason: collision with root package name */
    final transient int f26035d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f26036e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ j4.AbstractC2343f f26037f;

    C2342e(j4.AbstractC2343f abstractC2343f, int i9, int i10) {
        this.f26037f = abstractC2343f;
        this.f26035d = i9;
        this.f26036e = i10;
    }

    @Override // j4.AbstractC2340c
    final int c() {
        return this.f26037f.d() + this.f26035d + this.f26036e;
    }

    @Override // j4.AbstractC2340c
    final int d() {
        return this.f26037f.d() + this.f26035d;
    }

    @Override // j4.AbstractC2340c
    final java.lang.Object[] e() {
        return this.f26037f.e();
    }

    @Override // j4.AbstractC2343f
    /* renamed from: f */
    public final j4.AbstractC2343f subList(int i9, int i10) {
        j4.U.c(i9, i10, this.f26036e);
        int i11 = this.f26035d;
        return this.f26037f.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        j4.U.a(i9, this.f26036e, "index");
        return this.f26037f.get(i9 + this.f26035d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26036e;
    }

    @Override // j4.AbstractC2343f, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int i9, int i10) {
        return subList(i9, i10);
    }
}
