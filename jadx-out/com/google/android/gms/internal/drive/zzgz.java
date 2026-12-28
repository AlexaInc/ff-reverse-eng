package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgz extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgz> CREATOR = new com.google.android.gms.internal.drive.H();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f17206a;

    public zzgz(java.util.List list) {
        this.f17206a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.y(parcel, 2, this.f17206a, false);
        A3.b.b(parcel, a9);
    }
}
