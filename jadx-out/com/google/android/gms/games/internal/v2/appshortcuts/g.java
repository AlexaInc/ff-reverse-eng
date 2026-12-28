package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        android.os.PersistableBundle persistableBundle = null;
        java.lang.Boolean bool = null;
        java.lang.Boolean bool2 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                str = A3.a.q(parcel, D9);
            } else if (w9 == 2) {
                persistableBundle = (android.os.PersistableBundle) A3.a.p(parcel, D9, android.os.PersistableBundle.CREATOR);
            } else if (w9 == 3) {
                bool = A3.a.y(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                bool2 = A3.a.y(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.internal.v2.appshortcuts.zzj(str, persistableBundle, bool, bool2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.internal.v2.appshortcuts.zzj[i9];
    }
}
