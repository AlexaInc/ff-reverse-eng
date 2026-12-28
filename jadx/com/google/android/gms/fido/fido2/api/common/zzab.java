package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzab> CREATOR = new R3.d();

    /* renamed from: a, reason: collision with root package name */
    private final long f13363a;

    public zzab(long j5) {
        this.f13363a = ((Long) AbstractC2546k.l(Long.valueOf(j5))).longValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzab) && this.f13363a == ((zzab) obj).f13363a;
    }

    public final int hashCode() {
        return AbstractC2544i.b(Long.valueOf(this.f13363a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.r(parcel, 1, this.f13363a);
        A3.b.b(parcel, a5);
    }
}
