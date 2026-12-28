package com.google.android.gms.fido.u2f.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.Integer num = null;
        java.lang.Double d9 = null;
        android.net.Uri uri = null;
        java.util.ArrayList arrayList = null;
        java.util.ArrayList arrayList2 = null;
        com.google.android.gms.fido.u2f.api.common.ChannelIdValue channelIdValue = null;
        java.lang.String str = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 2:
                    num = A3.a.G(parcel, D9);
                    break;
                case 3:
                    d9 = A3.a.A(parcel, D9);
                    break;
                case 4:
                    uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
                    break;
                case 5:
                    arrayList = A3.a.u(parcel, D9, com.google.android.gms.fido.u2f.api.common.RegisterRequest.CREATOR);
                    break;
                case 6:
                    arrayList2 = A3.a.u(parcel, D9, com.google.android.gms.fido.u2f.api.common.RegisteredKey.CREATOR);
                    break;
                case 7:
                    channelIdValue = (com.google.android.gms.fido.u2f.api.common.ChannelIdValue) A3.a.p(parcel, D9, com.google.android.gms.fido.u2f.api.common.ChannelIdValue.CREATOR);
                    break;
                case 8:
                    str = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.fido.u2f.api.common.RegisterRequestParams(num, d9, uri, arrayList, arrayList2, channelIdValue, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.fido.u2f.api.common.RegisterRequestParams[i9];
    }
}
