package com.google.android.gms.common.stats;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class WakeLockEvent extends com.google.android.gms.common.stats.StatsEvent {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.stats.WakeLockEvent> CREATOR = new com.google.android.gms.common.stats.a();

    /* renamed from: a, reason: collision with root package name */
    final int f16103a;

    /* renamed from: b, reason: collision with root package name */
    private final long f16104b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16105c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16106d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16107e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f16108f;

    /* renamed from: g, reason: collision with root package name */
    private final int f16109g;

    /* renamed from: h, reason: collision with root package name */
    private final java.util.List f16110h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f16111i;

    /* renamed from: j, reason: collision with root package name */
    private final long f16112j;

    /* renamed from: k, reason: collision with root package name */
    private final int f16113k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.String f16114l;

    /* renamed from: v, reason: collision with root package name */
    private final float f16115v;

    /* renamed from: w, reason: collision with root package name */
    private final long f16116w;

    /* renamed from: x, reason: collision with root package name */
    private final boolean f16117x;

    WakeLockEvent(int i9, long j9, int i10, java.lang.String str, int i11, java.util.List list, java.lang.String str2, long j10, int i12, java.lang.String str3, java.lang.String str4, float f9, long j11, java.lang.String str5, boolean z9) {
        this.f16103a = i9;
        this.f16104b = j9;
        this.f16105c = i10;
        this.f16106d = str;
        this.f16107e = str3;
        this.f16108f = str5;
        this.f16109g = i11;
        this.f16110h = list;
        this.f16111i = str2;
        this.f16112j = j10;
        this.f16113k = i12;
        this.f16114l = str4;
        this.f16115v = f9;
        this.f16116w = j11;
        this.f16117x = z9;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final java.lang.String a() {
        java.util.List list = this.f16110h;
        java.lang.String join = list == null ? "" : android.text.TextUtils.join(",", list);
        int i9 = this.f16113k;
        java.lang.String str = this.f16107e;
        java.lang.String str2 = this.f16114l;
        float f9 = this.f16115v;
        java.lang.String str3 = this.f16108f;
        int i10 = this.f16109g;
        java.lang.String str4 = this.f16106d;
        boolean z9 = this.f16117x;
        int length = java.lang.String.valueOf(str4).length() + 2 + java.lang.String.valueOf(i10).length() + 1 + java.lang.String.valueOf(join).length() + 1 + java.lang.String.valueOf(i9).length();
        if (str == null) {
            str = "";
        }
        int length2 = length + 1 + str.length() + 1;
        if (str2 == null) {
            str2 = "";
        }
        int length3 = length2 + str2.length() + 1 + java.lang.String.valueOf(f9).length() + 1;
        java.lang.String str5 = str3 != null ? str3 : "";
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length3 + str5.length() + 1 + java.lang.String.valueOf(z9).length());
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(i10);
        sb.append("\t");
        sb.append(join);
        sb.append("\t");
        sb.append(i9);
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(f9);
        sb.append("\t");
        sb.append(str5);
        sb.append("\t");
        sb.append(z9);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16103a);
        A3.b.r(parcel, 2, this.f16104b);
        A3.b.w(parcel, 4, this.f16106d, false);
        A3.b.n(parcel, 5, this.f16109g);
        A3.b.y(parcel, 6, this.f16110h, false);
        A3.b.r(parcel, 8, this.f16112j);
        A3.b.w(parcel, 10, this.f16107e, false);
        A3.b.n(parcel, 11, this.f16105c);
        A3.b.w(parcel, 12, this.f16111i, false);
        A3.b.w(parcel, 13, this.f16114l, false);
        A3.b.n(parcel, 14, this.f16113k);
        A3.b.k(parcel, 15, this.f16115v);
        A3.b.r(parcel, 16, this.f16116w);
        A3.b.w(parcel, 17, this.f16108f, false);
        A3.b.c(parcel, 18, this.f16117x);
        A3.b.b(parcel, a9);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zza() {
        return this.f16104b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zzb() {
        return this.f16105c;
    }
}
