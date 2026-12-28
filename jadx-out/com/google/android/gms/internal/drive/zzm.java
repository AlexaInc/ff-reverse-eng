package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzm extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzm> CREATOR = new com.google.android.gms.internal.drive.W1();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17221a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f17222b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.drive.Contents f17223c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f17224d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f17225e;

    /* renamed from: f, reason: collision with root package name */
    private final int f17226f;

    /* renamed from: g, reason: collision with root package name */
    private final int f17227g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f17228h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f17229i;

    zzm(com.google.android.gms.drive.DriveId driveId, com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle, com.google.android.gms.drive.Contents contents, boolean z9, java.lang.String str, int i9, int i10, boolean z10, boolean z11) {
        this.f17221a = driveId;
        this.f17222b = metadataBundle;
        this.f17223c = contents;
        this.f17224d = z9;
        this.f17225e = str;
        this.f17226f = i9;
        this.f17227g = i10;
        this.f17228h = z10;
        this.f17229i = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17221a, i9, false);
        A3.b.u(parcel, 3, this.f17222b, i9, false);
        A3.b.u(parcel, 4, this.f17223c, i9, false);
        A3.b.c(parcel, 5, this.f17224d);
        A3.b.w(parcel, 6, this.f17225e, false);
        A3.b.n(parcel, 7, this.f17226f);
        A3.b.n(parcel, 8, this.f17227g);
        A3.b.c(parcel, 9, this.f17228h);
        A3.b.c(parcel, 10, this.f17229i);
        A3.b.b(parcel, a9);
    }
}
