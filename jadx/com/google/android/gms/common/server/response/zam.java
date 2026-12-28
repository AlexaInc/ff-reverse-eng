package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    final int f13014a;

    /* renamed from: b, reason: collision with root package name */
    final String f13015b;

    /* renamed from: c, reason: collision with root package name */
    final FastJsonResponse.Field f13016c;

    zam(int i5, String str, FastJsonResponse.Field field) {
        this.f13014a = i5;
        this.f13015b = str;
        this.f13016c = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f13014a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.w(parcel, 2, this.f13015b, false);
        A3.b.u(parcel, 3, this.f13016c, i5, false);
        A3.b.b(parcel, a5);
    }

    zam(String str, FastJsonResponse.Field field) {
        this.f13014a = 1;
        this.f13015b = str;
        this.f13016c = field;
    }
}
