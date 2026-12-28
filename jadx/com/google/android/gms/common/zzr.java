package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new K();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f13070a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13071b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13072c;

    /* renamed from: d, reason: collision with root package name */
    private final int f13073d;

    /* renamed from: e, reason: collision with root package name */
    private final long f13074e;

    zzr(boolean z5, String str, int i5, int i6, long j5) {
        this.f13070a = z5;
        this.f13071b = str;
        this.f13072c = Q.a(i5) - 1;
        this.f13073d = w.a(i6) - 1;
        this.f13074e = j5;
    }

    public final boolean I2() {
        return this.f13070a;
    }

    public final int J2() {
        return Q.a(this.f13072c);
    }

    public final int K2() {
        return w.a(this.f13073d);
    }

    public final long a() {
        return this.f13074e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.c(parcel, 1, this.f13070a);
        A3.b.w(parcel, 2, this.f13071b, false);
        A3.b.n(parcel, 3, this.f13072c);
        A3.b.n(parcel, 4, this.f13073d);
        A3.b.r(parcel, 5, this.f13074e);
        A3.b.b(parcel, a5);
    }

    public final String zzb() {
        return this.f13071b;
    }
}
