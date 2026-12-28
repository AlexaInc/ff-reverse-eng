package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.X9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzxv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxv> CREATOR = new X9();

    /* renamed from: a, reason: collision with root package name */
    private final double f15098a;

    /* renamed from: b, reason: collision with root package name */
    private final double f15099b;

    public zzxv(double d5, double d6) {
        this.f15098a = d5;
        this.f15099b = d6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.i(parcel, 1, this.f15098a);
        b.i(parcel, 2, this.f15099b);
        b.b(parcel, a5);
    }
}
