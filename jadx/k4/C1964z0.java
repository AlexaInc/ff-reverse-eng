package k4;

import j$.util.Objects;

/* renamed from: k4.z0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1964z0 extends AbstractC1767h0 {

    /* renamed from: d, reason: collision with root package name */
    private final transient Object[] f20634d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f20635e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f20636f = 1;

    C1964z0(Object[] objArr, int i5, int i6) {
        this.f20634d = objArr;
        this.f20635e = i5;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        r.a(i5, this.f20636f, "index");
        Object obj = this.f20634d[i5 + i5 + this.f20635e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20636f;
    }
}
