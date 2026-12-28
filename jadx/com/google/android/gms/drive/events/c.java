package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.DriveSpace;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ArrayList arrayList = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            if (A3.a.w(D5) != 2) {
                A3.a.L(parcel, D5);
            } else {
                arrayList = A3.a.u(parcel, D5, DriveSpace.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzx(arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzx[i5];
    }
}
