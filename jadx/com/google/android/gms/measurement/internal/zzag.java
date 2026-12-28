package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzag extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzag> CREATOR = new C1288g();

    /* renamed from: a, reason: collision with root package name */
    public final long f16703a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16704b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16705c;

    zzag(long j5, int i5, long j6) {
        this.f16703a = j5;
        this.f16704b = i5;
        this.f16705c = j6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        long j5 = this.f16703a;
        int a5 = A3.b.a(parcel);
        A3.b.r(parcel, 1, j5);
        A3.b.n(parcel, 2, this.f16704b);
        A3.b.r(parcel, 3, this.f16705c);
        A3.b.b(parcel, a5);
    }
}
