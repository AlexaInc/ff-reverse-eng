package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.ha;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzyu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyu> CREATOR = new ha();

    /* renamed from: a, reason: collision with root package name */
    private final int f15133a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15134b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15135c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15136d;

    /* renamed from: e, reason: collision with root package name */
    private final long f15137e;

    public zzyu(int i5, int i6, int i7, int i8, long j5) {
        this.f15133a = i5;
        this.f15134b = i6;
        this.f15135c = i7;
        this.f15136d = i8;
        this.f15137e = j5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f15133a;
        int a5 = b.a(parcel);
        b.n(parcel, 1, i6);
        b.n(parcel, 2, this.f15134b);
        b.n(parcel, 3, this.f15135c);
        b.n(parcel, 4, this.f15136d);
        b.r(parcel, 5, this.f15137e);
        b.b(parcel, a5);
    }
}
