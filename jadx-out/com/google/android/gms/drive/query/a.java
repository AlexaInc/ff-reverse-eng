package com.google.android.gms.drive.query;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.query.internal.zzr zzrVar = null;
        java.lang.String str = null;
        com.google.android.gms.drive.query.SortOrder sortOrder = null;
        java.util.ArrayList arrayList = null;
        java.util.ArrayList arrayList2 = null;
        boolean z9 = false;
        boolean z10 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    zzrVar = (com.google.android.gms.drive.query.internal.zzr) A3.a.p(parcel, D9, com.google.android.gms.drive.query.internal.zzr.CREATOR);
                    break;
                case 2:
                default:
                    A3.a.L(parcel, D9);
                    break;
                case 3:
                    str = A3.a.q(parcel, D9);
                    break;
                case 4:
                    sortOrder = (com.google.android.gms.drive.query.SortOrder) A3.a.p(parcel, D9, com.google.android.gms.drive.query.SortOrder.CREATOR);
                    break;
                case 5:
                    arrayList = A3.a.s(parcel, D9);
                    break;
                case 6:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 7:
                    arrayList2 = A3.a.u(parcel, D9, com.google.android.gms.drive.DriveSpace.CREATOR);
                    break;
                case 8:
                    z10 = A3.a.x(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.query.Query(zzrVar, str, sortOrder, arrayList, z9, arrayList2, z10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.query.Query[i9];
    }
}
