package h4;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class O0 extends P0 {

    /* renamed from: d, reason: collision with root package name */
    final transient int f19141d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f19142e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ P0 f19143f;

    O0(P0 p02, int i5, int i6) {
        this.f19143f = p02;
        this.f19141d = i5;
        this.f19142e = i6;
    }

    @Override // h4.L0
    final int c() {
        return this.f19143f.d() + this.f19141d + this.f19142e;
    }

    @Override // h4.L0
    final int d() {
        return this.f19143f.d() + this.f19141d;
    }

    @Override // h4.L0
    final Object[] e() {
        return this.f19143f.e();
    }

    @Override // h4.P0
    /* renamed from: f */
    public final P0 subList(int i5, int i6) {
        D0.c(i5, i6, this.f19142e);
        int i7 = this.f19141d;
        return this.f19143f.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        D0.a(i5, this.f19142e, "index");
        return this.f19143f.get(i5 + this.f19141d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19142e;
    }

    @Override // h4.P0, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i5, int i6) {
        return subList(i5, i6);
    }
}
