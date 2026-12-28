package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DeviceMetaData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DeviceMetaData> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    final int f12433a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12434b;

    /* renamed from: c, reason: collision with root package name */
    private final long f12435c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f12436d;

    DeviceMetaData(int i5, boolean z5, long j5, boolean z6) {
        this.f12433a = i5;
        this.f12434b = z5;
        this.f12435c = j5;
        this.f12436d = z6;
    }

    public long I2() {
        return this.f12435c;
    }

    public boolean J2() {
        return this.f12436d;
    }

    public boolean K2() {
        return this.f12434b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12433a);
        A3.b.c(parcel, 2, K2());
        A3.b.r(parcel, 3, I2());
        A3.b.c(parcel, 4, J2());
        A3.b.b(parcel, a5);
    }
}
