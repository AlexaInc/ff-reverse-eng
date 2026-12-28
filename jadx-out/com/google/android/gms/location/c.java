package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        long j9 = 3600000;
        long j10 = 600000;
        long j11 = Long.MAX_VALUE;
        long j12 = 0;
        int i9 = 102;
        boolean z9 = false;
        int i10 = com.google.protobuf.Reader.READ_DONE;
        float f9 = 0.0f;
        boolean z10 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 2:
                    j9 = A3.a.H(parcel, D9);
                    break;
                case 3:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 4:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 5:
                    j11 = A3.a.H(parcel, D9);
                    break;
                case 6:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 7:
                    f9 = A3.a.B(parcel, D9);
                    break;
                case 8:
                    j12 = A3.a.H(parcel, D9);
                    break;
                case 9:
                    z10 = A3.a.x(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.location.LocationRequest(i9, j9, j10, z9, j11, i10, f9, j12, z10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.location.LocationRequest[i9];
    }
}
