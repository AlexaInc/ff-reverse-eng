package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzpa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzpa> CREATOR = new F5();

    /* renamed from: a, reason: collision with root package name */
    public final long f16726a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f16727b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16728c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f16729d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16730e;

    /* renamed from: f, reason: collision with root package name */
    public final long f16731f;

    /* renamed from: g, reason: collision with root package name */
    public String f16732g;

    zzpa(long j5, byte[] bArr, String str, Bundle bundle, int i5, long j6, String str2) {
        this.f16726a = j5;
        this.f16727b = bArr;
        this.f16728c = str;
        this.f16729d = bundle;
        this.f16730e = i5;
        this.f16731f = j6;
        this.f16732g = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        long j5 = this.f16726a;
        int a5 = A3.b.a(parcel);
        A3.b.r(parcel, 1, j5);
        A3.b.g(parcel, 2, this.f16727b, false);
        A3.b.w(parcel, 3, this.f16728c, false);
        A3.b.f(parcel, 4, this.f16729d, false);
        A3.b.n(parcel, 5, this.f16730e);
        A3.b.r(parcel, 6, this.f16731f);
        A3.b.w(parcel, 7, this.f16732g, false);
        A3.b.b(parcel, a5);
    }
}
