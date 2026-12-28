package com.google.android.gms.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DriveSpace extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.DriveSpace> CREATOR = new com.google.android.gms.drive.a();

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.drive.DriveSpace f16174b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.drive.DriveSpace f16175c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.drive.DriveSpace f16176d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.Set f16177e;

    /* renamed from: f, reason: collision with root package name */
    private static final java.lang.String f16178f;

    /* renamed from: g, reason: collision with root package name */
    private static final java.util.regex.Pattern f16179g;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16180a;

    static {
        com.google.android.gms.drive.DriveSpace driveSpace = new com.google.android.gms.drive.DriveSpace("DRIVE");
        f16174b = driveSpace;
        com.google.android.gms.drive.DriveSpace driveSpace2 = new com.google.android.gms.drive.DriveSpace("APP_DATA_FOLDER");
        f16175c = driveSpace2;
        com.google.android.gms.drive.DriveSpace driveSpace3 = new com.google.android.gms.drive.DriveSpace("PHOTOS");
        f16176d = driveSpace3;
        java.util.Set c9 = com.google.android.gms.common.util.f.c(driveSpace, driveSpace2, driveSpace3);
        f16177e = c9;
        f16178f = android.text.TextUtils.join(",", c9.toArray());
        f16179g = java.util.regex.Pattern.compile("[A-Z0-9_]*");
    }

    DriveSpace(java.lang.String str) {
        this.f16180a = (java.lang.String) z3.AbstractC3519k.l(str);
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == null || obj.getClass() != com.google.android.gms.drive.DriveSpace.class) {
            return false;
        }
        return this.f16180a.equals(((com.google.android.gms.drive.DriveSpace) obj).f16180a);
    }

    public int hashCode() {
        return this.f16180a.hashCode() ^ 1247068382;
    }

    public java.lang.String toString() {
        return this.f16180a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f16180a, false);
        A3.b.b(parcel, a9);
    }
}
