package l4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class W5 extends N5 {

    /* renamed from: c, reason: collision with root package name */
    private final transient Object[] f21240c;

    /* renamed from: d, reason: collision with root package name */
    private final transient int f21241d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f21242e;

    W5(Object[] objArr, int i5, int i6) {
        this.f21240c = objArr;
        this.f21241d = i5;
        this.f21242e = i6;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        G1.a(i5, this.f21242e, "index");
        Object obj = this.f21240c[i5 + i5 + this.f21241d];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21242e;
    }
}
