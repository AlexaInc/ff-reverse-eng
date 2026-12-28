package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        byte[] bArr = null;
        byte[] bArr2 = null;
        boolean z5 = false;
        boolean z6 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    str = A3.a.q(parcel, D5);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 3:
                    bArr = A3.a.g(parcel, D5);
                    break;
                case 4:
                    bArr2 = A3.a.g(parcel, D5);
                    break;
                case 5:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 6:
                    z6 = A3.a.x(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new FidoCredentialDetails(str, str2, bArr, bArr2, z5, z6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new FidoCredentialDetails[i5];
    }
}
