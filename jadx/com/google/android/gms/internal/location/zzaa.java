package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import w3.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzaa extends AbstractSafeParcelable implements i {

    /* renamed from: a, reason: collision with root package name */
    private final Status f14175a;

    /* renamed from: b, reason: collision with root package name */
    public static final zzaa f14174b = new zzaa(Status.f12719f);
    public static final Parcelable.Creator<zzaa> CREATOR = new i4.b();

    public zzaa(Status status) {
        this.f14175a = status;
    }

    @Override // w3.i
    public final Status getStatus() {
        return this.f14175a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f14175a, i5, false);
        A3.b.b(parcel, a5);
    }
}
