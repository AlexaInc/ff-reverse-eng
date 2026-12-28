package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.C1766h;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new C1766h();

    /* renamed from: a, reason: collision with root package name */
    public String f15036a;

    /* renamed from: b, reason: collision with root package name */
    public String f15037b;

    /* renamed from: c, reason: collision with root package name */
    public int f15038c;

    public zzt(String str, String str2, int i5) {
        this.f15036a = str;
        this.f15037b = str2;
        this.f15038c = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, this.f15036a, false);
        b.w(parcel, 3, this.f15037b, false);
        b.n(parcel, 4, this.f15038c);
        b.b(parcel, a5);
    }
}
