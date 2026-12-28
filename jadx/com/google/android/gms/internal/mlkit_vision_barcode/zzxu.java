package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.W9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzxu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxu> CREATOR = new W9();

    /* renamed from: a, reason: collision with root package name */
    private final int f15094a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15095b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15096c;

    /* renamed from: d, reason: collision with root package name */
    private final String f15097d;

    public zzxu(int i5, String str, String str2, String str3) {
        this.f15094a = i5;
        this.f15095b = str;
        this.f15096c = str2;
        this.f15097d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 1, this.f15094a);
        b.w(parcel, 2, this.f15095b, false);
        b.w(parcel, 3, this.f15096c, false);
        b.w(parcel, 4, this.f15097d, false);
        b.b(parcel, a5);
    }
}
