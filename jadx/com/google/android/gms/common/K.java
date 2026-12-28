package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        long j5 = -1;
        String str = null;
        boolean z5 = false;
        int i5 = 0;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                z5 = A3.a.x(parcel, D5);
            } else if (w5 == 2) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 3) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 4) {
                i6 = A3.a.F(parcel, D5);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                j5 = A3.a.H(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzr(z5, str, i5, i6, j5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzr[i5];
    }
}
