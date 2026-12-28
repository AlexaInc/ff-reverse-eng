package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.T9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzxr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxr> CREATOR = new T9();

    /* renamed from: a, reason: collision with root package name */
    private final String f15066a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15067b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15068c;

    /* renamed from: d, reason: collision with root package name */
    private final String f15069d;

    /* renamed from: e, reason: collision with root package name */
    private final String f15070e;

    /* renamed from: f, reason: collision with root package name */
    private final zzxq f15071f;

    /* renamed from: g, reason: collision with root package name */
    private final zzxq f15072g;

    public zzxr(String str, String str2, String str3, String str4, String str5, zzxq zzxqVar, zzxq zzxqVar2) {
        this.f15066a = str;
        this.f15067b = str2;
        this.f15068c = str3;
        this.f15069d = str4;
        this.f15070e = str5;
        this.f15071f = zzxqVar;
        this.f15072g = zzxqVar2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f15066a;
        int a5 = b.a(parcel);
        b.w(parcel, 1, str, false);
        b.w(parcel, 2, this.f15067b, false);
        b.w(parcel, 3, this.f15068c, false);
        b.w(parcel, 4, this.f15069d, false);
        b.w(parcel, 5, this.f15070e, false);
        b.u(parcel, 6, this.f15071f, i5, false);
        b.u(parcel, 7, this.f15072g, i5, false);
        b.b(parcel, a5);
    }
}
