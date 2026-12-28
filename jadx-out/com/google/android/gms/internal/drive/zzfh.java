package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzfh extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzfh> CREATOR = new com.google.android.gms.internal.drive.C1224m();

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.drive.Contents f17161a;

    /* renamed from: b, reason: collision with root package name */
    final boolean f17162b;

    public zzfh(com.google.android.gms.drive.Contents contents, boolean z9) {
        this.f17161a = contents;
        this.f17162b = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17161a, i9, false);
        A3.b.c(parcel, 3, this.f17162b);
        A3.b.b(parcel, a9);
    }
}
