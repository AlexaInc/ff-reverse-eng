package com.google.android.gms.internal.games_v2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        android.content.Intent intent = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            if (A3.a.w(D9) != 1) {
                A3.a.L(parcel, D9);
            } else {
                intent = (android.content.Intent) A3.a.p(parcel, D9, android.content.Intent.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.games_v2.zzaf(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.games_v2.zzaf[i9];
    }
}
