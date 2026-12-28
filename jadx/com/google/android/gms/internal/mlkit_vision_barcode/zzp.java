package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.C1722d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new C1722d();

    /* renamed from: a, reason: collision with root package name */
    public String f15023a;

    /* renamed from: b, reason: collision with root package name */
    public String f15024b;

    /* renamed from: c, reason: collision with root package name */
    public String f15025c;

    /* renamed from: d, reason: collision with root package name */
    public String f15026d;

    /* renamed from: e, reason: collision with root package name */
    public String f15027e;

    /* renamed from: f, reason: collision with root package name */
    public String f15028f;

    /* renamed from: g, reason: collision with root package name */
    public String f15029g;

    public zzp(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f15023a = str;
        this.f15024b = str2;
        this.f15025c = str3;
        this.f15026d = str4;
        this.f15027e = str5;
        this.f15028f = str6;
        this.f15029g = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, this.f15023a, false);
        b.w(parcel, 3, this.f15024b, false);
        b.w(parcel, 4, this.f15025c, false);
        b.w(parcel, 5, this.f15026d, false);
        b.w(parcel, 6, this.f15027e, false);
        b.w(parcel, 7, this.f15028f, false);
        b.w(parcel, 8, this.f15029g, false);
        b.b(parcel, a5);
    }
}
