package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class F5 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        byte[] bArr = null;
        java.lang.String str = null;
        android.os.Bundle bundle = null;
        java.lang.String str2 = null;
        long j9 = 0;
        long j10 = 0;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 2:
                    bArr = A3.a.g(parcel, D9);
                    break;
                case 3:
                    str = A3.a.q(parcel, D9);
                    break;
                case 4:
                    bundle = A3.a.f(parcel, D9);
                    break;
                case 5:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 6:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 7:
                    str2 = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.measurement.internal.zzpa(j9, bArr, str, bundle, i9, j10, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.measurement.internal.zzpa[i9];
    }
}
