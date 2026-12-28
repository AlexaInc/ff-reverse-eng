package com.google.android.gms.common.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String[] strArr = null;
        android.database.CursorWindow[] cursorWindowArr = null;
        android.os.Bundle bundle = null;
        int i9 = 0;
        int i10 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                strArr = A3.a.r(parcel, D9);
            } else if (w9 == 2) {
                cursorWindowArr = (android.database.CursorWindow[]) A3.a.t(parcel, D9, android.database.CursorWindow.CREATOR);
            } else if (w9 == 3) {
                i10 = A3.a.F(parcel, D9);
            } else if (w9 == 4) {
                bundle = A3.a.f(parcel, D9);
            } else if (w9 != 1000) {
                A3.a.L(parcel, D9);
            } else {
                i9 = A3.a.F(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        com.google.android.gms.common.data.DataHolder dataHolder = new com.google.android.gms.common.data.DataHolder(i9, strArr, cursorWindowArr, i10, bundle);
        dataHolder.S2();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.data.DataHolder[i9];
    }
}
