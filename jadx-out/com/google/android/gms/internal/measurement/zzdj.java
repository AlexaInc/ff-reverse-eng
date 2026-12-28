package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzdj extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.measurement.zzdj> CREATOR = new com.google.android.gms.internal.measurement.M0();

    /* renamed from: a, reason: collision with root package name */
    public final int f18042a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f18043b;

    /* renamed from: c, reason: collision with root package name */
    public final android.content.Intent f18044c;

    public zzdj(int i9, java.lang.String str, android.content.Intent intent) {
        this.f18042a = i9;
        this.f18043b = str;
        this.f18044c = intent;
    }

    public static com.google.android.gms.internal.measurement.zzdj I2(android.app.Activity activity) {
        return new com.google.android.gms.internal.measurement.zzdj(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.measurement.zzdj)) {
            return false;
        }
        com.google.android.gms.internal.measurement.zzdj zzdjVar = (com.google.android.gms.internal.measurement.zzdj) obj;
        return this.f18042a == zzdjVar.f18042a && j$.util.Objects.equals(this.f18043b, zzdjVar.f18043b) && j$.util.Objects.equals(this.f18044c, zzdjVar.f18044c);
    }

    public final int hashCode() {
        return this.f18042a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f18042a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.w(parcel, 2, this.f18043b, false);
        A3.b.u(parcel, 3, this.f18044c, i9, false);
        A3.b.b(parcel, a9);
    }
}
