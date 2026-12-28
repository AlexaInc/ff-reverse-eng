package com.google.android.gms.drive.metadata.internal;

import M3.l;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new l();

    /* renamed from: a, reason: collision with root package name */
    final String f13139a;

    /* renamed from: b, reason: collision with root package name */
    final long f13140b;

    /* renamed from: c, reason: collision with root package name */
    final int f13141c;

    public zzq(String str, long j5, int i5) {
        this.f13139a = str;
        this.f13140b = j5;
        this.f13141c = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f13139a, false);
        A3.b.r(parcel, 3, this.f13140b);
        A3.b.n(parcel, 4, this.f13141c);
        A3.b.b(parcel, a5);
    }
}
