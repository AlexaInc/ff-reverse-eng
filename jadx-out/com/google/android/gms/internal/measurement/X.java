package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class X extends com.google.android.gms.internal.measurement.AbstractC1311f0 {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f17622a;

    /* renamed from: b, reason: collision with root package name */
    private byte f17623b;

    /* renamed from: c, reason: collision with root package name */
    private int f17624c;

    /* renamed from: d, reason: collision with root package name */
    private int f17625d;

    X() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1311f0
    public final com.google.android.gms.internal.measurement.AbstractC1311f0 a(boolean z9) {
        this.f17623b = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1311f0
    public final com.google.android.gms.internal.measurement.AbstractC1320g0 b() {
        if (this.f17623b == 1 && this.f17622a != null && this.f17624c != 0 && this.f17625d != 0) {
            return new com.google.android.gms.internal.measurement.Z(this.f17622a, false, this.f17624c, null, null, this.f17625d, null);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.f17622a == null) {
            sb.append(" fileOwner");
        }
        if (this.f17623b == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if (this.f17624c == 0) {
            sb.append(" fileChecks");
        }
        if (this.f17625d == 0) {
            sb.append(" filePurpose");
        }
        throw new java.lang.IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1311f0
    final com.google.android.gms.internal.measurement.AbstractC1311f0 c(int i9) {
        this.f17624c = i9;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1311f0
    public final com.google.android.gms.internal.measurement.AbstractC1311f0 d(int i9) {
        this.f17625d = 1;
        return this;
    }

    public final com.google.android.gms.internal.measurement.AbstractC1311f0 e(java.lang.String str) {
        this.f17622a = "";
        return this;
    }
}
