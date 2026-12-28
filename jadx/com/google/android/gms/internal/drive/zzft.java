package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzft extends com.google.android.gms.drive.zzu {
    public static final Parcelable.Creator<zzft> CREATOR = new C0881s();

    /* renamed from: b, reason: collision with root package name */
    final DataHolder f14095b;

    /* renamed from: c, reason: collision with root package name */
    final boolean f14096c;

    public zzft(DataHolder dataHolder, boolean z5) {
        this.f14095b = dataHolder;
        this.f14096c = z5;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void I2(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14095b, i5, false);
        A3.b.c(parcel, 3, this.f14096c);
        A3.b.b(parcel, a5);
    }
}
