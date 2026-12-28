package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = null;
        Uri uri = null;
        byte[] bArr = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) A3.a.p(parcel, D5, PublicKeyCredentialCreationOptions.CREATOR);
            } else if (w5 == 3) {
                uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                bArr = A3.a.g(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new BrowserPublicKeyCredentialCreationOptions(publicKeyCredentialCreationOptions, uri, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new BrowserPublicKeyCredentialCreationOptions[i5];
    }
}
