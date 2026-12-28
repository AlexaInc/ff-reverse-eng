package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class T5 extends l4.N5 {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ l4.U5 f28010c;

    T5(l4.U5 u52) {
        this.f28010c = u52;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object get(int i9) {
        int i10;
        java.lang.Object[] objArr;
        java.lang.Object[] objArr2;
        i10 = this.f28010c.f28022e;
        l4.G1.a(i9, i10, "index");
        l4.U5 u52 = this.f28010c;
        objArr = u52.f28021d;
        int i11 = i9 + i9;
        java.lang.Object obj = objArr[i11];
        obj.getClass();
        objArr2 = u52.f28021d;
        java.lang.Object obj2 = objArr2[i11 + 1];
        obj2.getClass();
        return new java.util.AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i9;
        i9 = this.f28010c.f28022e;
        return i9;
    }
}
