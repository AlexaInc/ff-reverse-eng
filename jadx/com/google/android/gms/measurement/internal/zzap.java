package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import r4.C2327b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new C2327b();

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f16717a;

    public zzap(Bundle bundle) {
        this.f16717a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        Bundle bundle = this.f16717a;
        int a5 = A3.b.a(parcel);
        A3.b.f(parcel, 1, bundle, false);
        A3.b.b(parcel, a5);
    }
}
