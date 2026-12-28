package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.fa;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzxz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxz> CREATOR = new fa();

    /* renamed from: a, reason: collision with root package name */
    private final String f15111a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15112b;

    public zzxz(String str, String str2) {
        this.f15111a = str;
        this.f15112b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f15111a;
        int a5 = b.a(parcel);
        b.w(parcel, 1, str, false);
        b.w(parcel, 2, this.f15112b, false);
        b.b(parcel, a5);
    }
}
