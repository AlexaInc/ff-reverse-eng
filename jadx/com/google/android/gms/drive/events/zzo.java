package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.zzu;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzo extends zzu implements DriveEvent {
    public static final Parcelable.Creator<zzo> CREATOR = new K3.c();

    /* renamed from: b, reason: collision with root package name */
    private final DataHolder f13121b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13122c;

    /* renamed from: d, reason: collision with root package name */
    private final int f13123d;

    public zzo(DataHolder dataHolder, boolean z5, int i5) {
        this.f13121b = dataHolder;
        this.f13122c = z5;
        this.f13123d = i5;
    }

    @Override // com.google.android.gms.drive.zzu
    public final void I2(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f13121b, i5, false);
        A3.b.c(parcel, 3, this.f13122c);
        A3.b.n(parcel, 4, this.f13123d);
        A3.b.b(parcel, a5);
    }
}
