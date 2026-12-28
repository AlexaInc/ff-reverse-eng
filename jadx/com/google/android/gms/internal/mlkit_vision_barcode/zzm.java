package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.ia;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new ia();

    /* renamed from: a, reason: collision with root package name */
    public String f15003a;

    /* renamed from: b, reason: collision with root package name */
    public String f15004b;

    /* renamed from: c, reason: collision with root package name */
    public String f15005c;

    /* renamed from: d, reason: collision with root package name */
    public String f15006d;

    /* renamed from: e, reason: collision with root package name */
    public String f15007e;

    /* renamed from: f, reason: collision with root package name */
    public String f15008f;

    /* renamed from: g, reason: collision with root package name */
    public String f15009g;

    /* renamed from: h, reason: collision with root package name */
    public String f15010h;

    /* renamed from: i, reason: collision with root package name */
    public String f15011i;

    /* renamed from: j, reason: collision with root package name */
    public String f15012j;

    /* renamed from: k, reason: collision with root package name */
    public String f15013k;

    /* renamed from: l, reason: collision with root package name */
    public String f15014l;

    /* renamed from: v, reason: collision with root package name */
    public String f15015v;

    /* renamed from: w, reason: collision with root package name */
    public String f15016w;

    public zzm(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.f15003a = str;
        this.f15004b = str2;
        this.f15005c = str3;
        this.f15006d = str4;
        this.f15007e = str5;
        this.f15008f = str6;
        this.f15009g = str7;
        this.f15010h = str8;
        this.f15011i = str9;
        this.f15012j = str10;
        this.f15013k = str11;
        this.f15014l = str12;
        this.f15015v = str13;
        this.f15016w = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, this.f15003a, false);
        b.w(parcel, 3, this.f15004b, false);
        b.w(parcel, 4, this.f15005c, false);
        b.w(parcel, 5, this.f15006d, false);
        b.w(parcel, 6, this.f15007e, false);
        b.w(parcel, 7, this.f15008f, false);
        b.w(parcel, 8, this.f15009g, false);
        b.w(parcel, 9, this.f15010h, false);
        b.w(parcel, 10, this.f15011i, false);
        b.w(parcel, 11, this.f15012j, false);
        b.w(parcel, 12, this.f15013k, false);
        b.w(parcel, 13, this.f15014l, false);
        b.w(parcel, 14, this.f15015v, false);
        b.w(parcel, 15, this.f15016w, false);
        b.b(parcel, a5);
    }
}
