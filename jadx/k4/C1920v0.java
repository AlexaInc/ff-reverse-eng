package k4;

import j$.util.Objects;

/* renamed from: k4.v0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1920v0 extends AbstractC1767h0 {

    /* renamed from: f, reason: collision with root package name */
    static final AbstractC1767h0 f20562f = new C1920v0(new Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient Object[] f20563d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f20564e;

    C1920v0(Object[] objArr, int i5) {
        this.f20563d = objArr;
        this.f20564e = i5;
    }

    @Override // k4.AbstractC1767h0, k4.AbstractC1712c0
    final int b(Object[] objArr, int i5) {
        System.arraycopy(this.f20563d, 0, objArr, i5, this.f20564e);
        return i5 + this.f20564e;
    }

    @Override // k4.AbstractC1712c0
    final int c() {
        return this.f20564e;
    }

    @Override // k4.AbstractC1712c0
    final int d() {
        return 0;
    }

    @Override // k4.AbstractC1712c0
    final Object[] e() {
        return this.f20563d;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        r.a(i5, this.f20564e, "index");
        Object obj = this.f20563d[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20564e;
    }
}
