package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.ca;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzxw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxw> CREATOR = new ca();

    /* renamed from: a, reason: collision with root package name */
    private final String f15100a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15101b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15102c;

    /* renamed from: d, reason: collision with root package name */
    private final String f15103d;

    /* renamed from: e, reason: collision with root package name */
    private final String f15104e;

    /* renamed from: f, reason: collision with root package name */
    private final String f15105f;

    /* renamed from: g, reason: collision with root package name */
    private final String f15106g;

    public zzxw(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f15100a = str;
        this.f15101b = str2;
        this.f15102c = str3;
        this.f15103d = str4;
        this.f15104e = str5;
        this.f15105f = str6;
        this.f15106g = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f15100a;
        int a5 = b.a(parcel);
        b.w(parcel, 1, str, false);
        b.w(parcel, 2, this.f15101b, false);
        b.w(parcel, 3, this.f15102c, false);
        b.w(parcel, 4, this.f15103d, false);
        b.w(parcel, 5, this.f15104e, false);
        b.w(parcel, 6, this.f15105f, false);
        b.w(parcel, 7, this.f15106g, false);
        b.b(parcel, a5);
    }
}
