package com.google.android.gms.internal.play_billing;

import j$.util.Objects;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class I extends J {

    /* renamed from: d, reason: collision with root package name */
    final transient int f15216d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f15217e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ J f15218f;

    I(J j5, int i5, int i6) {
        Objects.requireNonNull(j5);
        this.f15218f = j5;
        this.f15216d = i5;
        this.f15217e = i6;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int c() {
        return this.f15218f.d() + this.f15216d + this.f15217e;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int d() {
        return this.f15218f.d() + this.f15216d;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final boolean f() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final Object[] g() {
        return this.f15218f.g();
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC1230w.a(i5, this.f15217e, "index");
        return this.f15218f.get(i5 + this.f15216d);
    }

    @Override // com.google.android.gms.internal.play_billing.J
    /* renamed from: h */
    public final J subList(int i5, int i6) {
        AbstractC1230w.d(i5, i6, this.f15217e);
        int i7 = this.f15216d;
        return this.f15218f.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15217e;
    }

    @Override // com.google.android.gms.internal.play_billing.J, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i5, int i6) {
        return subList(i5, i6);
    }
}
