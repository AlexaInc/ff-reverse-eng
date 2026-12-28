package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class J implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        android.os.IBinder iBinder = null;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    str = A3.a.q(parcel, D9);
                    break;
                case 2:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 3:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 4:
                    iBinder = A3.a.E(parcel, D9);
                    break;
                case 5:
                    z11 = A3.a.x(parcel, D9);
                    break;
                case 6:
                    z12 = A3.a.x(parcel, D9);
                    break;
                case 7:
                default:
                    A3.a.L(parcel, D9);
                    break;
                case 8:
                    z13 = A3.a.x(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.zzp(str, z9, z10, iBinder, z11, z12, z13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.zzp[i9];
    }
}
