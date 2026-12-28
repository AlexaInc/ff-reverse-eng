package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class w implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        byte[] bArr = null;
        byte[] bArr2 = null;
        byte[] bArr3 = null;
        long j9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 2) {
                bArr = A3.a.g(parcel, D9);
            } else if (w9 == 3) {
                bArr2 = A3.a.g(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                bArr3 = A3.a.g(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.fido.fido2.api.common.zzq(j9, bArr, bArr2, bArr3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.fido.fido2.api.common.zzq[i9];
    }
}
