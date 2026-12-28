package com.google.android.gms.internal.drive;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.drive.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0899y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        ParcelFileDescriptor parcelFileDescriptor = null;
        IBinder iBinder = null;
        String str = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) A3.a.p(parcel, D5, ParcelFileDescriptor.CREATOR);
            } else if (w5 == 3) {
                iBinder = A3.a.E(parcel, D5);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                str = A3.a.q(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new zzgf(parcelFileDescriptor, iBinder, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzgf[i5];
    }
}
