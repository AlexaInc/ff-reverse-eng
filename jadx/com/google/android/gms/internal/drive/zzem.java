package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzem> CREATOR = new C0843f();

    /* renamed from: a, reason: collision with root package name */
    private final List f14071a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14072b;

    public zzem(List list, int i5) {
        this.f14071a = list;
        this.f14072b = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 2, this.f14071a, false);
        A3.b.n(parcel, 3, this.f14072b);
        A3.b.b(parcel, a5);
    }
}
