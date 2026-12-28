package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzai extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzai> CREATOR = new com.google.android.gms.measurement.internal.C1655h();

    /* renamed from: a, reason: collision with root package name */
    public java.lang.String f19789a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f19790b;

    /* renamed from: c, reason: collision with root package name */
    public com.google.android.gms.measurement.internal.zzqb f19791c;

    /* renamed from: d, reason: collision with root package name */
    public long f19792d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f19793e;

    /* renamed from: f, reason: collision with root package name */
    public java.lang.String f19794f;

    /* renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.zzbh f19795g;

    /* renamed from: h, reason: collision with root package name */
    public long f19796h;

    /* renamed from: i, reason: collision with root package name */
    public com.google.android.gms.measurement.internal.zzbh f19797i;

    /* renamed from: j, reason: collision with root package name */
    public final long f19798j;

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.gms.measurement.internal.zzbh f19799k;

    zzai(com.google.android.gms.measurement.internal.zzai zzaiVar) {
        z3.AbstractC3519k.l(zzaiVar);
        this.f19789a = zzaiVar.f19789a;
        this.f19790b = zzaiVar.f19790b;
        this.f19791c = zzaiVar.f19791c;
        this.f19792d = zzaiVar.f19792d;
        this.f19793e = zzaiVar.f19793e;
        this.f19794f = zzaiVar.f19794f;
        this.f19795g = zzaiVar.f19795g;
        this.f19796h = zzaiVar.f19796h;
        this.f19797i = zzaiVar.f19797i;
        this.f19798j = zzaiVar.f19798j;
        this.f19799k = zzaiVar.f19799k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f19789a, false);
        A3.b.w(parcel, 3, this.f19790b, false);
        A3.b.u(parcel, 4, this.f19791c, i9, false);
        A3.b.r(parcel, 5, this.f19792d);
        A3.b.c(parcel, 6, this.f19793e);
        A3.b.w(parcel, 7, this.f19794f, false);
        A3.b.u(parcel, 8, this.f19795g, i9, false);
        A3.b.r(parcel, 9, this.f19796h);
        A3.b.u(parcel, 10, this.f19797i, i9, false);
        A3.b.r(parcel, 11, this.f19798j);
        A3.b.u(parcel, 12, this.f19799k, i9, false);
        A3.b.b(parcel, a9);
    }

    zzai(java.lang.String str, java.lang.String str2, com.google.android.gms.measurement.internal.zzqb zzqbVar, long j9, boolean z9, java.lang.String str3, com.google.android.gms.measurement.internal.zzbh zzbhVar, long j10, com.google.android.gms.measurement.internal.zzbh zzbhVar2, long j11, com.google.android.gms.measurement.internal.zzbh zzbhVar3) {
        this.f19789a = str;
        this.f19790b = str2;
        this.f19791c = zzqbVar;
        this.f19792d = j9;
        this.f19793e = z9;
        this.f19794f = str3;
        this.f19795g = zzbhVar;
        this.f19796h = j10;
        this.f19797i = zzbhVar2;
        this.f19798j = j11;
        this.f19799k = zzbhVar3;
    }
}
