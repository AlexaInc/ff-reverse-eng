package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1655h implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        com.google.android.gms.measurement.internal.zzqb zzqbVar = null;
        java.lang.String str3 = null;
        com.google.android.gms.measurement.internal.zzbh zzbhVar = null;
        com.google.android.gms.measurement.internal.zzbh zzbhVar2 = null;
        com.google.android.gms.measurement.internal.zzbh zzbhVar3 = null;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    zzqbVar = (com.google.android.gms.measurement.internal.zzqb) A3.a.p(parcel, D9, com.google.android.gms.measurement.internal.zzqb.CREATOR);
                    break;
                case 5:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 6:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 7:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 8:
                    zzbhVar = (com.google.android.gms.measurement.internal.zzbh) A3.a.p(parcel, D9, com.google.android.gms.measurement.internal.zzbh.CREATOR);
                    break;
                case 9:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 10:
                    zzbhVar2 = (com.google.android.gms.measurement.internal.zzbh) A3.a.p(parcel, D9, com.google.android.gms.measurement.internal.zzbh.CREATOR);
                    break;
                case 11:
                    j11 = A3.a.H(parcel, D9);
                    break;
                case 12:
                    zzbhVar3 = (com.google.android.gms.measurement.internal.zzbh) A3.a.p(parcel, D9, com.google.android.gms.measurement.internal.zzbh.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.measurement.internal.zzai(str, str2, zzqbVar, j9, z9, str3, zzbhVar, j10, zzbhVar2, j11, zzbhVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.measurement.internal.zzai[i9];
    }
}
