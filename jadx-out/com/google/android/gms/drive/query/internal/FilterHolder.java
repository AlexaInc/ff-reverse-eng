package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FilterHolder extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.query.internal.FilterHolder> CREATOR = new com.google.android.gms.drive.query.internal.c();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzb f16234a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzd f16235b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzr f16236c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzv f16237d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzp f16238e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzt f16239f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzn f16240g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzl f16241h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzz f16242i;

    /* renamed from: j, reason: collision with root package name */
    private final com.google.android.gms.drive.query.Filter f16243j;

    FilterHolder(com.google.android.gms.drive.query.internal.zzb zzbVar, com.google.android.gms.drive.query.internal.zzd zzdVar, com.google.android.gms.drive.query.internal.zzr zzrVar, com.google.android.gms.drive.query.internal.zzv zzvVar, com.google.android.gms.drive.query.internal.zzp zzpVar, com.google.android.gms.drive.query.internal.zzt zztVar, com.google.android.gms.drive.query.internal.zzn zznVar, com.google.android.gms.drive.query.internal.zzl zzlVar, com.google.android.gms.drive.query.internal.zzz zzzVar) {
        this.f16234a = zzbVar;
        this.f16235b = zzdVar;
        this.f16236c = zzrVar;
        this.f16237d = zzvVar;
        this.f16238e = zzpVar;
        this.f16239f = zztVar;
        this.f16240g = zznVar;
        this.f16241h = zzlVar;
        this.f16242i = zzzVar;
        if (zzbVar != null) {
            this.f16243j = zzbVar;
            return;
        }
        if (zzdVar != null) {
            this.f16243j = zzdVar;
            return;
        }
        if (zzrVar != null) {
            this.f16243j = zzrVar;
            return;
        }
        if (zzvVar != null) {
            this.f16243j = zzvVar;
            return;
        }
        if (zzpVar != null) {
            this.f16243j = zzpVar;
            return;
        }
        if (zztVar != null) {
            this.f16243j = zztVar;
            return;
        }
        if (zznVar != null) {
            this.f16243j = zznVar;
        } else if (zzlVar != null) {
            this.f16243j = zzlVar;
        } else {
            if (zzzVar == null) {
                throw new java.lang.IllegalArgumentException("At least one filter must be set.");
            }
            this.f16243j = zzzVar;
        }
    }

    public final com.google.android.gms.drive.query.Filter I2() {
        return this.f16243j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16234a, i9, false);
        A3.b.u(parcel, 2, this.f16235b, i9, false);
        A3.b.u(parcel, 3, this.f16236c, i9, false);
        A3.b.u(parcel, 4, this.f16237d, i9, false);
        A3.b.u(parcel, 5, this.f16238e, i9, false);
        A3.b.u(parcel, 6, this.f16239f, i9, false);
        A3.b.u(parcel, 7, this.f16240g, i9, false);
        A3.b.u(parcel, 8, this.f16241h, i9, false);
        A3.b.u(parcel, 9, this.f16242i, i9, false);
        A3.b.b(parcel, a9);
    }
}
