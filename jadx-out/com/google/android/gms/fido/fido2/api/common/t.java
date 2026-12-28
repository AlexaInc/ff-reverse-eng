package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class t implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = null;
        android.net.Uri uri = null;
        byte[] bArr = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                publicKeyCredentialCreationOptions = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions) A3.a.p(parcel, D9, com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions.CREATOR);
            } else if (w9 == 3) {
                uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                bArr = A3.a.g(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions(publicKeyCredentialCreationOptions, uri, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions[i9];
    }
}
