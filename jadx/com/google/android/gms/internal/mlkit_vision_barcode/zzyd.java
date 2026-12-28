package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.R9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzyd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyd> CREATOR = new R9();

    /* renamed from: a, reason: collision with root package name */
    private final int f15131a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15132b;

    public zzyd(int i5, boolean z5) {
        this.f15131a = i5;
        this.f15132b = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f15131a;
        int a5 = b.a(parcel);
        b.n(parcel, 1, i6);
        b.c(parcel, 2, this.f15132b);
        b.b(parcel, a5);
    }
}
