package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.measurement.internal.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1295h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        zzqb zzqbVar = null;
        String str3 = null;
        zzbh zzbhVar = null;
        zzbh zzbhVar2 = null;
        zzbh zzbhVar3 = null;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        boolean z5 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    str = A3.a.q(parcel, D5);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    zzqbVar = (zzqb) A3.a.p(parcel, D5, zzqb.CREATOR);
                    break;
                case 5:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 6:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 7:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 8:
                    zzbhVar = (zzbh) A3.a.p(parcel, D5, zzbh.CREATOR);
                    break;
                case 9:
                    j6 = A3.a.H(parcel, D5);
                    break;
                case 10:
                    zzbhVar2 = (zzbh) A3.a.p(parcel, D5, zzbh.CREATOR);
                    break;
                case 11:
                    j7 = A3.a.H(parcel, D5);
                    break;
                case 12:
                    zzbhVar3 = (zzbh) A3.a.p(parcel, D5, zzbh.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new zzai(str, str2, zzqbVar, j5, z5, str3, zzbhVar, j6, zzbhVar2, j7, zzbhVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzai[i5];
    }
}
