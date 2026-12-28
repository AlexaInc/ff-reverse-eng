package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.G8;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new G8();

    /* renamed from: X, reason: collision with root package name */
    public double f15039X;

    /* renamed from: a, reason: collision with root package name */
    public int f15040a;

    /* renamed from: b, reason: collision with root package name */
    public String f15041b;

    /* renamed from: c, reason: collision with root package name */
    public String f15042c;

    /* renamed from: d, reason: collision with root package name */
    public int f15043d;

    /* renamed from: e, reason: collision with root package name */
    public Point[] f15044e;

    /* renamed from: f, reason: collision with root package name */
    public zzn f15045f;

    /* renamed from: g, reason: collision with root package name */
    public zzq f15046g;

    /* renamed from: h, reason: collision with root package name */
    public zzr f15047h;

    /* renamed from: i, reason: collision with root package name */
    public zzt f15048i;

    /* renamed from: j, reason: collision with root package name */
    public zzs f15049j;

    /* renamed from: k, reason: collision with root package name */
    public zzo f15050k;

    /* renamed from: l, reason: collision with root package name */
    public zzk f15051l;

    /* renamed from: v, reason: collision with root package name */
    public zzl f15052v;

    /* renamed from: w, reason: collision with root package name */
    public zzm f15053w;

    /* renamed from: x, reason: collision with root package name */
    public byte[] f15054x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f15055y;

    public zzu(int i5, String str, String str2, int i6, Point[] pointArr, zzn zznVar, zzq zzqVar, zzr zzrVar, zzt zztVar, zzs zzsVar, zzo zzoVar, zzk zzkVar, zzl zzlVar, zzm zzmVar, byte[] bArr, boolean z5, double d5) {
        this.f15040a = i5;
        this.f15041b = str;
        this.f15054x = bArr;
        this.f15042c = str2;
        this.f15043d = i6;
        this.f15044e = pointArr;
        this.f15055y = z5;
        this.f15039X = d5;
        this.f15045f = zznVar;
        this.f15046g = zzqVar;
        this.f15047h = zzrVar;
        this.f15048i = zztVar;
        this.f15049j = zzsVar;
        this.f15050k = zzoVar;
        this.f15051l = zzkVar;
        this.f15052v = zzlVar;
        this.f15053w = zzmVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 2, this.f15040a);
        b.w(parcel, 3, this.f15041b, false);
        b.w(parcel, 4, this.f15042c, false);
        b.n(parcel, 5, this.f15043d);
        b.z(parcel, 6, this.f15044e, i5, false);
        b.u(parcel, 7, this.f15045f, i5, false);
        b.u(parcel, 8, this.f15046g, i5, false);
        b.u(parcel, 9, this.f15047h, i5, false);
        b.u(parcel, 10, this.f15048i, i5, false);
        b.u(parcel, 11, this.f15049j, i5, false);
        b.u(parcel, 12, this.f15050k, i5, false);
        b.u(parcel, 13, this.f15051l, i5, false);
        b.u(parcel, 14, this.f15052v, i5, false);
        b.u(parcel, 15, this.f15053w, i5, false);
        b.g(parcel, 16, this.f15054x, false);
        b.c(parcel, 17, this.f15055y);
        b.i(parcel, 18, this.f15039X);
        b.b(parcel, a5);
    }
}
