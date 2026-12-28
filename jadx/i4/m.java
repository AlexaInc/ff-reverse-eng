package i4;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class m extends n {

    /* renamed from: c, reason: collision with root package name */
    final transient int f19368c;

    /* renamed from: d, reason: collision with root package name */
    final transient int f19369d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ n f19370e;

    m(n nVar, int i5, int i6) {
        this.f19370e = nVar;
        this.f19368c = i5;
        this.f19369d = i6;
    }

    @Override // i4.k
    final Object[] b() {
        return this.f19370e.b();
    }

    @Override // i4.k
    final int c() {
        return this.f19370e.c() + this.f19368c;
    }

    @Override // i4.k
    final int d() {
        return this.f19370e.c() + this.f19368c + this.f19369d;
    }

    @Override // i4.k
    final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        h.a(i5, this.f19369d, "index");
        return this.f19370e.get(i5 + this.f19368c);
    }

    @Override // i4.n
    /* renamed from: h */
    public final n subList(int i5, int i6) {
        h.c(i5, i6, this.f19369d);
        n nVar = this.f19370e;
        int i7 = this.f19368c;
        return nVar.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19369d;
    }

    @Override // i4.n, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i5, int i6) {
        return subList(i5, i6);
    }
}
