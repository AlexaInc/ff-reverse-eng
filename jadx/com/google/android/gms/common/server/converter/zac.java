package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    final int f12990a;

    /* renamed from: b, reason: collision with root package name */
    final String f12991b;

    /* renamed from: c, reason: collision with root package name */
    final int f12992c;

    zac(int i5, String str, int i6) {
        this.f12990a = i5;
        this.f12991b = str;
        this.f12992c = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12990a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.w(parcel, 2, this.f12991b, false);
        A3.b.n(parcel, 3, this.f12992c);
        A3.b.b(parcel, a5);
    }

    zac(String str, int i5) {
        this.f12990a = 1;
        this.f12991b = str;
        this.f12992c = i5;
    }
}
