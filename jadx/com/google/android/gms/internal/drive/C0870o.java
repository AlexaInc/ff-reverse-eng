package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.drive.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0870o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        long j5 = 0;
        long j6 = 0;
        ArrayList arrayList = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                j5 = A3.a.H(parcel, D5);
            } else if (w5 == 3) {
                j6 = A3.a.H(parcel, D5);
            } else if (w5 == 4) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 != 5) {
                A3.a.L(parcel, D5);
            } else {
                arrayList = A3.a.u(parcel, D5, com.google.android.gms.drive.zzh.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzfl(j5, j6, i5, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzfl[i5];
    }
}
