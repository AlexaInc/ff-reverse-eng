package com.google.android.gms.auth.api.accounttransfer;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.HashSet hashSet = new java.util.HashSet();
        int i9 = 0;
        java.lang.String str = null;
        byte[] bArr = null;
        android.app.PendingIntent pendingIntent = null;
        com.google.android.gms.auth.api.accounttransfer.DeviceMetaData deviceMetaData = null;
        int i10 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    hashSet.add(1);
                    break;
                case 2:
                    str = A3.a.q(parcel, D9);
                    hashSet.add(2);
                    break;
                case 3:
                    i10 = A3.a.F(parcel, D9);
                    hashSet.add(3);
                    break;
                case 4:
                    bArr = A3.a.g(parcel, D9);
                    hashSet.add(4);
                    break;
                case 5:
                    pendingIntent = (android.app.PendingIntent) A3.a.p(parcel, D9, android.app.PendingIntent.CREATOR);
                    hashSet.add(5);
                    break;
                case 6:
                    deviceMetaData = (com.google.android.gms.auth.api.accounttransfer.DeviceMetaData) A3.a.p(parcel, D9, com.google.android.gms.auth.api.accounttransfer.DeviceMetaData.CREATOR);
                    hashSet.add(6);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        if (parcel.dataPosition() == M9) {
            return new com.google.android.gms.auth.api.accounttransfer.zzw(hashSet, i9, str, i10, bArr, pendingIntent, deviceMetaData);
        }
        throw new A3.a.C0007a("Overread allowed size end=" + M9, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.accounttransfer.zzw[i9];
    }
}
