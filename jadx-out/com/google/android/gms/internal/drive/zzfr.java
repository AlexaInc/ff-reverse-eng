package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzfr extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzfr> CREATOR = new com.google.android.gms.internal.drive.r();

    /* renamed from: a, reason: collision with root package name */
    private final android.os.ParcelFileDescriptor f17177a;

    public zzfr(android.os.ParcelFileDescriptor parcelFileDescriptor) {
        this.f17177a = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17177a, i9 | 1, false);
        A3.b.b(parcel, a9);
    }
}
