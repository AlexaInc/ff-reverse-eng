package com.google.android.gms.drive.metadata.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzc extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.metadata.internal.zzc> CREATOR = new M3.b();

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.drive.metadata.CustomPropertyKey f16220a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.String f16221b;

    public zzc(com.google.android.gms.drive.metadata.CustomPropertyKey customPropertyKey, java.lang.String str) {
        z3.AbstractC3519k.m(customPropertyKey, "key");
        this.f16220a = customPropertyKey;
        this.f16221b = str;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == com.google.android.gms.drive.metadata.internal.zzc.class) {
            com.google.android.gms.drive.metadata.internal.zzc zzcVar = (com.google.android.gms.drive.metadata.internal.zzc) obj;
            if (z3.AbstractC3517i.a(this.f16220a, zzcVar.f16220a) && z3.AbstractC3517i.a(this.f16221b, zzcVar.f16221b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16220a, this.f16221b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f16220a, i9, false);
        A3.b.w(parcel, 3, this.f16221b, false);
        A3.b.b(parcel, a9);
    }
}
