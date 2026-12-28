package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.J1;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR = new J1();

    /* renamed from: a, reason: collision with root package name */
    public int f14979a;

    /* renamed from: b, reason: collision with root package name */
    public String[] f14980b;

    public zzi(int i5, String[] strArr) {
        this.f14979a = i5;
        this.f14980b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 2, this.f14979a);
        b.x(parcel, 3, this.f14980b, false);
        b.b(parcel, a5);
    }
}
