package com.google.android.gms.common.server.response;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        java.lang.String str = null;
        java.lang.String str2 = null;
        com.google.android.gms.common.server.converter.zaa zaaVar = null;
        int i9 = 0;
        int i10 = 0;
        boolean z9 = false;
        int i11 = 0;
        boolean z10 = false;
        int i12 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            switch (A3.a.w(D9)) {
                case 1:
                    i9 = A3.a.F(parcel, D9);
                    break;
                case 2:
                    i10 = A3.a.F(parcel, D9);
                    break;
                case 3:
                    z9 = A3.a.x(parcel, D9);
                    break;
                case 4:
                    i11 = A3.a.F(parcel, D9);
                    break;
                case 5:
                    z10 = A3.a.x(parcel, D9);
                    break;
                case 6:
                    str = A3.a.q(parcel, D9);
                    break;
                case 7:
                    i12 = A3.a.F(parcel, D9);
                    break;
                case 8:
                    str2 = A3.a.q(parcel, D9);
                    break;
                case 9:
                    zaaVar = (com.google.android.gms.common.server.converter.zaa) A3.a.p(parcel, D9, com.google.android.gms.common.server.converter.zaa.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D9);
                    break;
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.server.response.FastJsonResponse.Field(i9, i10, z9, i11, z10, str, i12, str2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.server.response.FastJsonResponse.Field[i9];
    }
}
