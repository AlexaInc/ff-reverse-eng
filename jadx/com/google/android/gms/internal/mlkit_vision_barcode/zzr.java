package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.C1744f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new C1744f();

    /* renamed from: a, reason: collision with root package name */
    public String f15032a;

    /* renamed from: b, reason: collision with root package name */
    public String f15033b;

    public zzr(String str, String str2) {
        this.f15032a = str;
        this.f15033b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, this.f15032a, false);
        b.w(parcel, 3, this.f15033b, false);
        b.b(parcel, a5);
    }
}
