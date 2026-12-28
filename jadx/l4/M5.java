package l4;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class M5 extends N5 {

    /* renamed from: c, reason: collision with root package name */
    final transient int f21118c;

    /* renamed from: d, reason: collision with root package name */
    final transient int f21119d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ N5 f21120e;

    M5(N5 n5, int i5, int i6) {
        this.f21120e = n5;
        this.f21118c = i5;
        this.f21119d = i6;
    }

    @Override // l4.M4
    final int c() {
        return this.f21120e.d() + this.f21118c + this.f21119d;
    }

    @Override // l4.M4
    final int d() {
        return this.f21120e.d() + this.f21118c;
    }

    @Override // l4.M4
    final Object[] e() {
        return this.f21120e.e();
    }

    @Override // l4.N5
    /* renamed from: f */
    public final N5 subList(int i5, int i6) {
        G1.c(i5, i6, this.f21119d);
        N5 n5 = this.f21120e;
        int i7 = this.f21118c;
        return n5.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        G1.a(i5, this.f21119d, "index");
        return this.f21120e.get(i5 + this.f21118c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21119d;
    }

    @Override // l4.N5, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i5, int i6) {
        return subList(i5, i6);
    }
}
