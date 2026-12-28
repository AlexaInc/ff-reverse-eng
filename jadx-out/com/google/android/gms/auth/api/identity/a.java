package com.google.android.gms.auth.api.identity;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.ArrayList arrayList = null;
        java.lang.String str = null;
        android.accounts.Account account = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        android.os.Bundle bundle = null;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    arrayList = A3.a.u(parcel, D9, com.google.android.gms.common.api.Scope.CREATOR);
                    break;
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 4:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 5:
                    account = (android.accounts.Account) A3.a.p(parcel, D9, android.accounts.Account.CREATOR);
                    break;
                case 6:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 7:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 8:
                    z11 = A3.a.x(parcel, D9);
                    break;
                case 9:
                    bundle = A3.a.f(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.identity.AuthorizationRequest(arrayList, str, z9, z10, account, str2, str3, z11, bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.identity.AuthorizationRequest[i9];
    }
}
