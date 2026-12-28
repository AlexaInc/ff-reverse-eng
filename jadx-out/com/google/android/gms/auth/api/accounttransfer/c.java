package com.google.android.gms.auth.api.accounttransfer;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.HashSet hashSet = new java.util.HashSet();
        int i9 = 0;
        com.google.android.gms.auth.api.accounttransfer.zzw zzwVar = null;
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
                hashSet.add(1);
            } else if (w9 == 2) {
                zzwVar = (com.google.android.gms.auth.api.accounttransfer.zzw) A3.a.p(parcel, D9, com.google.android.gms.auth.api.accounttransfer.zzw.CREATOR);
                hashSet.add(2);
            } else if (w9 == 3) {
                str = A3.a.q(parcel, D9);
                hashSet.add(3);
            } else if (w9 == 4) {
                str2 = A3.a.q(parcel, D9);
                hashSet.add(4);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                str3 = A3.a.q(parcel, D9);
                hashSet.add(5);
            }
        }
        if (parcel.dataPosition() == M9) {
            return new com.google.android.gms.auth.api.accounttransfer.zzu(hashSet, i9, zzwVar, str, str2, str3);
        }
        throw new A3.a.C0007a("Overread allowed size end=" + M9, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.accounttransfer.zzu[i9];
    }
}
