package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class T extends com.google.android.gms.internal.play_billing.J {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.play_billing.U f18491d;

    T(com.google.android.gms.internal.play_billing.U u9) {
        j$.util.Objects.requireNonNull(u9);
        this.f18491d = u9;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object get(int i9) {
        int i10;
        java.lang.Object[] objArr;
        java.lang.Object[] objArr2;
        com.google.android.gms.internal.play_billing.U u9 = this.f18491d;
        i10 = u9.f18497e;
        com.google.android.gms.internal.play_billing.AbstractC1590w.a(i9, i10, "index");
        objArr = u9.f18496d;
        int i11 = i9 + i9;
        java.lang.Object obj = objArr[i11];
        j$.util.Objects.requireNonNull(obj);
        objArr2 = u9.f18496d;
        java.lang.Object obj2 = objArr2[i11 + 1];
        j$.util.Objects.requireNonNull(obj2);
        return new java.util.AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i9;
        i9 = this.f18491d.f18497e;
        return i9;
    }
}
