package com.google.android.gms.drive.events;

import K3.d;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.drive.zzh;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzr extends AbstractSafeParcelable implements DriveEvent {
    public static final Parcelable.Creator<zzr> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    private final zzh f13124a;

    public zzr(zzh zzhVar) {
        this.f13124a = zzhVar;
    }

    public final boolean equals(Object obj) {
        if (obj == null || obj.getClass() != zzr.class) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return AbstractC2544i.a(this.f13124a, ((zzr) obj).f13124a);
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13124a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f13124a, i5, false);
        A3.b.b(parcel, a5);
    }
}
