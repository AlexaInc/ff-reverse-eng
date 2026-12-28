package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D implements Parcelable.Creator {
    static void a(zzbh zzbhVar, Parcel parcel, int i5) {
        String str = zzbhVar.f16719a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, str, false);
        A3.b.u(parcel, 3, zzbhVar.f16720b, i5, false);
        A3.b.w(parcel, 4, zzbhVar.f16721c, false);
        A3.b.r(parcel, 5, zzbhVar.f16722d);
        A3.b.b(parcel, a5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        long j5 = 0;
        String str = null;
        zzbf zzbfVar = null;
        String str2 = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 3) {
                zzbfVar = (zzbf) A3.a.p(parcel, D5, zzbf.CREATOR);
            } else if (w5 == 4) {
                str2 = A3.a.q(parcel, D5);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                j5 = A3.a.H(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzbh(str, zzbfVar, str2, j5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzbh[i5];
    }
}
