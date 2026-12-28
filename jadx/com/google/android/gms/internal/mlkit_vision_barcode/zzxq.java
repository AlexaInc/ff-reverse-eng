package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.S9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzxq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxq> CREATOR = new S9();

    /* renamed from: a, reason: collision with root package name */
    private final int f15058a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15059b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15060c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15061d;

    /* renamed from: e, reason: collision with root package name */
    private final int f15062e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15063f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f15064g;

    /* renamed from: h, reason: collision with root package name */
    private final String f15065h;

    public zzxq(int i5, int i6, int i7, int i8, int i9, int i10, boolean z5, String str) {
        this.f15058a = i5;
        this.f15059b = i6;
        this.f15060c = i7;
        this.f15061d = i8;
        this.f15062e = i9;
        this.f15063f = i10;
        this.f15064g = z5;
        this.f15065h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 1, this.f15058a);
        b.n(parcel, 2, this.f15059b);
        b.n(parcel, 3, this.f15060c);
        b.n(parcel, 4, this.f15061d);
        b.n(parcel, 5, this.f15062e);
        b.n(parcel, 6, this.f15063f);
        b.c(parcel, 7, this.f15064g);
        b.w(parcel, 8, this.f15065h, false);
        b.b(parcel, a5);
    }
}
