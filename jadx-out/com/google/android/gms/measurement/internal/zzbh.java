package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbh extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzbh> CREATOR = new com.google.android.gms.measurement.internal.D();

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f19802a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.zzbf f19803b;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.String f19804c;

    /* renamed from: d, reason: collision with root package name */
    public final long f19805d;

    zzbh(com.google.android.gms.measurement.internal.zzbh zzbhVar, long j9) {
        z3.AbstractC3519k.l(zzbhVar);
        this.f19802a = zzbhVar.f19802a;
        this.f19803b = zzbhVar.f19803b;
        this.f19804c = zzbhVar.f19804c;
        this.f19805d = j9;
    }

    public final java.lang.String toString() {
        return "origin=" + this.f19804c + ",name=" + this.f19802a + ",params=" + java.lang.String.valueOf(this.f19803b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.measurement.internal.D.a(this, parcel, i9);
    }

    public zzbh(java.lang.String str, com.google.android.gms.measurement.internal.zzbf zzbfVar, java.lang.String str2, long j9) {
        this.f19802a = str;
        this.f19803b = zzbfVar;
        this.f19804c = str2;
        this.f19805d = j9;
    }
}
