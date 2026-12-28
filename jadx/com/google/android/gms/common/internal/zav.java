package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.InterfaceC0819e;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new l();

    /* renamed from: a, reason: collision with root package name */
    final int f12930a;

    /* renamed from: b, reason: collision with root package name */
    final IBinder f12931b;

    /* renamed from: c, reason: collision with root package name */
    private final ConnectionResult f12932c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f12933d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f12934e;

    zav(int i5, IBinder iBinder, ConnectionResult connectionResult, boolean z5, boolean z6) {
        this.f12930a = i5;
        this.f12931b = iBinder;
        this.f12932c = connectionResult;
        this.f12933d = z5;
        this.f12934e = z6;
    }

    public final ConnectionResult I2() {
        return this.f12932c;
    }

    public final InterfaceC0819e J2() {
        IBinder iBinder = this.f12931b;
        if (iBinder == null) {
            return null;
        }
        return InterfaceC0819e.a.g(iBinder);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        return this.f12932c.equals(zavVar.f12932c) && AbstractC2544i.a(J2(), zavVar.J2());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12930a);
        A3.b.m(parcel, 2, this.f12931b, false);
        A3.b.u(parcel, 3, this.f12932c, i5, false);
        A3.b.c(parcel, 4, this.f12933d);
        A3.b.c(parcel, 5, this.f12934e);
        A3.b.b(parcel, a5);
    }
}
