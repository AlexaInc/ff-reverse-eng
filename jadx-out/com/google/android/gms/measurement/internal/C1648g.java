package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1648g implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        long j9 = 0;
        long j10 = 0;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 2) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 != 3) {
                A3.a.L(parcel, D9);
            } else {
                j10 = A3.a.H(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.measurement.internal.zzag(j9, i9, j10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.measurement.internal.zzag[i9];
    }
}
