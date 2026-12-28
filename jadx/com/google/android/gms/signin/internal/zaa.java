package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import w3.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zaa extends AbstractSafeParcelable implements i {
    public static final Parcelable.Creator<zaa> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    final int f16780a;

    /* renamed from: b, reason: collision with root package name */
    private int f16781b;

    /* renamed from: c, reason: collision with root package name */
    private Intent f16782c;

    zaa(int i5, int i6, Intent intent) {
        this.f16780a = i5;
        this.f16781b = i6;
        this.f16782c = intent;
    }

    @Override // w3.i
    public final Status getStatus() {
        return this.f16781b == 0 ? Status.f12719f : Status.f12723j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f16780a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.n(parcel, 2, this.f16781b);
        A3.b.u(parcel, 3, this.f16782c, i5, false);
        A3.b.b(parcel, a5);
    }
}
