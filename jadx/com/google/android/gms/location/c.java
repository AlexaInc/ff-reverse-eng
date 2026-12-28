package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        long j5 = 3600000;
        long j6 = 600000;
        long j7 = Long.MAX_VALUE;
        long j8 = 0;
        int i5 = 102;
        boolean z5 = false;
        int i6 = Integer.MAX_VALUE;
        float f5 = 0.0f;
        boolean z6 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 2:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 3:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 4:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 5:
                    j7 = A3.a.H(parcel, D5);
                    break;
                case 6:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 7:
                    f5 = A3.a.B(parcel, D5);
                    break;
                case 8:
                    j8 = A3.a.H(parcel, D5);
                    break;
                case 9:
                    z6 = A3.a.x(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new LocationRequest(i5, j5, j6, z5, j7, i6, f5, j8, z6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new LocationRequest[i5];
    }
}
