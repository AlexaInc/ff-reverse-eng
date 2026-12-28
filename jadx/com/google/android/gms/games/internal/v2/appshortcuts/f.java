package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.pm.ShortcutInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable.Creator creator;
        int M5 = A3.a.M(parcel);
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                arrayList = A3.a.s(parcel, D5);
            } else if (w5 == 2) {
                creator = ShortcutInfo.CREATOR;
                arrayList2 = A3.a.u(parcel, D5, creator);
            } else if (w5 == 3) {
                arrayList3 = A3.a.s(parcel, D5);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                arrayList4 = A3.a.s(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzh(arrayList, arrayList2, arrayList3, arrayList4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzh[i5];
    }
}
