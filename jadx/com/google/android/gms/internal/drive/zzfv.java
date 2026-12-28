package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzfv extends com.google.android.gms.drive.zzu {
    public static final Parcelable.Creator<zzfv> CREATOR = new C0884t();

    /* renamed from: b, reason: collision with root package name */
    final DataHolder f14097b;

    public zzfv(DataHolder dataHolder) {
        this.f14097b = dataHolder;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void I2(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14097b, i5, false);
        A3.b.b(parcel, a5);
    }
}
