package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.ga;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzya extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzya> CREATOR = new ga();

    /* renamed from: a, reason: collision with root package name */
    private final String f15113a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15114b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15115c;

    public zzya(String str, String str2, int i5) {
        this.f15113a = str;
        this.f15114b = str2;
        this.f15115c = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f15113a;
        int a5 = b.a(parcel);
        b.w(parcel, 1, str, false);
        b.w(parcel, 2, this.f15114b, false);
        b.n(parcel, 3, this.f15115c);
        b.b(parcel, a5);
    }
}
