package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1230o implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        long j9 = 0;
        long j10 = 0;
        java.util.ArrayList arrayList = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 3) {
                j10 = A3.a.H(parcel, D9);
            } else if (w9 == 4) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                arrayList = A3.a.u(parcel, D9, com.google.android.gms.drive.zzh.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzfl(j9, j10, i9, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzfl[i9];
    }
}
