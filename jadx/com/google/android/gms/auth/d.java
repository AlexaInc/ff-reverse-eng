package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        Long l5 = null;
        ArrayList arrayList = null;
        String str2 = null;
        int i5 = 0;
        boolean z5 = false;
        boolean z6 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 2:
                    str = A3.a.q(parcel, D5);
                    break;
                case 3:
                    l5 = A3.a.I(parcel, D5);
                    break;
                case 4:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 5:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 6:
                    arrayList = A3.a.s(parcel, D5);
                    break;
                case 7:
                    str2 = A3.a.q(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new TokenData(i5, str, l5, z5, z6, arrayList, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new TokenData[i5];
    }
}
