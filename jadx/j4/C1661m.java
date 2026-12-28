package j4;

import j$.util.Objects;
import java.util.AbstractMap;

/* renamed from: j4.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1661m extends AbstractC1654f {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1662n f19534d;

    C1661m(C1662n c1662n) {
        this.f19534d = c1662n;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i5) {
        int i6;
        Object[] objArr;
        Object[] objArr2;
        i6 = this.f19534d.f19537e;
        U.a(i5, i6, "index");
        objArr = this.f19534d.f19536d;
        int i7 = i5 + i5;
        Object obj = objArr[i7];
        Objects.requireNonNull(obj);
        objArr2 = this.f19534d.f19536d;
        Object obj2 = objArr2[i7 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i5;
        i5 = this.f19534d.f19537e;
        return i5;
    }
}
