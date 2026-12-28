package com.google.android.gms.auth.api.signin;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = "";
        com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount = null;
        java.lang.String str2 = "";
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 4) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 7) {
                googleSignInAccount = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) A3.a.p(parcel, D9, com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR);
            } else if (w9 != 8) {
                A3.a.L(parcel, D9);
            } else {
                str2 = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.signin.SignInAccount(str, googleSignInAccount, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.signin.SignInAccount[i9];
    }
}
