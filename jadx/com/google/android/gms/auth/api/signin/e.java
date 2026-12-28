package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ArrayList arrayList = null;
        Account account = null;
        String str = null;
        String str2 = null;
        ArrayList arrayList2 = null;
        String str3 = null;
        int i5 = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 2:
                    arrayList = A3.a.u(parcel, D5, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) A3.a.p(parcel, D5, Account.CREATOR);
                    break;
                case 4:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 5:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 6:
                    z7 = A3.a.x(parcel, D5);
                    break;
                case 7:
                    str = A3.a.q(parcel, D5);
                    break;
                case 8:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 9:
                    arrayList2 = A3.a.u(parcel, D5, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    str3 = A3.a.q(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new GoogleSignInOptions(i5, arrayList, account, z5, z6, z7, str, str2, arrayList2, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new GoogleSignInOptions[i5];
    }
}
