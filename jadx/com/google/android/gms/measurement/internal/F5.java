package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        byte[] bArr = null;
        String str = null;
        Bundle bundle = null;
        String str2 = null;
        long j5 = 0;
        long j6 = 0;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 2:
                    bArr = A3.a.g(parcel, D5);
                    break;
                case 3:
                    str = A3.a.q(parcel, D5);
                    break;
                case 4:
                    bundle = A3.a.f(parcel, D5);
                    break;
                case 5:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 6:
                    j6 = A3.a.H(parcel, D5);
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
        return new zzpa(j5, bArr, str, bundle, i5, j6, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzpa[i5];
    }
}
