package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzpe extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzpe> CREATOR = new H5();

    /* renamed from: a, reason: collision with root package name */
    public final List f16734a;

    zzpe(List list) {
        this.f16734a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        List list = this.f16734a;
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, list, false);
        A3.b.b(parcel, a5);
    }
}
