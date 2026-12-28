package com.google.android.gms.internal.play_billing;

import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class W extends J {

    /* renamed from: d, reason: collision with root package name */
    private final transient Object[] f15427d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f15428e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f15429f;

    W(Object[] objArr, int i5, int i6) {
        this.f15427d = objArr;
        this.f15428e = i5;
        this.f15429f = i6;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC1230w.a(i5, this.f15429f, "index");
        Object obj = this.f15427d[i5 + i5 + this.f15428e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15429f;
    }
}
