package com.google.android.gms.auth.api.signin;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.ArrayList arrayList = null;
        android.accounts.Account account = null;
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.util.ArrayList arrayList2 = null;
        java.lang.String str3 = null;
        int i9 = 0;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 2:
                    arrayList = A3.a.u(parcel, D9, com.google.android.gms.common.api.Scope.CREATOR);
                    break;
                case 3:
                    account = (android.accounts.Account) A3.a.p(parcel, D9, android.accounts.Account.CREATOR);
                    break;
                case 4:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 5:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 6:
                    z11 = A3.a.x(parcel, D9);
                    break;
                case 7:
                    str = A3.a.q(parcel, D9);
                    break;
                case 8:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    arrayList2 = A3.a.u(parcel, D9, com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    str3 = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.signin.GoogleSignInOptions(i9, arrayList, account, z9, z10, z11, str, str2, arrayList2, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.signin.GoogleSignInOptions[i9];
    }
}
