package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgh extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgh> CREATOR = new com.google.android.gms.internal.drive.C1262z();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f17188a;

    public zzgh(boolean z9) {
        this.f17188a = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 2, this.f17188a);
        A3.b.b(parcel, a9);
    }
}
