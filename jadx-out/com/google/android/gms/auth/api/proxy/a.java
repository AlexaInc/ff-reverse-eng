package com.google.android.gms.auth.api.proxy;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        byte[] bArr = null;
        android.os.Bundle bundle = null;
        long j9 = 0;
        int i9 = 0;
        int i10 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 2) {
                i10 = A3.a.F(parcel, D9);
            } else if (w9 == 3) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 4) {
                bArr = A3.a.g(parcel, D9);
            } else if (w9 == 5) {
                bundle = A3.a.f(parcel, D9);
            } else if (w9 != 1000) {
                A3.a.L(parcel, D9);
            } else {
                i9 = A3.a.F(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.proxy.ProxyRequest(i9, str, i10, j9, bArr, bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.proxy.ProxyRequest[i9];
    }
}
