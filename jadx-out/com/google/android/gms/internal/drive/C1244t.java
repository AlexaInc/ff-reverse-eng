package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1244t implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.data.DataHolder dataHolder = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 2) {
                A3.a.L(parcel, D9);
            } else {
                dataHolder = (com.google.android.gms.common.data.DataHolder) A3.a.p(parcel, D9, com.google.android.gms.common.data.DataHolder.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzfv(dataHolder);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzfv[i9];
    }
}
