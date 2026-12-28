package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.V9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzxt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxt> CREATOR = new V9();

    /* renamed from: a, reason: collision with root package name */
    private final String f15080a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15081b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15082c;

    /* renamed from: d, reason: collision with root package name */
    private final String f15083d;

    /* renamed from: e, reason: collision with root package name */
    private final String f15084e;

    /* renamed from: f, reason: collision with root package name */
    private final String f15085f;

    /* renamed from: g, reason: collision with root package name */
    private final String f15086g;

    /* renamed from: h, reason: collision with root package name */
    private final String f15087h;

    /* renamed from: i, reason: collision with root package name */
    private final String f15088i;

    /* renamed from: j, reason: collision with root package name */
    private final String f15089j;

    /* renamed from: k, reason: collision with root package name */
    private final String f15090k;

    /* renamed from: l, reason: collision with root package name */
    private final String f15091l;

    /* renamed from: v, reason: collision with root package name */
    private final String f15092v;

    /* renamed from: w, reason: collision with root package name */
    private final String f15093w;

    public zzxt(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f15080a = str;
        this.f15081b = str2;
        this.f15082c = str3;
        this.f15083d = str4;
        this.f15084e = str5;
        this.f15085f = str6;
        this.f15086g = str7;
        this.f15087h = str8;
        this.f15088i = str9;
        this.f15089j = str10;
        this.f15090k = str11;
        this.f15091l = str12;
        this.f15092v = str13;
        this.f15093w = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f15080a;
        int a5 = b.a(parcel);
        b.w(parcel, 1, str, false);
        b.w(parcel, 2, this.f15081b, false);
        b.w(parcel, 3, this.f15082c, false);
        b.w(parcel, 4, this.f15083d, false);
        b.w(parcel, 5, this.f15084e, false);
        b.w(parcel, 6, this.f15085f, false);
        b.w(parcel, 7, this.f15086g, false);
        b.w(parcel, 8, this.f15087h, false);
        b.w(parcel, 9, this.f15088i, false);
        b.w(parcel, 10, this.f15089j, false);
        b.w(parcel, 11, this.f15090k, false);
        b.w(parcel, 12, this.f15091l, false);
        b.w(parcel, 13, this.f15092v, false);
        b.w(parcel, 14, this.f15093w, false);
        b.b(parcel, a5);
    }
}
