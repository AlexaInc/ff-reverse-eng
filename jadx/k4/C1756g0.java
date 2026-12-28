package k4;

import java.util.List;

/* renamed from: k4.g0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1756g0 extends AbstractC1767h0 {

    /* renamed from: d, reason: collision with root package name */
    final transient int f20408d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f20409e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC1767h0 f20410f;

    C1756g0(AbstractC1767h0 abstractC1767h0, int i5, int i6) {
        this.f20410f = abstractC1767h0;
        this.f20408d = i5;
        this.f20409e = i6;
    }

    @Override // k4.AbstractC1712c0
    final int c() {
        return this.f20410f.d() + this.f20408d + this.f20409e;
    }

    @Override // k4.AbstractC1712c0
    final int d() {
        return this.f20410f.d() + this.f20408d;
    }

    @Override // k4.AbstractC1712c0
    final Object[] e() {
        return this.f20410f.e();
    }

    @Override // k4.AbstractC1767h0
    /* renamed from: f */
    public final AbstractC1767h0 subList(int i5, int i6) {
        r.d(i5, i6, this.f20409e);
        int i7 = this.f20408d;
        return this.f20410f.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        r.a(i5, this.f20409e, "index");
        return this.f20410f.get(i5 + this.f20408d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20409e;
    }

    @Override // k4.AbstractC1767h0, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i5, int i6) {
        return subList(i5, i6);
    }
}
