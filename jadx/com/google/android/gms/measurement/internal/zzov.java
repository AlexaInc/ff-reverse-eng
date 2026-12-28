package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzov extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzov> CREATOR = new A5();

    /* renamed from: a, reason: collision with root package name */
    public final String f16723a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16724b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16725c;

    zzov(String str, long j5, int i5) {
        this.f16723a = str;
        this.f16724b = j5;
        this.f16725c = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f16723a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.r(parcel, 2, this.f16724b);
        A3.b.n(parcel, 3, this.f16725c);
        A3.b.b(parcel, a5);
    }
}
