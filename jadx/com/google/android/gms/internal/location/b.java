package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        List list = zzba.f14176l;
        LocationRequest locationRequest = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        long j5 = Long.MAX_VALUE;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 != 1) {
                switch (w5) {
                    case 5:
                        list = A3.a.u(parcel, D5, ClientIdentity.CREATOR);
                        break;
                    case 6:
                        str = A3.a.q(parcel, D5);
                        break;
                    case 7:
                        z5 = A3.a.x(parcel, D5);
                        break;
                    case 8:
                        z6 = A3.a.x(parcel, D5);
                        break;
                    case 9:
                        z7 = A3.a.x(parcel, D5);
                        break;
                    case 10:
                        str2 = A3.a.q(parcel, D5);
                        break;
                    case 11:
                        z8 = A3.a.x(parcel, D5);
                        break;
                    case 12:
                        z9 = A3.a.x(parcel, D5);
                        break;
                    case 13:
                        str3 = A3.a.q(parcel, D5);
                        break;
                    case 14:
                        j5 = A3.a.H(parcel, D5);
                        break;
                    default:
                        A3.a.L(parcel, D5);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) A3.a.p(parcel, D5, LocationRequest.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzba(locationRequest, list, str, z5, z6, z7, str2, z8, z9, str3, j5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new zzba[i5];
    }
}
