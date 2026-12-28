package com.google.android.gms.location;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbj extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.zzbj> CREATOR = new com.google.android.gms.location.e();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f18758a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18759b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f18760c;

    zzbj(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f18760c = str;
        this.f18758a = str2;
        this.f18759b = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f18758a, false);
        A3.b.w(parcel, 2, this.f18759b, false);
        A3.b.w(parcel, 5, this.f18760c, false);
        A3.b.b(parcel, a9);
    }
}
