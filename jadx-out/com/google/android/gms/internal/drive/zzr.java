package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzr extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzr> CREATOR = new com.google.android.gms.internal.drive.q2();

    /* renamed from: a, reason: collision with root package name */
    private final int f17233a;

    public zzr(int i9) {
        z3.AbstractC3519k.b(i9 == 536870912 || i9 == 805306368, "Cannot create a new read-only contents!");
        this.f17233a = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f17233a);
        A3.b.b(parcel, a9);
    }
}
