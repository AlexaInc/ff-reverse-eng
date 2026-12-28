package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1253w implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 2) {
                A3.a.L(parcel, D9);
            } else {
                z9 = A3.a.x(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzfx(z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzfx[i9];
    }
}
