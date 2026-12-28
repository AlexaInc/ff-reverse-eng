package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new q2();

    /* renamed from: a, reason: collision with root package name */
    private final int f14150a;

    public zzr(int i5) {
        AbstractC2546k.b(i5 == 536870912 || i5 == 805306368, "Cannot create a new read-only contents!");
        this.f14150a = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f14150a);
        A3.b.b(parcel, a5);
    }
}
