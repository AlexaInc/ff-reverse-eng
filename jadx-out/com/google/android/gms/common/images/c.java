package com.google.android.gms.common.images;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        int i9 = 0;
        android.net.Uri uri = null;
        int i10 = 0;
        int i11 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 == 2) {
                uri = (android.net.Uri) A3.a.p(parcel, D9, android.net.Uri.CREATOR);
            } else if (w9 == 3) {
                i10 = A3.a.F(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                i11 = A3.a.F(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.images.WebImage(i9, uri, i10, i11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.images.WebImage[i9];
    }
}
