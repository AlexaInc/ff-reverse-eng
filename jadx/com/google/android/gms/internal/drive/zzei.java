package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzei extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzei> CREATOR = new C0837d();

    /* renamed from: a, reason: collision with root package name */
    private int f14066a;

    /* renamed from: b, reason: collision with root package name */
    private int f14067b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14068c;

    public zzei(int i5, int i6, boolean z5) {
        this.f14066a = i5;
        this.f14067b = i6;
        this.f14068c = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f14066a);
        A3.b.n(parcel, 3, this.f14067b);
        A3.b.c(parcel, 4, this.f14068c);
        A3.b.b(parcel, a5);
    }
}
