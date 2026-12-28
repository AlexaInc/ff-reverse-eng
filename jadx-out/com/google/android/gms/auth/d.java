package com.google.android.gms.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.Long l9 = null;
        java.util.ArrayList arrayList = null;
        java.lang.String str2 = null;
        int i9 = 0;
        boolean z9 = false;
        boolean z10 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 2:
                    str = A3.a.q(parcel, D9);
                    break;
                case 3:
                    l9 = A3.a.I(parcel, D9);
                    break;
                case 4:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 5:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 6:
                    arrayList = A3.a.s(parcel, D9);
                    break;
                case 7:
                    str2 = A3.a.q(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.TokenData(i9, str, l9, z9, z10, arrayList, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.TokenData[i9];
    }
}
