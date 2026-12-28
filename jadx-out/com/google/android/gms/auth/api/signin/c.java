package com.google.android.gms.auth.api.signin;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements android.os.Parcelable.Creator {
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
        java.util.ArrayList arrayList = null;
        java.lang.String str7 = null;
        java.lang.String str8 = null;
        long j9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 4:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 5:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 6:
                    uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 7:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 8:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 9:
                    str6 = A3.a.q(parcel, D9);
                    break;
                case 10:
                    arrayList = A3.a.u(parcel, D9, com.google.android.gms.common.api.Scope.CREATOR);
                    break;
                case 11:
                    str7 = A3.a.q(parcel, D9);
                    break;
                case 12:
                    str8 = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.signin.GoogleSignInAccount(str, str2, str3, str4, uri, str5, j9, str6, arrayList, str7, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.signin.GoogleSignInAccount[i9];
    }
}
