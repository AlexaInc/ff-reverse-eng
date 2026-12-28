package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        android.os.Parcelable.Creator creator;
        int M9 = A3.a.M(parcel);
        java.util.ArrayList arrayList = null;
        java.util.ArrayList arrayList2 = null;
        java.util.ArrayList arrayList3 = null;
        java.util.ArrayList arrayList4 = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                arrayList = A3.a.s(parcel, D9);
            } else if (w9 == 2) {
                creator = android.content.pm.ShortcutInfo.CREATOR;
                arrayList2 = A3.a.u(parcel, D9, creator);
            } else if (w9 == 3) {
                arrayList3 = A3.a.s(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                arrayList4 = A3.a.s(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.games.internal.v2.appshortcuts.zzh(arrayList, arrayList2, arrayList3, arrayList4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.games.internal.v2.appshortcuts.zzh[i9];
    }
}
