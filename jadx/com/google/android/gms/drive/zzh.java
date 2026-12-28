package com.google.android.gms.drive;

import A3.b;
import J3.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    private final long f13190a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13191b;

    public zzh(long j5, long j6) {
        this.f13190a = j5;
        this.f13191b = j6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.r(parcel, 2, this.f13190a);
        b.r(parcel, 3, this.f13191b);
        b.b(parcel, a5);
    }
}
