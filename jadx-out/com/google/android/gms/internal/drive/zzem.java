package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzem extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzem> CREATOR = new com.google.android.gms.internal.drive.C1203f();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f17154a;

    /* renamed from: b, reason: collision with root package name */
    private final int f17155b;

    public zzem(java.util.List list, int i9) {
        this.f17154a = list;
        this.f17155b = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 2, this.f17154a, false);
        A3.b.n(parcel, 3, this.f17155b);
        A3.b.b(parcel, a9);
    }
}
