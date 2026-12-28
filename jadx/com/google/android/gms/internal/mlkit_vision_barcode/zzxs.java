package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.U9;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzxs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxs> CREATOR = new U9();

    /* renamed from: a, reason: collision with root package name */
    private final zzxw f15073a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15074b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15075c;

    /* renamed from: d, reason: collision with root package name */
    private final zzxx[] f15076d;

    /* renamed from: e, reason: collision with root package name */
    private final zzxu[] f15077e;

    /* renamed from: f, reason: collision with root package name */
    private final String[] f15078f;

    /* renamed from: g, reason: collision with root package name */
    private final zzxp[] f15079g;

    public zzxs(zzxw zzxwVar, String str, String str2, zzxx[] zzxxVarArr, zzxu[] zzxuVarArr, String[] strArr, zzxp[] zzxpVarArr) {
        this.f15073a = zzxwVar;
        this.f15074b = str;
        this.f15075c = str2;
        this.f15076d = zzxxVarArr;
        this.f15077e = zzxuVarArr;
        this.f15078f = strArr;
        this.f15079g = zzxpVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.u(parcel, 1, this.f15073a, i5, false);
        b.w(parcel, 2, this.f15074b, false);
        b.w(parcel, 3, this.f15075c, false);
        b.z(parcel, 4, this.f15076d, i5, false);
        b.z(parcel, 5, this.f15077e, i5, false);
        b.x(parcel, 6, this.f15078f, false);
        b.z(parcel, 7, this.f15079g, i5, false);
        b.b(parcel, a5);
    }
}
