package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new C1295h();

    /* renamed from: a, reason: collision with root package name */
    public String f16706a;

    /* renamed from: b, reason: collision with root package name */
    public String f16707b;

    /* renamed from: c, reason: collision with root package name */
    public zzqb f16708c;

    /* renamed from: d, reason: collision with root package name */
    public long f16709d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16710e;

    /* renamed from: f, reason: collision with root package name */
    public String f16711f;

    /* renamed from: g, reason: collision with root package name */
    public final zzbh f16712g;

    /* renamed from: h, reason: collision with root package name */
    public long f16713h;

    /* renamed from: i, reason: collision with root package name */
    public zzbh f16714i;

    /* renamed from: j, reason: collision with root package name */
    public final long f16715j;

    /* renamed from: k, reason: collision with root package name */
    public final zzbh f16716k;

    zzai(zzai zzaiVar) {
        AbstractC2546k.l(zzaiVar);
        this.f16706a = zzaiVar.f16706a;
        this.f16707b = zzaiVar.f16707b;
        this.f16708c = zzaiVar.f16708c;
        this.f16709d = zzaiVar.f16709d;
        this.f16710e = zzaiVar.f16710e;
        this.f16711f = zzaiVar.f16711f;
        this.f16712g = zzaiVar.f16712g;
        this.f16713h = zzaiVar.f16713h;
        this.f16714i = zzaiVar.f16714i;
        this.f16715j = zzaiVar.f16715j;
        this.f16716k = zzaiVar.f16716k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f16706a, false);
        A3.b.w(parcel, 3, this.f16707b, false);
        A3.b.u(parcel, 4, this.f16708c, i5, false);
        A3.b.r(parcel, 5, this.f16709d);
        A3.b.c(parcel, 6, this.f16710e);
        A3.b.w(parcel, 7, this.f16711f, false);
        A3.b.u(parcel, 8, this.f16712g, i5, false);
        A3.b.r(parcel, 9, this.f16713h);
        A3.b.u(parcel, 10, this.f16714i, i5, false);
        A3.b.r(parcel, 11, this.f16715j);
        A3.b.u(parcel, 12, this.f16716k, i5, false);
        A3.b.b(parcel, a5);
    }

    zzai(String str, String str2, zzqb zzqbVar, long j5, boolean z5, String str3, zzbh zzbhVar, long j6, zzbh zzbhVar2, long j7, zzbh zzbhVar3) {
        this.f16706a = str;
        this.f16707b = str2;
        this.f16708c = zzqbVar;
        this.f16709d = j5;
        this.f16710e = z5;
        this.f16711f = str3;
        this.f16712g = zzbhVar;
        this.f16713h = j6;
        this.f16714i = zzbhVar2;
        this.f16715j = j7;
        this.f16716k = zzbhVar3;
    }
}
