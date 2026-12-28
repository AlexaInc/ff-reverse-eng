package com.google.android.gms.internal.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.List list = com.google.android.gms.internal.location.zzba.f17259l;
        com.google.android.gms.location.LocationRequest locationRequest = null;
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        long j9 = Long.MAX_VALUE;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 != 1) {
                switch (w9) {
                    case 5:
                        list = A3.a.u(parcel, D9, com.google.android.gms.common.internal.ClientIdentity.CREATOR);
                        break;
                    case 6:
                        str = A3.a.q(parcel, D9);
                        break;
                    case 7:
                        z9 = A3.a.x(parcel, D9);
                        break;
                    case 8:
                        z10 = A3.a.x(parcel, D9);
                        break;
                    case 9:
                        z11 = A3.a.x(parcel, D9);
                        break;
                    case 10:
                        str2 = A3.a.q(parcel, D9);
                        break;
                    case 11:
                        z12 = A3.a.x(parcel, D9);
                        break;
                    case 12:
                        z13 = A3.a.x(parcel, D9);
                        break;
                    case 13:
                        str3 = A3.a.q(parcel, D9);
                        break;
                    case 14:
                        j9 = A3.a.H(parcel, D9);
                        break;
                    default:
                        A3.a.L(parcel, D9);
                        break;
                }
            } else {
                locationRequest = (com.google.android.gms.location.LocationRequest) A3.a.p(parcel, D9, com.google.android.gms.location.LocationRequest.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.location.zzba(locationRequest, list, str, z9, z10, z11, str2, z12, z13, str3, j9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.location.zzba[i9];
    }
}
