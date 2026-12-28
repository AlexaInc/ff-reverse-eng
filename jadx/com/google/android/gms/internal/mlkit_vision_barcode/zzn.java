package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.C1700b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzn> CREATOR = new C1700b();

    /* renamed from: a, reason: collision with root package name */
    public int f15017a;

    /* renamed from: b, reason: collision with root package name */
    public String f15018b;

    /* renamed from: c, reason: collision with root package name */
    public String f15019c;

    /* renamed from: d, reason: collision with root package name */
    public String f15020d;

    public zzn(int i5, String str, String str2, String str3) {
        this.f15017a = i5;
        this.f15018b = str;
        this.f15019c = str2;
        this.f15020d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 2, this.f15017a);
        b.w(parcel, 3, this.f15018b, false);
        b.w(parcel, 4, this.f15019c, false);
        b.w(parcel, 5, this.f15020d, false);
        b.b(parcel, a5);
    }
}
