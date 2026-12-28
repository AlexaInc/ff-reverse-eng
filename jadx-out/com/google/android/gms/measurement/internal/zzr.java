package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzr extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzr> CREATOR = new com.google.android.gms.measurement.internal.g6();

    /* renamed from: W0, reason: collision with root package name */
    public final java.lang.String f19825W0;

    /* renamed from: X, reason: collision with root package name */
    public final java.lang.Boolean f19826X;

    /* renamed from: X0, reason: collision with root package name */
    public final java.lang.String f19827X0;

    /* renamed from: Y, reason: collision with root package name */
    public final long f19828Y;

    /* renamed from: Y0, reason: collision with root package name */
    public final java.lang.String f19829Y0;

    /* renamed from: Z, reason: collision with root package name */
    public final java.util.List f19830Z;

    /* renamed from: Z0, reason: collision with root package name */
    public final java.lang.String f19831Z0;

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f19832a;

    /* renamed from: a1, reason: collision with root package name */
    public final boolean f19833a1;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f19834b;

    /* renamed from: b1, reason: collision with root package name */
    public final long f19835b1;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.String f19836c;

    /* renamed from: c1, reason: collision with root package name */
    public final int f19837c1;

    /* renamed from: d, reason: collision with root package name */
    public final java.lang.String f19838d;

    /* renamed from: d1, reason: collision with root package name */
    public final java.lang.String f19839d1;

    /* renamed from: e, reason: collision with root package name */
    public final long f19840e;

    /* renamed from: e1, reason: collision with root package name */
    public final int f19841e1;

    /* renamed from: f, reason: collision with root package name */
    public final long f19842f;

    /* renamed from: f1, reason: collision with root package name */
    public final long f19843f1;

    /* renamed from: g, reason: collision with root package name */
    public final java.lang.String f19844g;

    /* renamed from: g1, reason: collision with root package name */
    public final java.lang.String f19845g1;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f19846h;

    /* renamed from: h1, reason: collision with root package name */
    public final java.lang.String f19847h1;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f19848i;

    /* renamed from: i1, reason: collision with root package name */
    public final long f19849i1;

    /* renamed from: j, reason: collision with root package name */
    public final long f19850j;

    /* renamed from: j1, reason: collision with root package name */
    public final int f19851j1;

    /* renamed from: k, reason: collision with root package name */
    public final java.lang.String f19852k;

    /* renamed from: l, reason: collision with root package name */
    public final long f19853l;

    /* renamed from: v, reason: collision with root package name */
    public final int f19854v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f19855w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f19856x;

    /* renamed from: y, reason: collision with root package name */
    public final java.lang.String f19857y;

    zzr(java.lang.String str, java.lang.String str2, java.lang.String str3, long j9, java.lang.String str4, long j10, long j11, java.lang.String str5, boolean z9, boolean z10, java.lang.String str6, long j12, int i9, boolean z11, boolean z12, java.lang.String str7, java.lang.Boolean bool, long j13, java.util.List list, java.lang.String str8, java.lang.String str9, java.lang.String str10, java.lang.String str11, boolean z13, long j14, int i10, java.lang.String str12, int i11, long j15, java.lang.String str13, java.lang.String str14, long j16, int i12) {
        z3.AbstractC3519k.f(str);
        this.f19832a = str;
        this.f19834b = true == android.text.TextUtils.isEmpty(str2) ? null : str2;
        this.f19836c = str3;
        this.f19850j = j9;
        this.f19838d = str4;
        this.f19840e = j10;
        this.f19842f = j11;
        this.f19844g = str5;
        this.f19846h = z9;
        this.f19848i = z10;
        this.f19852k = str6;
        this.f19853l = j12;
        this.f19854v = i9;
        this.f19855w = z11;
        this.f19856x = z12;
        this.f19857y = str7;
        this.f19826X = bool;
        this.f19828Y = j13;
        this.f19830Z = list;
        this.f19825W0 = str8;
        this.f19827X0 = str9;
        this.f19829Y0 = str10;
        this.f19831Z0 = str11;
        this.f19833a1 = z13;
        this.f19835b1 = j14;
        this.f19837c1 = i10;
        this.f19839d1 = str12;
        this.f19841e1 = i11;
        this.f19843f1 = j15;
        this.f19845g1 = str13;
        this.f19847h1 = str14;
        this.f19849i1 = j16;
        this.f19851j1 = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f19832a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, str, false);
        A3.b.w(parcel, 3, this.f19834b, false);
        A3.b.w(parcel, 4, this.f19836c, false);
        A3.b.w(parcel, 5, this.f19838d, false);
        A3.b.r(parcel, 6, this.f19840e);
        A3.b.r(parcel, 7, this.f19842f);
        A3.b.w(parcel, 8, this.f19844g, false);
        A3.b.c(parcel, 9, this.f19846h);
        A3.b.c(parcel, 10, this.f19848i);
        A3.b.r(parcel, 11, this.f19850j);
        A3.b.w(parcel, 12, this.f19852k, false);
        A3.b.r(parcel, 14, this.f19853l);
        A3.b.n(parcel, 15, this.f19854v);
        A3.b.c(parcel, 16, this.f19855w);
        A3.b.c(parcel, 18, this.f19856x);
        A3.b.w(parcel, 19, this.f19857y, false);
        A3.b.e(parcel, 21, this.f19826X, false);
        A3.b.r(parcel, 22, this.f19828Y);
        A3.b.y(parcel, 23, this.f19830Z, false);
        A3.b.w(parcel, 24, this.f19825W0, false);
        A3.b.w(parcel, 25, this.f19827X0, false);
        A3.b.w(parcel, 26, this.f19829Y0, false);
        A3.b.w(parcel, 27, this.f19831Z0, false);
        A3.b.c(parcel, 28, this.f19833a1);
        A3.b.r(parcel, 29, this.f19835b1);
        A3.b.n(parcel, 30, this.f19837c1);
        A3.b.w(parcel, 31, this.f19839d1, false);
        A3.b.n(parcel, 32, this.f19841e1);
        A3.b.r(parcel, 34, this.f19843f1);
        A3.b.w(parcel, 35, this.f19845g1, false);
        A3.b.w(parcel, 36, this.f19847h1, false);
        A3.b.r(parcel, 37, this.f19849i1);
        A3.b.n(parcel, 38, this.f19851j1);
        A3.b.b(parcel, a9);
    }

    zzr(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j9, long j10, java.lang.String str5, boolean z9, boolean z10, long j11, java.lang.String str6, long j12, int i9, boolean z11, boolean z12, java.lang.String str7, java.lang.Boolean bool, long j13, java.util.List list, java.lang.String str8, java.lang.String str9, java.lang.String str10, java.lang.String str11, boolean z13, long j14, int i10, java.lang.String str12, int i11, long j15, java.lang.String str13, java.lang.String str14, long j16, int i12) {
        this.f19832a = str;
        this.f19834b = str2;
        this.f19836c = str3;
        this.f19850j = j11;
        this.f19838d = str4;
        this.f19840e = j9;
        this.f19842f = j10;
        this.f19844g = str5;
        this.f19846h = z9;
        this.f19848i = z10;
        this.f19852k = str6;
        this.f19853l = j12;
        this.f19854v = i9;
        this.f19855w = z11;
        this.f19856x = z12;
        this.f19857y = str7;
        this.f19826X = bool;
        this.f19828Y = j13;
        this.f19830Z = list;
        this.f19825W0 = str8;
        this.f19827X0 = str9;
        this.f19829Y0 = str10;
        this.f19831Z0 = str11;
        this.f19833a1 = z13;
        this.f19835b1 = j14;
        this.f19837c1 = i10;
        this.f19839d1 = str12;
        this.f19841e1 = i11;
        this.f19843f1 = j15;
        this.f19845g1 = str13;
        this.f19847h1 = str14;
        this.f19849i1 = j16;
        this.f19851j1 = i12;
    }
}
