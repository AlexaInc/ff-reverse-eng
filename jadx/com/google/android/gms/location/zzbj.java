package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbj> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private final String f15675a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15676b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15677c;

    zzbj(String str, String str2, String str3) {
        this.f15677c = str;
        this.f15675a = str2;
        this.f15676b = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f15675a, false);
        A3.b.w(parcel, 2, this.f15676b, false);
        A3.b.w(parcel, 5, this.f15677c, false);
        A3.b.b(parcel, a5);
    }
}
