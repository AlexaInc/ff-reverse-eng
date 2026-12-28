package j4;

/* renamed from: j4.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2350m extends j4.AbstractC2343f {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ j4.C2351n f26053d;

    C2350m(j4.C2351n c2351n) {
        this.f26053d = c2351n;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object get(int i9) {
        int i10;
        java.lang.Object[] objArr;
        java.lang.Object[] objArr2;
        i10 = this.f26053d.f26056e;
        j4.U.a(i9, i10, "index");
        objArr = this.f26053d.f26055d;
        int i11 = i9 + i9;
        java.lang.Object obj = objArr[i11];
        j$.util.Objects.requireNonNull(obj);
        objArr2 = this.f26053d.f26055d;
        java.lang.Object obj2 = objArr2[i11 + 1];
        j$.util.Objects.requireNonNull(obj2);
        return new java.util.AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i9;
        i9 = this.f26053d.f26056e;
        return i9;
    }
}
