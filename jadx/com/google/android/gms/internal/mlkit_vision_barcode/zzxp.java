package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.O9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzxp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxp> CREATOR = new O9();

    /* renamed from: a, reason: collision with root package name */
    private final int f15056a;

    /* renamed from: b, reason: collision with root package name */
    private final String[] f15057b;

    public zzxp(int i5, String[] strArr) {
        this.f15056a = i5;
        this.f15057b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 1, this.f15056a);
        b.x(parcel, 2, this.f15057b, false);
        b.b(parcel, a5);
    }
}
