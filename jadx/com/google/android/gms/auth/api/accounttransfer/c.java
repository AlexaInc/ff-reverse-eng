package com.google.android.gms.auth.api.accounttransfer;

import A3.a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashSet;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        HashSet hashSet = new HashSet();
        int i5 = 0;
        zzw zzwVar = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i5 = A3.a.F(parcel, D5);
                hashSet.add(1);
            } else if (w5 == 2) {
                zzwVar = (zzw) A3.a.p(parcel, D5, zzw.CREATOR);
                hashSet.add(2);
            } else if (w5 == 3) {
                str = A3.a.q(parcel, D5);
                hashSet.add(3);
            } else if (w5 == 4) {
                str2 = A3.a.q(parcel, D5);
                hashSet.add(4);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                str3 = A3.a.q(parcel, D5);
                hashSet.add(5);
            }
        }
        if (parcel.dataPosition() == M5) {
            return new zzu(hashSet, i5, zzwVar, str, str2, str3);
        }
        throw new a.C0007a("Overread allowed size end=" + M5, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzu[i5];
    }
}
