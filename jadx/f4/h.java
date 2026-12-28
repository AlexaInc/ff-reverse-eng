package f4;

import j$.util.Objects;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class h extends i {

    /* renamed from: d, reason: collision with root package name */
    final transient int f18725d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f18726e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ i f18727f;

    h(i iVar, int i5, int i6) {
        Objects.requireNonNull(iVar);
        this.f18727f = iVar;
        this.f18725d = i5;
        this.f18726e = i6;
    }

    @Override // f4.d
    final Object[] b() {
        return this.f18727f.b();
    }

    @Override // f4.d
    final int c() {
        return this.f18727f.c() + this.f18725d;
    }

    @Override // f4.d
    final int d() {
        return this.f18727f.c() + this.f18725d + this.f18726e;
    }

    @Override // f4.i
    /* renamed from: g */
    public final i subList(int i5, int i6) {
        s.d(i5, i6, this.f18726e);
        int i7 = this.f18725d;
        return this.f18727f.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        s.b(i5, this.f18726e, "index");
        return this.f18727f.get(i5 + this.f18725d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18726e;
    }

    @Override // f4.i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i5, int i6) {
        return subList(i5, i6);
    }
}
