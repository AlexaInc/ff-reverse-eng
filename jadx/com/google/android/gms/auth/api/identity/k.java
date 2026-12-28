package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k implements Parcelable.Creator {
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
        String str7 = null;
        PublicKeyCredential publicKeyCredential = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    str = A3.a.q(parcel, D5);
                    break;
                case 2:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 3:
                    str3 = A3.a.q(parcel, D5);
                    break;
                case 4:
                    str4 = A3.a.q(parcel, D5);
                    break;
                case 5:
                    uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 6:
                    str5 = A3.a.q(parcel, D5);
                    break;
                case 7:
                    str6 = A3.a.q(parcel, D5);
                    break;
                case 8:
                    str7 = A3.a.q(parcel, D5);
                    break;
                case 9:
                    publicKeyCredential = (PublicKeyCredential) A3.a.p(parcel, D5, PublicKeyCredential.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new SignInCredential(str, str2, str3, str4, uri, str5, str6, str7, publicKeyCredential);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new SignInCredential[i5];
    }
}
