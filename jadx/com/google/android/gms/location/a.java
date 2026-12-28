package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzbe;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = "";
        ArrayList arrayList = null;
        String str2 = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                arrayList = A3.a.u(parcel, D5, zzbe.CREATOR);
            } else if (w5 == 2) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 3) {
                str = A3.a.q(parcel, D5);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                str2 = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new GeofencingRequest(arrayList, i5, str, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new GeofencingRequest[i5];
    }
}
