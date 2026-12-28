package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzdh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdh> CREATOR = new L0();

    /* renamed from: a, reason: collision with root package name */
    public final long f14951a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14952b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14953c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14954d;

    /* renamed from: e, reason: collision with root package name */
    public final String f14955e;

    /* renamed from: f, reason: collision with root package name */
    public final String f14956f;

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f14957g;

    /* renamed from: h, reason: collision with root package name */
    public final String f14958h;

    public zzdh(long j5, long j6, boolean z5, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f14951a = j5;
        this.f14952b = j6;
        this.f14953c = z5;
        this.f14954d = str;
        this.f14955e = str2;
        this.f14956f = str3;
        this.f14957g = bundle;
        this.f14958h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        long j5 = this.f14951a;
        int a5 = A3.b.a(parcel);
        A3.b.r(parcel, 1, j5);
        A3.b.r(parcel, 2, this.f14952b);
        A3.b.c(parcel, 3, this.f14953c);
        A3.b.w(parcel, 4, this.f14954d, false);
        A3.b.w(parcel, 5, this.f14955e, false);
        A3.b.w(parcel, 6, this.f14956f, false);
        A3.b.f(parcel, 7, this.f14957g, false);
        A3.b.w(parcel, 8, this.f14958h, false);
        A3.b.b(parcel, a5);
    }
}
