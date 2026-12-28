package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzv extends zza {
    public static final Parcelable.Creator<zzv> CREATOR = new h();

    /* renamed from: a, reason: collision with root package name */
    private final FilterHolder f13175a;

    zzv(FilterHolder filterHolder) {
        this.f13175a = filterHolder;
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final Object X0(O3.c cVar) {
        return cVar.d(this.f13175a.I2().X0(cVar));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f13175a, i5, false);
        A3.b.b(parcel, a5);
    }
}
