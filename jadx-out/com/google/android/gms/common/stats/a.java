package com.google.android.gms.common.stats;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.util.ArrayList arrayList = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        java.lang.String str4 = null;
        java.lang.String str5 = null;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        float f9 = 0.0f;
        boolean z9 = false;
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
                case 7:
                case 9:
                default:
                    A3.a.L(parcel, D9);
                    break;
                case 4:
                    str = A3.a.q(parcel, D9);
                    break;
                case 5:
                    i11 = A3.a.F(parcel, D9);
                    break;
                case 6:
                    arrayList = A3.a.s(parcel, D9);
                    break;
                case 8:
                    j10 = A3.a.H(parcel, D9);
                    break;
                case 10:
                    str3 = A3.a.q(parcel, D9);
                    break;
                case 11:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 12:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 13:
                    str4 = A3.a.q(parcel, D9);
                    break;
                case 14:
                    i12 = A3.a.F(parcel, D9);
                    break;
                case 15:
                    f9 = A3.a.B(parcel, D9);
                    break;
                case 16:
                    j11 = A3.a.H(parcel, D9);
                    break;
                case 17:
                    str5 = A3.a.q(parcel, D9);
                    break;
                case 18:
                    z9 = A3.a.x(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.stats.WakeLockEvent(i9, j9, i10, str, i11, arrayList, str2, j10, i12, str3, str4, f9, j11, str5, z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.stats.WakeLockEvent[i9];
    }
}
