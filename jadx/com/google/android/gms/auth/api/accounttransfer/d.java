package com.google.android.gms.auth.api.accounttransfer;

import A3.a;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        HashSet hashSet = new HashSet();
        int i5 = 0;
        String str = null;
        byte[] bArr = null;
        PendingIntent pendingIntent = null;
        DeviceMetaData deviceMetaData = null;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    hashSet.add(1);
                    break;
                case 2:
                    str = A3.a.q(parcel, D5);
                    hashSet.add(2);
                    break;
                case 3:
                    i6 = A3.a.F(parcel, D5);
                    hashSet.add(3);
                    break;
                case 4:
                    bArr = A3.a.g(parcel, D5);
                    hashSet.add(4);
                    break;
                case 5:
                    pendingIntent = (PendingIntent) A3.a.p(parcel, D5, PendingIntent.CREATOR);
                    hashSet.add(5);
                    break;
                case 6:
                    deviceMetaData = (DeviceMetaData) A3.a.p(parcel, D5, DeviceMetaData.CREATOR);
                    hashSet.add(6);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        if (parcel.dataPosition() == M5) {
            return new zzw(hashSet, i5, str, i6, bArr, pendingIntent, deviceMetaData);
        }
        throw new a.C0007a("Overread allowed size end=" + M5, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzw[i5];
    }
}
