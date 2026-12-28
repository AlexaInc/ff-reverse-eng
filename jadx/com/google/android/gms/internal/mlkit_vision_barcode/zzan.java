package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.C1832n;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new C1832n();

    /* renamed from: a, reason: collision with root package name */
    public int f14974a;

    /* renamed from: b, reason: collision with root package name */
    public int f14975b;

    /* renamed from: c, reason: collision with root package name */
    public int f14976c;

    /* renamed from: d, reason: collision with root package name */
    public long f14977d;

    /* renamed from: e, reason: collision with root package name */
    public int f14978e;

    public zzan(int i5, int i6, int i7, long j5, int i8) {
        this.f14974a = i5;
        this.f14975b = i6;
        this.f14976c = i7;
        this.f14977d = j5;
        this.f14978e = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 2, this.f14974a);
        b.n(parcel, 3, this.f14975b);
        b.n(parcel, 4, this.f14976c);
        b.r(parcel, 5, this.f14977d);
        b.n(parcel, 6, this.f14978e);
        b.b(parcel, a5);
    }
}
