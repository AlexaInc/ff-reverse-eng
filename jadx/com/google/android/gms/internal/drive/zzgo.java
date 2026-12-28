package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzgo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgo> CREATOR = new C();

    /* renamed from: a, reason: collision with root package name */
    private final int f14113a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14114b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f14115c;

    zzgo(int i5, int i6, boolean z5) {
        this.f14113a = i5;
        this.f14114b = i6;
        this.f14115c = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f14113a);
        A3.b.n(parcel, 3, this.f14114b);
        A3.b.c(parcel, 4, this.f14115c);
        A3.b.b(parcel, a5);
    }
}
