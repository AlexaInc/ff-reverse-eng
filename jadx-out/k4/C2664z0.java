package k4;

/* renamed from: k4.z0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2664z0 extends k4.AbstractC2467h0 {

    /* renamed from: d, reason: collision with root package name */
    private final transient java.lang.Object[] f27272d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f27273e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f27274f = 1;

    C2664z0(java.lang.Object[] objArr, int i9, int i10) {
        this.f27272d = objArr;
        this.f27273e = i9;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        k4.r.a(i9, this.f27274f, "index");
        java.lang.Object obj = this.f27272d[i9 + i9 + this.f27273e];
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27274f;
    }
}
