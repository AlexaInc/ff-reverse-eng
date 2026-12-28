package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new g6();

    /* renamed from: W0, reason: collision with root package name */
    public final String f16742W0;

    /* renamed from: X, reason: collision with root package name */
    public final Boolean f16743X;

    /* renamed from: X0, reason: collision with root package name */
    public final String f16744X0;

    /* renamed from: Y, reason: collision with root package name */
    public final long f16745Y;

    /* renamed from: Y0, reason: collision with root package name */
    public final String f16746Y0;

    /* renamed from: Z, reason: collision with root package name */
    public final List f16747Z;

    /* renamed from: Z0, reason: collision with root package name */
    public final String f16748Z0;

    /* renamed from: a, reason: collision with root package name */
    public final String f16749a;

    /* renamed from: a1, reason: collision with root package name */
    public final boolean f16750a1;

    /* renamed from: b, reason: collision with root package name */
    public final String f16751b;

    /* renamed from: b1, reason: collision with root package name */
    public final long f16752b1;

    /* renamed from: c, reason: collision with root package name */
    public final String f16753c;

    /* renamed from: c1, reason: collision with root package name */
    public final int f16754c1;

    /* renamed from: d, reason: collision with root package name */
    public final String f16755d;

    /* renamed from: d1, reason: collision with root package name */
    public final String f16756d1;

    /* renamed from: e, reason: collision with root package name */
    public final long f16757e;

    /* renamed from: e1, reason: collision with root package name */
    public final int f16758e1;

    /* renamed from: f, reason: collision with root package name */
    public final long f16759f;

    /* renamed from: f1, reason: collision with root package name */
    public final long f16760f1;

    /* renamed from: g, reason: collision with root package name */
    public final String f16761g;

    /* renamed from: g1, reason: collision with root package name */
    public final String f16762g1;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f16763h;

    /* renamed from: h1, reason: collision with root package name */
    public final String f16764h1;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f16765i;

    /* renamed from: i1, reason: collision with root package name */
    public final long f16766i1;

    /* renamed from: j, reason: collision with root package name */
    public final long f16767j;

    /* renamed from: j1, reason: collision with root package name */
    public final int f16768j1;

    /* renamed from: k, reason: collision with root package name */
    public final String f16769k;

    /* renamed from: l, reason: collision with root package name */
    public final long f16770l;

    /* renamed from: v, reason: collision with root package name */
    public final int f16771v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f16772w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f16773x;

    /* renamed from: y, reason: collision with root package name */
    public final String f16774y;

    zzr(String str, String str2, String str3, long j5, String str4, long j6, long j7, String str5, boolean z5, boolean z6, String str6, long j8, int i5, boolean z7, boolean z8, String str7, Boolean bool, long j9, List list, String str8, String str9, String str10, String str11, boolean z9, long j10, int i6, String str12, int i7, long j11, String str13, String str14, long j12, int i8) {
        AbstractC2546k.f(str);
        this.f16749a = str;
        this.f16751b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f16753c = str3;
        this.f16767j = j5;
        this.f16755d = str4;
        this.f16757e = j6;
        this.f16759f = j7;
        this.f16761g = str5;
        this.f16763h = z5;
        this.f16765i = z6;
        this.f16769k = str6;
        this.f16770l = j8;
        this.f16771v = i5;
        this.f16772w = z7;
        this.f16773x = z8;
        this.f16774y = str7;
        this.f16743X = bool;
        this.f16745Y = j9;
        this.f16747Z = list;
        this.f16742W0 = str8;
        this.f16744X0 = str9;
        this.f16746Y0 = str10;
        this.f16748Z0 = str11;
        this.f16750a1 = z9;
        this.f16752b1 = j10;
        this.f16754c1 = i6;
        this.f16756d1 = str12;
        this.f16758e1 = i7;
        this.f16760f1 = j11;
        this.f16762g1 = str13;
        this.f16764h1 = str14;
        this.f16766i1 = j12;
        this.f16768j1 = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f16749a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, str, false);
        A3.b.w(parcel, 3, this.f16751b, false);
        A3.b.w(parcel, 4, this.f16753c, false);
        A3.b.w(parcel, 5, this.f16755d, false);
        A3.b.r(parcel, 6, this.f16757e);
        A3.b.r(parcel, 7, this.f16759f);
        A3.b.w(parcel, 8, this.f16761g, false);
        A3.b.c(parcel, 9, this.f16763h);
        A3.b.c(parcel, 10, this.f16765i);
        A3.b.r(parcel, 11, this.f16767j);
        A3.b.w(parcel, 12, this.f16769k, false);
        A3.b.r(parcel, 14, this.f16770l);
        A3.b.n(parcel, 15, this.f16771v);
        A3.b.c(parcel, 16, this.f16772w);
        A3.b.c(parcel, 18, this.f16773x);
        A3.b.w(parcel, 19, this.f16774y, false);
        A3.b.e(parcel, 21, this.f16743X, false);
        A3.b.r(parcel, 22, this.f16745Y);
        A3.b.y(parcel, 23, this.f16747Z, false);
        A3.b.w(parcel, 24, this.f16742W0, false);
        A3.b.w(parcel, 25, this.f16744X0, false);
        A3.b.w(parcel, 26, this.f16746Y0, false);
        A3.b.w(parcel, 27, this.f16748Z0, false);
        A3.b.c(parcel, 28, this.f16750a1);
        A3.b.r(parcel, 29, this.f16752b1);
        A3.b.n(parcel, 30, this.f16754c1);
        A3.b.w(parcel, 31, this.f16756d1, false);
        A3.b.n(parcel, 32, this.f16758e1);
        A3.b.r(parcel, 34, this.f16760f1);
        A3.b.w(parcel, 35, this.f16762g1, false);
        A3.b.w(parcel, 36, this.f16764h1, false);
        A3.b.r(parcel, 37, this.f16766i1);
        A3.b.n(parcel, 38, this.f16768j1);
        A3.b.b(parcel, a5);
    }

    zzr(String str, String str2, String str3, String str4, long j5, long j6, String str5, boolean z5, boolean z6, long j7, String str6, long j8, int i5, boolean z7, boolean z8, String str7, Boolean bool, long j9, List list, String str8, String str9, String str10, String str11, boolean z9, long j10, int i6, String str12, int i7, long j11, String str13, String str14, long j12, int i8) {
        this.f16749a = str;
        this.f16751b = str2;
        this.f16753c = str3;
        this.f16767j = j7;
        this.f16755d = str4;
        this.f16757e = j5;
        this.f16759f = j6;
        this.f16761g = str5;
        this.f16763h = z5;
        this.f16765i = z6;
        this.f16769k = str6;
        this.f16770l = j8;
        this.f16771v = i5;
        this.f16772w = z7;
        this.f16773x = z8;
        this.f16774y = str7;
        this.f16743X = bool;
        this.f16745Y = j9;
        this.f16747Z = list;
        this.f16742W0 = str8;
        this.f16744X0 = str9;
        this.f16746Y0 = str10;
        this.f16748Z0 = str11;
        this.f16750a1 = z9;
        this.f16752b1 = j10;
        this.f16754c1 = i6;
        this.f16756d1 = str12;
        this.f16758e1 = i7;
        this.f16760f1 = j11;
        this.f16762g1 = str13;
        this.f16764h1 = str14;
        this.f16766i1 = j12;
        this.f16768j1 = i8;
    }
}
