package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.P9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new P9();

    /* renamed from: a, reason: collision with root package name */
    public zzp f14996a;

    /* renamed from: b, reason: collision with root package name */
    public String f14997b;

    /* renamed from: c, reason: collision with root package name */
    public String f14998c;

    /* renamed from: d, reason: collision with root package name */
    public zzq[] f14999d;

    /* renamed from: e, reason: collision with root package name */
    public zzn[] f15000e;

    /* renamed from: f, reason: collision with root package name */
    public String[] f15001f;

    /* renamed from: g, reason: collision with root package name */
    public zzi[] f15002g;

    public zzl(zzp zzpVar, String str, String str2, zzq[] zzqVarArr, zzn[] zznVarArr, String[] strArr, zzi[] zziVarArr) {
        this.f14996a = zzpVar;
        this.f14997b = str;
        this.f14998c = str2;
        this.f14999d = zzqVarArr;
        this.f15000e = zznVarArr;
        this.f15001f = strArr;
        this.f15002g = zziVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.u(parcel, 2, this.f14996a, i5, false);
        b.w(parcel, 3, this.f14997b, false);
        b.w(parcel, 4, this.f14998c, false);
        b.z(parcel, 5, this.f14999d, i5, false);
        b.z(parcel, 6, this.f15000e, i5, false);
        b.x(parcel, 7, this.f15001f, false);
        b.z(parcel, 8, this.f15002g, i5, false);
        b.b(parcel, a5);
    }
}
