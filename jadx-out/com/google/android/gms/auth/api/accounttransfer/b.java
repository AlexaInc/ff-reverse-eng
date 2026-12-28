package com.google.android.gms.auth.api.accounttransfer;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.util.ArrayList arrayList = null;
        java.util.ArrayList arrayList2 = null;
        java.util.ArrayList arrayList3 = null;
        java.util.ArrayList arrayList4 = null;
        java.util.ArrayList arrayList5 = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 2:
                    arrayList = A3.a.s(parcel, D9);
                    break;
                case 3:
                    arrayList2 = A3.a.s(parcel, D9);
                    break;
                case 4:
                    arrayList3 = A3.a.s(parcel, D9);
                    break;
                case 5:
                    arrayList4 = A3.a.s(parcel, D9);
                    break;
                case 6:
                    arrayList5 = A3.a.s(parcel, D9);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.auth.api.accounttransfer.zzs(i9, arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.auth.api.accounttransfer.zzs[i9];
    }
}
