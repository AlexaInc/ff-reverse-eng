package j4;

/* renamed from: j4.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2353p extends j4.AbstractC2343f {

    /* renamed from: d, reason: collision with root package name */
    private final transient java.lang.Object[] f26059d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f26060e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f26061f;

    C2353p(java.lang.Object[] objArr, int i9, int i10) {
        this.f26059d = objArr;
        this.f26060e = i9;
        this.f26061f = i10;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        j4.U.a(i9, this.f26061f, "index");
        java.lang.Object obj = this.f26059d[i9 + i9 + this.f26060e];
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26061f;
    }
}
