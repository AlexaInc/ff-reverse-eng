package com.google.android.gms.common.server.converter;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.server.converter.StringToIntConverter stringToIntConverter = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 != 2) {
                A3.a.L(parcel, D9);
            } else {
                stringToIntConverter = (com.google.android.gms.common.server.converter.StringToIntConverter) A3.a.p(parcel, D9, com.google.android.gms.common.server.converter.StringToIntConverter.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.server.converter.zaa(i9, stringToIntConverter);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.server.converter.zaa[i9];
    }
}
