package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class L0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        String str4 = null;
        long j5 = 0;
        long j6 = 0;
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 2:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 3:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 4:
                    str = A3.a.q(parcel, D5);
                    break;
                case 5:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 6:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 7:
                    bundle = A3.a.f(parcel, D5);
                    break;
                case 8:
                    str4 = A3.a.q(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzdh(j5, j6, z5, str, str2, str3, bundle, str4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzdh[i5];
    }
}
