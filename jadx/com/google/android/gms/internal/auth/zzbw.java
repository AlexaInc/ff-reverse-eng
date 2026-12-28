package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbw> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    final int f13716a;

    /* renamed from: b, reason: collision with root package name */
    String f13717b;

    zzbw(int i5, String str) {
        this.f13716a = i5;
        this.f13717b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f13716a);
        A3.b.w(parcel, 2, this.f13717b, false);
        A3.b.b(parcel, a5);
    }
}
