package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        long j5 = 50;
        long j6 = Long.MAX_VALUE;
        boolean z5 = true;
        float f5 = 0.0f;
        int i5 = Integer.MAX_VALUE;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                z5 = A3.a.x(parcel, D5);
            } else if (w5 == 2) {
                j5 = A3.a.H(parcel, D5);
            } else if (w5 == 3) {
                f5 = A3.a.B(parcel, D5);
            } else if (w5 == 4) {
                j6 = A3.a.H(parcel, D5);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                i5 = A3.a.F(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzs(z5, j5, f5, j6, i5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new zzs[i5];
    }
}
