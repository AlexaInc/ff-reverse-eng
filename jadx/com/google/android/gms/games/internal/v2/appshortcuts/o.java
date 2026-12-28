package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        String str = null;
        ComponentName componentName = null;
        String str2 = null;
        long j5 = 0;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                j5 = A3.a.H(parcel, D5);
            } else if (w5 == 2) {
                str = A3.a.q(parcel, D5);
            } else if (w5 == 3) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 4) {
                componentName = (ComponentName) A3.a.p(parcel, D5, ComponentName.CREATOR);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                str2 = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzs(j5, str, i5, componentName, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzs[i5];
    }
}
