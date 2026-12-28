package com.google.android.gms.drive.query;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.DriveSpace;
import com.google.android.gms.drive.query.internal.zzr;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        zzr zzrVar = null;
        String str = null;
        SortOrder sortOrder = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        boolean z5 = false;
        boolean z6 = false;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    zzrVar = (zzr) A3.a.p(parcel, D5, zzr.CREATOR);
                    break;
                case 2:
                default:
                    A3.a.L(parcel, D5);
                    break;
                case 3:
                    str = A3.a.q(parcel, D5);
                    break;
                case 4:
                    sortOrder = (SortOrder) A3.a.p(parcel, D5, SortOrder.CREATOR);
                    break;
                case 5:
                    arrayList = A3.a.s(parcel, D5);
                    break;
                case 6:
                    z5 = A3.a.x(parcel, D5);
                    break;
                case 7:
                    arrayList2 = A3.a.u(parcel, D5, DriveSpace.CREATOR);
                    break;
                case 8:
                    z6 = A3.a.x(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new Query(zzrVar, str, sortOrder, arrayList, z5, arrayList2, z6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new Query[i5];
    }
}
