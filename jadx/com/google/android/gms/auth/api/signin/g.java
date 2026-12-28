package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = "";
        GoogleSignInAccount googleSignInAccount = null;
        String str2 = "";
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 4) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 7) {
                googleSignInAccount = (GoogleSignInAccount) A3.a.p(parcel, D5, GoogleSignInAccount.CREATOR);
            } else if (w5 != 8) {
                A3.a.L(parcel, D5);
            } else {
                str2 = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new SignInAccount(str, googleSignInAccount, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new SignInAccount[i5];
    }
}
