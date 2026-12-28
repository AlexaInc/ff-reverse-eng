package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class L implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        boolean z9 = false;
        java.lang.String str = null;
        android.os.IBinder iBinder = null;
        boolean z10 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 2) {
                iBinder = A3.a.E(parcel, D9);
            } else if (w9 == 3) {
                z9 = A3.a.x(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                z10 = A3.a.x(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.zzt(str, iBinder, z9, z10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.zzt[i9];
    }
}
