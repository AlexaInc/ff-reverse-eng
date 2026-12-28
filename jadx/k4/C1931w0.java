package k4;

import j$.util.Objects;
import java.util.AbstractMap;

/* renamed from: k4.w0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1931w0 extends AbstractC1767h0 {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1942x0 f20575d;

    C1931w0(C1942x0 c1942x0) {
        this.f20575d = c1942x0;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i5) {
        int i6;
        Object[] objArr;
        Object[] objArr2;
        i6 = this.f20575d.f20585e;
        r.a(i5, i6, "index");
        objArr = this.f20575d.f20584d;
        int i7 = i5 + i5;
        Object obj = objArr[i7];
        Objects.requireNonNull(obj);
        objArr2 = this.f20575d.f20584d;
        Object obj2 = objArr2[i7 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i5;
        i5 = this.f20575d.f20585e;
        return i5;
    }
}
