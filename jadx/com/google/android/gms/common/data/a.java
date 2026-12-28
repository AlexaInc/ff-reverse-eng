package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        int i5 = 0;
        ParcelFileDescriptor parcelFileDescriptor = null;
        int i6 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) A3.a.p(parcel, D5, ParcelFileDescriptor.CREATOR);
            } else if (w5 != 3) {
                A3.a.L(parcel, D5);
            } else {
                i6 = A3.a.F(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new BitmapTeleporter(i5, parcelFileDescriptor, i6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new BitmapTeleporter[i5];
    }
}
