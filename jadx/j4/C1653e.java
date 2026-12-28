package j4;

import java.util.List;

/* renamed from: j4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1653e extends AbstractC1654f {

    /* renamed from: d, reason: collision with root package name */
    final transient int f19516d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f19517e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC1654f f19518f;

    C1653e(AbstractC1654f abstractC1654f, int i5, int i6) {
        this.f19518f = abstractC1654f;
        this.f19516d = i5;
        this.f19517e = i6;
    }

    @Override // j4.AbstractC1651c
    final int c() {
        return this.f19518f.d() + this.f19516d + this.f19517e;
    }

    @Override // j4.AbstractC1651c
    final int d() {
        return this.f19518f.d() + this.f19516d;
    }

    @Override // j4.AbstractC1651c
    final Object[] e() {
        return this.f19518f.e();
    }

    @Override // j4.AbstractC1654f
    /* renamed from: f */
    public final AbstractC1654f subList(int i5, int i6) {
        U.c(i5, i6, this.f19517e);
        int i7 = this.f19516d;
        return this.f19518f.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        U.a(i5, this.f19517e, "index");
        return this.f19518f.get(i5 + this.f19516d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19517e;
    }

    @Override // j4.AbstractC1654f, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i5, int i6) {
        return subList(i5, i6);
    }
}
