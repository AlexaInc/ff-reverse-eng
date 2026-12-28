package com.google.android.gms.auth.api.identity;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions passwordRequestOptions = null;
        com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptions = null;
        java.lang.String str = null;
        com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions = null;
        com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions = null;
        boolean z9 = false;
        int i9 = 0;
        boolean z10 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    passwordRequestOptions = (com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions) A3.a.p(parcel, D9, com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions.CREATOR);
                    break;
                case 2:
                    googleIdTokenRequestOptions = (com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions) A3.a.p(parcel, D9, com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions.CREATOR);
                    break;
                case 3:
                    str = A3.a.q(parcel, D9);
                    break;
                case 4:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 5:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 6:
                    passkeysRequestOptions = (com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions) A3.a.p(parcel, D9, com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions.CREATOR);
                    break;
                case 7:
                    passkeyJsonRequestOptions = (com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions) A3.a.p(parcel, D9, com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions.CREATOR);
                    break;
                case 8:
                    z10 = A3.a.x(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.identity.BeginSignInRequest(passwordRequestOptions, googleIdTokenRequestOptions, str, z9, i9, passkeysRequestOptions, passkeyJsonRequestOptions, z10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.identity.BeginSignInRequest[i9];
    }
}
