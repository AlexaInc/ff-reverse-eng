package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.C1776h9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new C1776h9();

    /* renamed from: a, reason: collision with root package name */
    public int f14981a;

    /* renamed from: b, reason: collision with root package name */
    public int f14982b;

    /* renamed from: c, reason: collision with root package name */
    public int f14983c;

    /* renamed from: d, reason: collision with root package name */
    public int f14984d;

    /* renamed from: e, reason: collision with root package name */
    public int f14985e;

    /* renamed from: f, reason: collision with root package name */
    public int f14986f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14987g;

    /* renamed from: h, reason: collision with root package name */
    public String f14988h;

    public zzj(int i5, int i6, int i7, int i8, int i9, int i10, boolean z5, String str) {
        this.f14981a = i5;
        this.f14982b = i6;
        this.f14983c = i7;
        this.f14984d = i8;
        this.f14985e = i9;
        this.f14986f = i10;
        this.f14987g = z5;
        this.f14988h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 2, this.f14981a);
        b.n(parcel, 3, this.f14982b);
        b.n(parcel, 4, this.f14983c);
        b.n(parcel, 5, this.f14984d);
        b.n(parcel, 6, this.f14985e);
        b.n(parcel, 7, this.f14986f);
        b.c(parcel, 8, this.f14987g);
        b.w(parcel, 9, this.f14988h, false);
        b.b(parcel, a5);
    }
}
