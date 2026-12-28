package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        byte[] bArr = null;
        Double d5 = null;
        String str = null;
        ArrayList arrayList = null;
        Integer num = null;
        TokenBinding tokenBinding = null;
        String str2 = null;
        AuthenticationExtensions authenticationExtensions = null;
        Long l5 = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    bArr = A3.a.g(parcel, D5);
                    break;
                case 3:
                    d5 = A3.a.A(parcel, D5);
                    break;
                case 4:
                    str = A3.a.q(parcel, D5);
                    break;
                case 5:
                    arrayList = A3.a.u(parcel, D5, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 6:
                    num = A3.a.G(parcel, D5);
                    break;
                case 7:
                    tokenBinding = (TokenBinding) A3.a.p(parcel, D5, TokenBinding.CREATOR);
                    break;
                case 8:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 9:
                    authenticationExtensions = (AuthenticationExtensions) A3.a.p(parcel, D5, AuthenticationExtensions.CREATOR);
                    break;
                case 10:
                    l5 = A3.a.I(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new PublicKeyCredentialRequestOptions(bArr, d5, str, arrayList, num, tokenBinding, str2, authenticationExtensions, l5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new PublicKeyCredentialRequestOptions[i5];
    }
}
