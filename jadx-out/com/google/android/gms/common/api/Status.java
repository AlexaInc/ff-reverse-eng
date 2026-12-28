package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class Status extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable, w3.i {

    /* renamed from: a, reason: collision with root package name */
    private final int f15809a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15810b;

    /* renamed from: c, reason: collision with root package name */
    private final android.app.PendingIntent f15811c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.ConnectionResult f15812d;

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f15801e = new com.google.android.gms.common.api.Status(-1);

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f15802f = new com.google.android.gms.common.api.Status(0);

    /* renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f15803g = new com.google.android.gms.common.api.Status(14);

    /* renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f15804h = new com.google.android.gms.common.api.Status(8);

    /* renamed from: i, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f15805i = new com.google.android.gms.common.api.Status(15);

    /* renamed from: j, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f15806j = new com.google.android.gms.common.api.Status(16);

    /* renamed from: k, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f15807k = new com.google.android.gms.common.api.Status(17);

    /* renamed from: l, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f15808l = new com.google.android.gms.common.api.Status(18);

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.api.Status> CREATOR = new com.google.android.gms.common.api.h();

    Status(int i9, java.lang.String str, android.app.PendingIntent pendingIntent, com.google.android.gms.common.ConnectionResult connectionResult) {
        this.f15809a = i9;
        this.f15810b = str;
        this.f15811c = pendingIntent;
        this.f15812d = connectionResult;
    }

    public com.google.android.gms.common.ConnectionResult I2() {
        return this.f15812d;
    }

    public android.app.PendingIntent J2() {
        return this.f15811c;
    }

    public int K2() {
        return this.f15809a;
    }

    public java.lang.String L2() {
        return this.f15810b;
    }

    public boolean M2() {
        return this.f15811c != null;
    }

    public boolean N2() {
        return this.f15809a <= 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.common.api.Status)) {
            return false;
        }
        com.google.android.gms.common.api.Status status = (com.google.android.gms.common.api.Status) obj;
        return this.f15809a == status.f15809a && z3.AbstractC3517i.a(this.f15810b, status.f15810b) && z3.AbstractC3517i.a(this.f15811c, status.f15811c) && z3.AbstractC3517i.a(this.f15812d, status.f15812d);
    }

    @Override // w3.i
    public com.google.android.gms.common.api.Status getStatus() {
        return this;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f15809a), this.f15810b, this.f15811c, this.f15812d);
    }

    public java.lang.String toString() {
        z3.AbstractC3517i.a c9 = z3.AbstractC3517i.c(this);
        c9.a("statusCode", zza());
        c9.a("resolution", this.f15811c);
        return c9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, K2());
        A3.b.w(parcel, 2, L2(), false);
        A3.b.u(parcel, 3, this.f15811c, i9, false);
        A3.b.u(parcel, 4, I2(), i9, false);
        A3.b.b(parcel, a9);
    }

    public final java.lang.String zza() {
        java.lang.String str = this.f15810b;
        return str != null ? str : w3.AbstractC3361b.a(this.f15809a);
    }

    public Status(int i9) {
        this(i9, (java.lang.String) null);
    }

    public Status(com.google.android.gms.common.ConnectionResult connectionResult, java.lang.String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i9, java.lang.String str) {
        this(i9, str, (android.app.PendingIntent) null);
    }

    public Status(com.google.android.gms.common.ConnectionResult connectionResult, java.lang.String str, int i9) {
        this(i9, str, connectionResult.L2(), connectionResult);
    }

    public Status(int i9, java.lang.String str, android.app.PendingIntent pendingIntent) {
        this(i9, str, pendingIntent, null);
    }
}
