package com.google.android.gms.auth.api.accounttransfer;

import A3.a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        HashSet hashSet = new HashSet();
        int i5 = 0;
        ArrayList arrayList = null;
        zzs zzsVar = null;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i5 = A3.a.F(parcel, D5);
                hashSet.add(1);
            } else if (w5 == 2) {
                arrayList = A3.a.u(parcel, D5, zzu.CREATOR);
                hashSet.add(2);
            } else if (w5 == 3) {
                i6 = A3.a.F(parcel, D5);
                hashSet.add(3);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                zzsVar = (zzs) A3.a.p(parcel, D5, zzs.CREATOR);
                hashSet.add(4);
            }
        }
        if (parcel.dataPosition() == M5) {
            return new zzo(hashSet, i5, arrayList, i6, zzsVar);
        }
        throw new a.C0007a("Overread allowed size end=" + M5, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzo[i5];
    }
}
