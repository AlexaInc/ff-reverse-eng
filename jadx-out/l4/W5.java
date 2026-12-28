package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class W5 extends l4.N5 {

    /* renamed from: c, reason: collision with root package name */
    private final transient java.lang.Object[] f28055c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f28056d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f28057e;

    W5(java.lang.Object[] objArr, int i9, int i10) {
        this.f28055c = objArr;
        this.f28056d = i9;
        this.f28057e = i10;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        l4.G1.a(i9, this.f28057e, "index");
        java.lang.Object obj = this.f28055c[i9 + i9 + this.f28056d];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28057e;
    }
}
