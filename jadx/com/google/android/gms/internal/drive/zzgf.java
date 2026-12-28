package com.google.android.gms.internal.drive;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzgf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgf> CREATOR = new C0899y();

    /* renamed from: a, reason: collision with root package name */
    private final ParcelFileDescriptor f14102a;

    /* renamed from: b, reason: collision with root package name */
    private final IBinder f14103b;

    /* renamed from: c, reason: collision with root package name */
    private final String f14104c;

    zzgf(ParcelFileDescriptor parcelFileDescriptor, IBinder iBinder, String str) {
        this.f14102a = parcelFileDescriptor;
        this.f14103b = iBinder;
        this.f14104c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14102a, i5 | 1, false);
        A3.b.m(parcel, 3, this.f14103b, false);
        A3.b.w(parcel, 4, this.f14104c, false);
        A3.b.b(parcel, a5);
    }
}
