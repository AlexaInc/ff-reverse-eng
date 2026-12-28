package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class l implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        long j9 = 50;
        long j10 = Long.MAX_VALUE;
        boolean z9 = true;
        float f9 = 0.0f;
        int i9 = com.google.protobuf.Reader.READ_DONE;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                z9 = A3.a.x(parcel, D9);
            } else if (w9 == 2) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 3) {
                f9 = A3.a.B(parcel, D9);
            } else if (w9 == 4) {
                j10 = A3.a.H(parcel, D9);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                i9 = A3.a.F(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.zzs(z9, j9, f9, j10, i9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.zzs[i9];
    }
}
