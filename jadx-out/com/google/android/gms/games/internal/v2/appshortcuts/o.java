package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        android.content.ComponentName componentName = null;
        java.lang.String str2 = null;
        long j9 = 0;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                j9 = A3.a.H(parcel, D9);
            } else if (w9 == 2) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 3) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 4) {
                componentName = (android.content.ComponentName) A3.a.p(parcel, D9, android.content.ComponentName.CREATOR);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                str2 = A3.a.q(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.internal.v2.appshortcuts.zzs(j9, str, i9, componentName, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.internal.v2.appshortcuts.zzs[i9];
    }
}
