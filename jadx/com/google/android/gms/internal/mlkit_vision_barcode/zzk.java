package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.I9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new I9();

    /* renamed from: a, reason: collision with root package name */
    public String f14989a;

    /* renamed from: b, reason: collision with root package name */
    public String f14990b;

    /* renamed from: c, reason: collision with root package name */
    public String f14991c;

    /* renamed from: d, reason: collision with root package name */
    public String f14992d;

    /* renamed from: e, reason: collision with root package name */
    public String f14993e;

    /* renamed from: f, reason: collision with root package name */
    public zzj f14994f;

    /* renamed from: g, reason: collision with root package name */
    public zzj f14995g;

    public zzk(String str, String str2, String str3, String str4, String str5, zzj zzjVar, zzj zzjVar2) {
        this.f14989a = str;
        this.f14990b = str2;
        this.f14991c = str3;
        this.f14992d = str4;
        this.f14993e = str5;
        this.f14994f = zzjVar;
        this.f14995g = zzjVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, this.f14989a, false);
        b.w(parcel, 3, this.f14990b, false);
        b.w(parcel, 4, this.f14991c, false);
        b.w(parcel, 5, this.f14992d, false);
        b.w(parcel, 6, this.f14993e, false);
        b.u(parcel, 7, this.f14994f, i5, false);
        b.u(parcel, 8, this.f14995g, i5, false);
        b.b(parcel, a5);
    }
}
