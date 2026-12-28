package com.google.android.gms.games;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f implements android.os.Parcelable.Creator {
    static void a(com.google.android.gms.games.zzu zzuVar, android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, zzuVar.b0());
        A3.b.w(parcel, 2, zzuVar.zzb(), false);
        A3.b.w(parcel, 3, zzuVar.zza(), false);
        A3.b.w(parcel, 4, zzuVar.a(), false);
        A3.b.b(parcel, a9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        java.lang.String str3 = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                str2 = A3.a.q(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                str3 = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.zzu(i9, str, str2, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.zzu[i9];
    }
}
