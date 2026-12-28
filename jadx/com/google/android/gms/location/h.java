package com.google.android.gms.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = "";
        ArrayList arrayList = null;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                arrayList = A3.a.s(parcel, D5);
            } else if (w5 == 2) {
                pendingIntent = (PendingIntent) A3.a.p(parcel, D5, PendingIntent.CREATOR);
            } else if (w5 != 3) {
                A3.a.L(parcel, D5);
            } else {
                str = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzbq(arrayList, pendingIntent, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i5) {
        return new zzbq[i5];
    }
}
