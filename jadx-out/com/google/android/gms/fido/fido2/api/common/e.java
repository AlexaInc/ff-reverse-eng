package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        byte[] bArr = null;
        java.lang.Double d9 = null;
        java.lang.String str = null;
        java.util.ArrayList arrayList = null;
        java.lang.Integer num = null;
        com.google.android.gms.fido.fido2.api.common.TokenBinding tokenBinding = null;
        java.lang.String str2 = null;
        com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions authenticationExtensions = null;
        java.lang.Long l9 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    bArr = A3.a.g(parcel, D9);
                    break;
                case 3:
                    d9 = A3.a.A(parcel, D9);
                    break;
                case 4:
                    str = A3.a.q(parcel, D9);
                    break;
                case 5:
                    arrayList = A3.a.u(parcel, D9, com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 6:
                    num = A3.a.G(parcel, D9);
                    break;
                case 7:
                    tokenBinding = (com.google.android.gms.fido.fido2.api.common.TokenBinding) A3.a.p(parcel, D9, com.google.android.gms.fido.fido2.api.common.TokenBinding.CREATOR);
                    break;
                case 8:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    authenticationExtensions = (com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions) A3.a.p(parcel, D9, com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions.CREATOR);
                    break;
                case 10:
                    l9 = A3.a.I(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions(bArr, d9, str, arrayList, num, tokenBinding, str2, authenticationExtensions, l9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions[i9];
    }
}
