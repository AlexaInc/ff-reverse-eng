package com.google.android.gms.internal.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.location.zzs zzsVar = com.google.android.gms.internal.location.zzj.f17287e;
        java.util.List list = com.google.android.gms.internal.location.zzj.f17286d;
        java.lang.String str = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                zzsVar = (com.google.android.gms.location.zzs) A3.a.p(parcel, D9, com.google.android.gms.location.zzs.CREATOR);
            } else if (w9 == 2) {
                list = A3.a.u(parcel, D9, com.google.android.gms.common.internal.ClientIdentity.CREATOR);
            } else if (w9 != 3) {
                A3.a.L(parcel, D9);
            } else {
                str = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.location.zzj(zzsVar, list, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.location.zzj[i9];
    }
}
