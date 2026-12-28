package h4;

import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Q0 extends P0 {

    /* renamed from: f, reason: collision with root package name */
    static final P0 f19153f = new Q0(new Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient Object[] f19154d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f19155e;

    Q0(Object[] objArr, int i5) {
        this.f19154d = objArr;
        this.f19155e = i5;
    }

    @Override // h4.P0, h4.L0
    final int b(Object[] objArr, int i5) {
        System.arraycopy(this.f19154d, 0, objArr, 0, this.f19155e);
        return this.f19155e;
    }

    @Override // h4.L0
    final int c() {
        return this.f19155e;
    }

    @Override // h4.L0
    final int d() {
        return 0;
    }

    @Override // h4.L0
    final Object[] e() {
        return this.f19154d;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        D0.a(i5, this.f19155e, "index");
        Object obj = this.f19154d[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19155e;
    }
}
