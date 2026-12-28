package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.C1733e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new C1733e();

    /* renamed from: a, reason: collision with root package name */
    public int f15030a;

    /* renamed from: b, reason: collision with root package name */
    public String f15031b;

    public zzq(int i5, String str) {
        this.f15030a = i5;
        this.f15031b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 2, this.f15030a);
        b.w(parcel, 3, this.f15031b, false);
        b.b(parcel, a5);
    }
}
