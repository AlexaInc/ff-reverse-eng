package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        IBinder iBinder = null;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    str = A3.a.q(parcel, D5);
                    break;
                case 2:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 3:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 4:
                    iBinder = A3.a.E(parcel, D5);
                    break;
                case 5:
                    z7 = A3.a.x(parcel, D5);
                    break;
                case 6:
                    z8 = A3.a.x(parcel, D5);
                    break;
                case 7:
                default:
                    A3.a.L(parcel, D5);
                    break;
                case 8:
                    z9 = A3.a.x(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzp(str, z5, z6, iBinder, z7, z8, z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzp[i5];
    }
}
