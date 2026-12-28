package com.google.android.gms.auth.api.proxy;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        android.app.PendingIntent pendingIntent = null;
        android.os.Bundle bundle = null;
        byte[] bArr = null;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i10 = A3.a.F(parcel, D9);
            } else if (w9 == 2) {
                pendingIntent = (android.app.PendingIntent) A3.a.p(parcel, D9, android.app.PendingIntent.CREATOR);
            } else if (w9 == 3) {
                i11 = A3.a.F(parcel, D9);
            } else if (w9 == 4) {
                bundle = A3.a.f(parcel, D9);
            } else if (w9 == 5) {
                bArr = A3.a.g(parcel, D9);
            } else if (w9 != 1000) {
                A3.a.L(parcel, D9);
            } else {
                i9 = A3.a.F(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.proxy.ProxyResponse(i9, i10, pendingIntent, i11, bundle, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.proxy.ProxyResponse[i9];
    }
}
