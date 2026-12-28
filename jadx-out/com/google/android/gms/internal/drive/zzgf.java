package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgf extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgf> CREATOR = new com.google.android.gms.internal.drive.C1259y();

    /* renamed from: a, reason: collision with root package name */
    private final android.os.ParcelFileDescriptor f17185a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.IBinder f17186b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f17187c;

    zzgf(android.os.ParcelFileDescriptor parcelFileDescriptor, android.os.IBinder iBinder, java.lang.String str) {
        this.f17185a = parcelFileDescriptor;
        this.f17186b = iBinder;
        this.f17187c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17185a, i9 | 1, false);
        A3.b.m(parcel, 3, this.f17186b, false);
        A3.b.w(parcel, 4, this.f17187c, false);
        A3.b.b(parcel, a9);
    }
}
