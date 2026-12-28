package com.google.android.gms.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public class UserMetadata extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.UserMetadata> CREATOR = new J3.f();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16181a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16182b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16183c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f16184d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16185e;

    public UserMetadata(java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z9, java.lang.String str4) {
        this.f16181a = str;
        this.f16182b = str2;
        this.f16183c = str3;
        this.f16184d = z9;
        this.f16185e = str4;
    }

    public java.lang.String toString() {
        return java.lang.String.format("Permission ID: '%s', Display Name: '%s', Picture URL: '%s', Authenticated User: %b, Email: '%s'", this.f16181a, this.f16182b, this.f16183c, java.lang.Boolean.valueOf(this.f16184d), this.f16185e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f16181a, false);
        A3.b.w(parcel, 3, this.f16182b, false);
        A3.b.w(parcel, 4, this.f16183c, false);
        A3.b.c(parcel, 5, this.f16184d);
        A3.b.w(parcel, 6, this.f16185e, false);
        A3.b.b(parcel, a9);
    }
}
