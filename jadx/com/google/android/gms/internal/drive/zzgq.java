package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.query.Query;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzgq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgq> CREATOR = new D();

    /* renamed from: a, reason: collision with root package name */
    private final Query f14116a;

    public zzgq(Query query) {
        this.f14116a = query;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14116a, i5, false);
        A3.b.b(parcel, a5);
    }
}
