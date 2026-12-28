package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzfh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfh> CREATOR = new C0864m();

    /* renamed from: a, reason: collision with root package name */
    final Contents f14078a;

    /* renamed from: b, reason: collision with root package name */
    final boolean f14079b;

    public zzfh(Contents contents, boolean z5) {
        this.f14078a = contents;
        this.f14079b = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14078a, i5, false);
        A3.b.c(parcel, 3, this.f14079b);
        A3.b.b(parcel, a5);
    }
}
