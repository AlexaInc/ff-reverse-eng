package com.google.android.gms.internal.games_v2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.internal.zzh;
import h4.C1549g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzan extends zzh {
    public static final Parcelable.Creator<zzan> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    private final Bundle f14168a;

    /* renamed from: b, reason: collision with root package name */
    private final IBinder f14169b;

    zzan(Bundle bundle, IBinder iBinder) {
        this.f14168a = bundle;
        this.f14169b = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        Bundle bundle = this.f14168a;
        int a5 = A3.b.a(parcel);
        A3.b.f(parcel, 1, bundle, false);
        A3.b.m(parcel, 2, this.f14169b, false);
        A3.b.b(parcel, a5);
    }

    public zzan(C1549g c1549g) {
        this.f14168a = c1549g.a();
        this.f14169b = c1549g.f19185a;
    }
}
