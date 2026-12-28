package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = null;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = null;
        byte[] bArr = null;
        ArrayList arrayList = null;
        Double d5 = null;
        ArrayList arrayList2 = null;
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = null;
        Integer num = null;
        TokenBinding tokenBinding = null;
        String str = null;
        AuthenticationExtensions authenticationExtensions = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) A3.a.p(parcel, D5, PublicKeyCredentialRpEntity.CREATOR);
                    break;
                case 3:
                    publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) A3.a.p(parcel, D5, PublicKeyCredentialUserEntity.CREATOR);
                    break;
                case 4:
                    bArr = A3.a.g(parcel, D5);
                    break;
                case 5:
                    arrayList = A3.a.u(parcel, D5, PublicKeyCredentialParameters.CREATOR);
                    break;
                case 6:
                    d5 = A3.a.A(parcel, D5);
                    break;
                case 7:
                    arrayList2 = A3.a.u(parcel, D5, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 8:
                    authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) A3.a.p(parcel, D5, AuthenticatorSelectionCriteria.CREATOR);
                    break;
                case 9:
                    num = A3.a.G(parcel, D5);
                    break;
                case 10:
                    tokenBinding = (TokenBinding) A3.a.p(parcel, D5, TokenBinding.CREATOR);
                    break;
                case 11:
                    str = A3.a.q(parcel, D5);
                    break;
                case 12:
                    authenticationExtensions = (AuthenticationExtensions) A3.a.p(parcel, D5, AuthenticationExtensions.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new PublicKeyCredentialCreationOptions(publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, bArr, arrayList, d5, arrayList2, authenticatorSelectionCriteria, num, tokenBinding, str, authenticationExtensions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new PublicKeyCredentialCreationOptions[i5];
    }
}
