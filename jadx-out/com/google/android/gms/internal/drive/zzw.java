package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzw extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzw> CREATOR = new com.google.android.gms.internal.drive.s2();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17239a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f17240b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.drive.Contents f17241c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f17242d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f17243e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f17244f;

    /* renamed from: g, reason: collision with root package name */
    private final int f17245g;

    /* renamed from: h, reason: collision with root package name */
    private final int f17246h;

    zzw(com.google.android.gms.drive.DriveId driveId, com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle, com.google.android.gms.drive.Contents contents, int i9, boolean z9, java.lang.String str, int i10, int i11) {
        if (contents != null && i11 != 0) {
            z3.AbstractC3519k.b(contents.I2() == i11, "inconsistent contents reference");
        }
        if (i9 == 0 && contents == null && i11 == 0) {
            throw new java.lang.IllegalArgumentException("Need a valid contents");
        }
        this.f17239a = (com.google.android.gms.drive.DriveId) z3.AbstractC3519k.l(driveId);
        this.f17240b = (com.google.android.gms.drive.metadata.internal.MetadataBundle) z3.AbstractC3519k.l(metadataBundle);
        this.f17241c = contents;
        this.f17242d = java.lang.Integer.valueOf(i9);
        this.f17244f = str;
        this.f17245g = i10;
        this.f17243e = z9;
        this.f17246h = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17239a, i9, false);
        A3.b.u(parcel, 3, this.f17240b, i9, false);
        A3.b.u(parcel, 4, this.f17241c, i9, false);
        A3.b.q(parcel, 5, this.f17242d, false);
        A3.b.c(parcel, 6, this.f17243e);
        A3.b.w(parcel, 7, this.f17244f, false);
        A3.b.n(parcel, 8, this.f17245g);
        A3.b.n(parcel, 9, this.f17246h);
        A3.b.b(parcel, a9);
    }
}
