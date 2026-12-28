package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class I extends com.google.android.gms.internal.play_billing.J {

    /* renamed from: d, reason: collision with root package name */
    final transient int f18299d;

    /* renamed from: e, reason: collision with root package name */
    final transient int f18300e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.play_billing.J f18301f;

    I(com.google.android.gms.internal.play_billing.J j9, int i9, int i10) {
        j$.util.Objects.requireNonNull(j9);
        this.f18301f = j9;
        this.f18299d = i9;
        this.f18300e = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int c() {
        return this.f18301f.d() + this.f18299d + this.f18300e;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int d() {
        return this.f18301f.d() + this.f18299d;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final boolean f() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final java.lang.Object[] g() {
        return this.f18301f.g();
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        com.google.android.gms.internal.play_billing.AbstractC1590w.a(i9, this.f18300e, "index");
        return this.f18301f.get(i9 + this.f18299d);
    }

    @Override // com.google.android.gms.internal.play_billing.J
    /* renamed from: h */
    public final com.google.android.gms.internal.play_billing.J subList(int i9, int i10) {
        com.google.android.gms.internal.play_billing.AbstractC1590w.d(i9, i10, this.f18300e);
        int i11 = this.f18299d;
        return this.f18301f.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18300e;
    }

    @Override // com.google.android.gms.internal.play_billing.J, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int i9, int i10) {
        return subList(i9, i10);
    }
}
