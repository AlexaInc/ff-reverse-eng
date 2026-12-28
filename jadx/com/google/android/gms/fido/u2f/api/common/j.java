package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        Integer num = null;
        Double d5 = null;
        Uri uri = null;
        byte[] bArr = null;
        ArrayList arrayList = null;
        ChannelIdValue channelIdValue = null;
        String str = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    num = A3.a.G(parcel, D5);
                    break;
                case 3:
                    d5 = A3.a.A(parcel, D5);
                    break;
                case 4:
                    uri = (Uri) A3.a.p(parcel, D5, Uri.CREATOR);
                    break;
                case 5:
                    bArr = A3.a.g(parcel, D5);
                    break;
                case 6:
                    arrayList = A3.a.u(parcel, D5, RegisteredKey.CREATOR);
                    break;
                case 7:
                    channelIdValue = (ChannelIdValue) A3.a.p(parcel, D5, ChannelIdValue.CREATOR);
                    break;
                case 8:
                    str = A3.a.q(parcel, D5);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new SignRequestParams(num, d5, uri, bArr, arrayList, channelIdValue, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new SignRequestParams[i5];
    }
}
