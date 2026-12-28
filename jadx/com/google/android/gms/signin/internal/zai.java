package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zat;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    final int f16785a;

    /* renamed from: b, reason: collision with root package name */
    final zat f16786b;

    zai(int i5, zat zatVar) {
        this.f16785a = i5;
        this.f16786b = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16785a);
        A3.b.u(parcel, 2, this.f16786b, i5, false);
        A3.b.b(parcel, a5);
    }
}
