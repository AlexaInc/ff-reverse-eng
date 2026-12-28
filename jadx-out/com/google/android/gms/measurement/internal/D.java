package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class D implements android.os.Parcelable.Creator {
    static void a(com.google.android.gms.measurement.internal.zzbh zzbhVar, android.os.Parcel parcel, int i9) {
        java.lang.String str = zzbhVar.f19802a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, str, false);
        A3.b.u(parcel, 3, zzbhVar.f19803b, i9, false);
        A3.b.w(parcel, 4, zzbhVar.f19804c, false);
        A3.b.r(parcel, 5, zzbhVar.f19805d);
        A3.b.b(parcel, a9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        long j9 = 0;
        java.lang.String str = null;
        com.google.android.gms.measurement.internal.zzbf zzbfVar = null;
        java.lang.String str2 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                zzbfVar = (com.google.android.gms.measurement.internal.zzbf) A3.a.p(parcel, D9, com.google.android.gms.measurement.internal.zzbf.CREATOR);
            } else if (w9 == 4) {
                str2 = A3.a.q(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                j9 = A3.a.H(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.measurement.internal.zzbh(str, zzbfVar, str2, j9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.measurement.internal.zzbh[i9];
    }
}
