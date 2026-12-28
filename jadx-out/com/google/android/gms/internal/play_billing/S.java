package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class S extends com.google.android.gms.internal.play_billing.J {

    /* renamed from: f, reason: collision with root package name */
    static final com.google.android.gms.internal.play_billing.J f18488f = new com.google.android.gms.internal.play_billing.S(new java.lang.Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    final transient java.lang.Object[] f18489d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f18490e;

    S(java.lang.Object[] objArr, int i9) {
        this.f18489d = objArr;
        this.f18490e = i9;
    }

    @Override // com.google.android.gms.internal.play_billing.J, com.google.android.gms.internal.play_billing.G
    final int b(java.lang.Object[] objArr, int i9) {
        java.lang.Object[] objArr2 = this.f18489d;
        int i10 = this.f18490e;
        java.lang.System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final int c() {
        return this.f18490e;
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
    final java.lang.Object[] g() {
        return this.f18489d;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        com.google.android.gms.internal.play_billing.AbstractC1590w.a(i9, this.f18490e, "index");
        java.lang.Object obj = this.f18489d[i9];
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18490e;
    }
}
