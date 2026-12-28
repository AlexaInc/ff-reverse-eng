package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.ArrayList arrayList = null;
        com.google.android.gms.location.zzbj zzbjVar = null;
        boolean z9 = false;
        boolean z10 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                arrayList = A3.a.u(parcel, D9, com.google.android.gms.location.LocationRequest.CREATOR);
            } else if (w9 == 2) {
                z9 = A3.a.x(parcel, D9);
            } else if (w9 == 3) {
                z10 = A3.a.x(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                zzbjVar = (com.google.android.gms.location.zzbj) A3.a.p(parcel, D9, com.google.android.gms.location.zzbj.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.LocationSettingsRequest(arrayList, z9, z10, zzbjVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.LocationSettingsRequest[i9];
    }
}
