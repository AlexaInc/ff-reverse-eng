package com.google.android.gms.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.internal.zat zatVar = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 != 2) {
                A3.a.L(parcel, D9);
            } else {
                zatVar = (com.google.android.gms.common.internal.zat) A3.a.p(parcel, D9, com.google.android.gms.common.internal.zat.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.signin.internal.zai(i9, zatVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.signin.internal.zai[i9];
    }
}
