package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzaq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaq> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f13703a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final String f13704b;

    zzaq(int i5, String str) {
        this.f13704b = (String) AbstractC2546k.l(str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f13703a);
        A3.b.w(parcel, 2, this.f13704b, false);
        A3.b.b(parcel, a5);
    }
}
