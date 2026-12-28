package j4;

import j$.util.Objects;

/* renamed from: j4.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1660l extends AbstractC1654f {

    /* renamed from: f, reason: collision with root package name */
    static final AbstractC1654f f19531f = new C1660l(new Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient Object[] f19532d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f19533e;

    C1660l(Object[] objArr, int i5) {
        this.f19532d = objArr;
        this.f19533e = i5;
    }

    @Override // j4.AbstractC1654f, j4.AbstractC1651c
    final int b(Object[] objArr, int i5) {
        System.arraycopy(this.f19532d, 0, objArr, 0, this.f19533e);
        return this.f19533e;
    }

    @Override // j4.AbstractC1651c
    final int c() {
        return this.f19533e;
    }

    @Override // j4.AbstractC1651c
    final int d() {
        return 0;
    }

    @Override // j4.AbstractC1651c
    final Object[] e() {
        return this.f19532d;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        U.a(i5, this.f19533e, "index");
        Object obj = this.f19532d[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19533e;
    }
}
