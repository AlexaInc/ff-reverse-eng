package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        byte[] bArr = null;
        byte[] bArr2 = null;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                bArr = A3.a.g(parcel, D5);
            } else if (w5 == 3) {
                bArr2 = A3.a.g(parcel, D5);
            } else if (w5 == 4) {
                bArr3 = A3.a.g(parcel, D5);
            } else if (w5 == 5) {
                bArr4 = A3.a.g(parcel, D5);
            } else if (w5 != 6) {
                A3.a.L(parcel, D5);
            } else {
                bArr5 = A3.a.g(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new AuthenticatorAssertionResponse(bArr, bArr2, bArr3, bArr4, bArr5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new AuthenticatorAssertionResponse[i5];
    }
}
