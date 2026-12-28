package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgm extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgm> CREATOR = new com.google.android.gms.internal.drive.B();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f17192a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String[] f17193b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f17194c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.FilterHolder f17195d;

    public zzgm(java.lang.String str, java.lang.String[] strArr, com.google.android.gms.drive.DriveId driveId, com.google.android.gms.drive.query.internal.FilterHolder filterHolder) {
        this.f17192a = str;
        this.f17193b = strArr;
        this.f17194c = driveId;
        this.f17195d = filterHolder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f17192a, false);
        A3.b.x(parcel, 3, this.f17193b, false);
        A3.b.u(parcel, 4, this.f17194c, i9, false);
        A3.b.u(parcel, 5, this.f17195d, i9, false);
        A3.b.b(parcel, a9);
    }
}
