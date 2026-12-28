package com.google.android.gms.auth.api.identity;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class k implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        android.net.Uri uri = null;
        java.lang.String str5 = null;
        java.lang.String str6 = null;
        java.lang.String str7 = null;
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredential publicKeyCredential = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    str = A3.a.q(parcel, D9);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 3:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 5:
                    uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 6:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 7:
                    str6 = A3.a.q(parcel, D9);
                    break;
                case 8:
                    str7 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    publicKeyCredential = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredential) A3.a.p(parcel, D9, com.google.android.gms.fido.fido2.api.common.PublicKeyCredential.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.identity.SignInCredential(str, str2, str3, str4, uri, str5, str6, str7, publicKeyCredential);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.identity.SignInCredential[i9];
    }
}
