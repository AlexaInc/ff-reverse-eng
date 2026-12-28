package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    final int f16787a;

    /* renamed from: b, reason: collision with root package name */
    private final ConnectionResult f16788b;

    /* renamed from: c, reason: collision with root package name */
    private final zav f16789c;

    zak(int i5, ConnectionResult connectionResult, zav zavVar) {
        this.f16787a = i5;
        this.f16788b = connectionResult;
        this.f16789c = zavVar;
    }

    public final ConnectionResult I2() {
        return this.f16788b;
    }

    public final zav J2() {
        return this.f16789c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16787a);
        A3.b.u(parcel, 2, this.f16788b, i5, false);
        A3.b.u(parcel, 3, this.f16789c, i5, false);
        A3.b.b(parcel, a5);
    }
}
