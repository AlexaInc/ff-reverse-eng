package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class p implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        byte[] bArr = null;
        byte[] bArr2 = null;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                bArr = A3.a.g(parcel, D9);
            } else if (w9 == 3) {
                bArr2 = A3.a.g(parcel, D9);
            } else if (w9 == 4) {
                bArr3 = A3.a.g(parcel, D9);
            } else if (w9 == 5) {
                bArr4 = A3.a.g(parcel, D9);
            } else if (w9 != 6) {
                A3.a.L(parcel, D9);
            } else {
                bArr5 = A3.a.g(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse(bArr, bArr2, bArr3, bArr4, bArr5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse[i9];
    }
}
