package com.google.android.gms.drive.events;

import K3.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private final int f13125a;

    public zzt(int i5) {
        this.f13125a = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f13125a);
        A3.b.b(parcel, a5);
    }
}
