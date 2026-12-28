package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ArrayList arrayList = null;
        zzbj zzbjVar = null;
        boolean z5 = false;
        boolean z6 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                arrayList = A3.a.u(parcel, D5, LocationRequest.CREATOR);
            } else if (w5 == 2) {
                z5 = A3.a.x(parcel, D5);
            } else if (w5 == 3) {
                z6 = A3.a.x(parcel, D5);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                zzbjVar = (zzbj) A3.a.p(parcel, D5, zzbj.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new LocationSettingsRequest(arrayList, z5, z6, zzbjVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new LocationSettingsRequest[i5];
    }
}
