package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class L0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        android.os.Bundle bundle = null;
        java.lang.String str4 = null;
        long j9 = 0;
        long j10 = 0;
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 2:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 3:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 4:
                    str = A3.a.q(parcel, D9);
                    break;
                case 5:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 6:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 7:
                    bundle = A3.a.f(parcel, D9);
                    break;
                case 8:
                    str4 = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.measurement.zzdh(j9, j10, z9, str, str2, str3, bundle, str4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.measurement.zzdh[i9];
    }
}
