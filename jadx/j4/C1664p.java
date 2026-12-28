package j4;

import j$.util.Objects;

/* renamed from: j4.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1664p extends AbstractC1654f {

    /* renamed from: d, reason: collision with root package name */
    private final transient Object[] f19540d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f19541e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f19542f;

    C1664p(Object[] objArr, int i5, int i6) {
        this.f19540d = objArr;
        this.f19541e = i5;
        this.f19542f = i6;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        U.a(i5, this.f19542f, "index");
        Object obj = this.f19540d[i5 + i5 + this.f19541e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19542f;
    }
}
