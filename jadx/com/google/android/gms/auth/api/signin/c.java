package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Uri uri = null;
        String str5 = null;
        String str6 = null;
        ArrayList arrayList = null;
        String str7 = null;
        String str8 = null;
        long j5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    str = A3.a.q(parcel, D5);
                    break;
                case 3:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 5:
                    str4 = A3.a.q(parcel, D5);
                    break;
                case 6:
                    uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 7:
                    str5 = A3.a.q(parcel, D5);
                    break;
                case 8:
                    j5 = A3.a.H(parcel, D5);
                    break;
                case 9:
                    str6 = A3.a.q(parcel, D5);
                    break;
                case 10:
                    arrayList = A3.a.u(parcel, D5, Scope.CREATOR);
                    break;
                case 11:
                    str7 = A3.a.q(parcel, D5);
                    break;
                case 12:
                    str8 = A3.a.q(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new GoogleSignInAccount(str, str2, str3, str4, uri, str5, j5, str6, arrayList, str7, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new GoogleSignInAccount[i5];
    }
}
