package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        byte[] bArr = null;
        Bundle bundle = null;
        long j5 = 0;
        int i5 = 0;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 2) {
                i6 = A3.a.F(parcel, D5);
            } else if (w5 == 3) {
                j5 = A3.a.H(parcel, D5);
            } else if (w5 == 4) {
                bArr = A3.a.g(parcel, D5);
            } else if (w5 == 5) {
                bundle = A3.a.f(parcel, D5);
            } else if (w5 != 1000) {
                A3.a.L(parcel, D5);
            } else {
                i5 = A3.a.F(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new ProxyRequest(i5, str, i6, j5, bArr, bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new ProxyRequest[i5];
    }
}
