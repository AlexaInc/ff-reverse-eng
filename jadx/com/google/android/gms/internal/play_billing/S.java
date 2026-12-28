package com.google.android.gms.internal.play_billing;

import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class S extends J {

    /* renamed from: f, reason: collision with root package name */
    static final J f15405f = new S(new Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient Object[] f15406d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f15407e;

    S(Object[] objArr, int i5) {
        this.f15406d = objArr;
        this.f15407e = i5;
    }

    @Override // com.google.android.gms.internal.play_billing.J, com.google.android.gms.internal.play_billing.G
    final int b(Object[] objArr, int i5) {
        Object[] objArr2 = this.f15406d;
        int i6 = this.f15407e;
        System.arraycopy(objArr2, 0, objArr, 0, i6);
        return i6;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int c() {
        return this.f15407e;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final boolean f() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final Object[] g() {
        return this.f15406d;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC1230w.a(i5, this.f15407e, "index");
        Object obj = this.f15406d[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15407e;
    }
}
