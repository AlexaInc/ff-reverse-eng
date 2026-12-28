package g4;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class p extends q {

    /* renamed from: d, reason: collision with root package name */
    final transient int f18963d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f18964e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ q f18965f;

    p(q qVar, int i5, int i6) {
        this.f18965f = qVar;
        this.f18963d = i5;
        this.f18964e = i6;
    }

    @Override // g4.n
    final int c() {
        return this.f18965f.d() + this.f18963d + this.f18964e;
    }

    @Override // g4.n
    final int d() {
        return this.f18965f.d() + this.f18963d;
    }

    @Override // g4.n
    final Object[] e() {
        return this.f18965f.e();
    }

    @Override // g4.q
    /* renamed from: f */
    public final q subList(int i5, int i6) {
        j.e(i5, i6, this.f18964e);
        q qVar = this.f18965f;
        int i7 = this.f18963d;
        return qVar.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        j.a(i5, this.f18964e, "index");
        return this.f18965f.get(i5 + this.f18963d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18964e;
    }

    @Override // g4.q, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i5, int i6) {
        return subList(i5, i6);
    }
}
