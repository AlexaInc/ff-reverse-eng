package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = "";
        java.lang.String str2 = "";
        java.lang.String str3 = str2;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                str2 = A3.a.q(parcel, D9);
            } else if (w9 == 2) {
                str3 = A3.a.q(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                str = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.zzbj(str, str2, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.zzbj[i9];
    }
}
