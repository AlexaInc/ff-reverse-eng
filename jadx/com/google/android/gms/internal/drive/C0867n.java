package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.drive.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0867n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        zzei zzeiVar = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            if (A3.a.w(D5) != 2) {
                A3.a.L(parcel, D5);
            } else {
                zzeiVar = (zzei) A3.a.p(parcel, D5, zzei.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzfj(zzeiVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzfj[i5];
    }
}
