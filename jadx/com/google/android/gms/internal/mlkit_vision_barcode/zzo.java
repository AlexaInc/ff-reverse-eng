package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.C1711c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new C1711c();

    /* renamed from: a, reason: collision with root package name */
    public double f15021a;

    /* renamed from: b, reason: collision with root package name */
    public double f15022b;

    public zzo(double d5, double d6) {
        this.f15021a = d5;
        this.f15022b = d6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.i(parcel, 2, this.f15021a);
        b.i(parcel, 3, this.f15022b);
        b.b(parcel, a5);
    }
}
