package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1203f implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.ArrayList arrayList = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                arrayList = A3.a.u(parcel, D9, com.google.android.gms.drive.zzr.CREATOR);
            } else if (w9 != 3) {
                A3.a.L(parcel, D9);
            } else {
                i9 = A3.a.F(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzem(arrayList, i9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzem[i9];
    }
}
