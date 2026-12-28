package com.google.android.gms.auth.api.accounttransfer;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.HashSet hashSet = new java.util.HashSet();
        int i9 = 0;
        java.util.ArrayList arrayList = null;
        com.google.android.gms.auth.api.accounttransfer.zzs zzsVar = null;
        int i10 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
                hashSet.add(1);
            } else if (w9 == 2) {
                arrayList = A3.a.u(parcel, D9, com.google.android.gms.auth.api.accounttransfer.zzu.CREATOR);
                hashSet.add(2);
            } else if (w9 == 3) {
                i10 = A3.a.F(parcel, D9);
                hashSet.add(3);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                zzsVar = (com.google.android.gms.auth.api.accounttransfer.zzs) A3.a.p(parcel, D9, com.google.android.gms.auth.api.accounttransfer.zzs.CREATOR);
                hashSet.add(4);
            }
        }
        if (parcel.dataPosition() == M9) {
            return new com.google.android.gms.auth.api.accounttransfer.zzo(hashSet, i9, arrayList, i10, zzsVar);
        }
        throw new A3.a.C0007a("Overread allowed size end=" + M9, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.accounttransfer.zzo[i9];
    }
}
