package l4;

import java.util.AbstractMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T5 extends N5 {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ U5 f21195c;

    T5(U5 u5) {
        this.f21195c = u5;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i5) {
        int i6;
        Object[] objArr;
        Object[] objArr2;
        i6 = this.f21195c.f21207e;
        G1.a(i5, i6, "index");
        U5 u5 = this.f21195c;
        objArr = u5.f21206d;
        int i7 = i5 + i5;
        Object obj = objArr[i7];
        obj.getClass();
        objArr2 = u5.f21206d;
        Object obj2 = objArr2[i7 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i5;
        i5 = this.f21195c.f21207e;
        return i5;
    }
}
