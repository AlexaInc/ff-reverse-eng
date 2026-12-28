package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        String str2 = null;
        zaa zaaVar = null;
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        int i7 = 0;
        boolean z6 = false;
        int i8 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    i5 = A3.a.F(parcel, D5);
                    break;
                case 2:
                    i6 = A3.a.F(parcel, D5);
                    break;
                case 3:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 4:
                    i7 = A3.a.F(parcel, D5);
                    break;
                case 5:
                    z6 = A3.a.x(parcel, D5);
                    break;
                case 6:
                    str = A3.a.q(parcel, D5);
                    break;
                case 7:
                    i8 = A3.a.F(parcel, D5);
                    break;
                case 8:
                    str2 = A3.a.q(parcel, D5);
                    break;
                case 9:
                    zaaVar = (zaa) A3.a.p(parcel, D5, zaa.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new FastJsonResponse.Field(i5, i6, z5, i7, z6, str, i8, str2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new FastJsonResponse.Field[i5];
    }
}
