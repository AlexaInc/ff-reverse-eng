package com.google.android.gms.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Contents extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.Contents> CREATOR = new J3.b();

    /* renamed from: a, reason: collision with root package name */
    private final android.os.ParcelFileDescriptor f16162a;

    /* renamed from: b, reason: collision with root package name */
    final int f16163b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16164c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f16165d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f16166e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f16167f;

    public Contents(android.os.ParcelFileDescriptor parcelFileDescriptor, int i9, int i10, com.google.android.gms.drive.DriveId driveId, boolean z9, java.lang.String str) {
        this.f16162a = parcelFileDescriptor;
        this.f16163b = i9;
        this.f16164c = i10;
        this.f16165d = driveId;
        this.f16166e = z9;
        this.f16167f = str;
    }

    public final int I2() {
        return this.f16163b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f16162a, i9, false);
        A3.b.n(parcel, 3, this.f16163b);
        A3.b.n(parcel, 4, this.f16164c);
        A3.b.u(parcel, 5, this.f16165d, i9, false);
        A3.b.c(parcel, 7, this.f16166e);
        A3.b.w(parcel, 8, this.f16167f, false);
        A3.b.b(parcel, a9);
    }
}
