package k4;

/* renamed from: k4.w0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2631w0 extends k4.AbstractC2467h0 {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ k4.C2642x0 f27213d;

    C2631w0(k4.C2642x0 c2642x0) {
        this.f27213d = c2642x0;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object get(int i9) {
        int i10;
        java.lang.Object[] objArr;
        java.lang.Object[] objArr2;
        i10 = this.f27213d.f27223e;
        k4.r.a(i9, i10, "index");
        objArr = this.f27213d.f27222d;
        int i11 = i9 + i9;
        java.lang.Object obj = objArr[i11];
        j$.util.Objects.requireNonNull(obj);
        objArr2 = this.f27213d.f27222d;
        java.lang.Object obj2 = objArr2[i11 + 1];
        j$.util.Objects.requireNonNull(obj2);
        return new java.util.AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i9;
        i9 = this.f27213d.f27223e;
        return i9;
    }
}
