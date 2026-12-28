package com.google.android.gms.internal.play_billing;

import j$.util.Objects;
import java.util.AbstractMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T extends J {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ U f15408d;

    T(U u5) {
        Objects.requireNonNull(u5);
        this.f15408d = u5;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i5) {
        int i6;
        Object[] objArr;
        Object[] objArr2;
        U u5 = this.f15408d;
        i6 = u5.f15414e;
        AbstractC1230w.a(i5, i6, "index");
        objArr = u5.f15413d;
        int i7 = i5 + i5;
        Object obj = objArr[i7];
        Objects.requireNonNull(obj);
        objArr2 = u5.f15413d;
        Object obj2 = objArr2[i7 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i5;
        i5 = this.f15408d.f15414e;
        return i5;
    }
}
