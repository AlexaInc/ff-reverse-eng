package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class ChangeEvent extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.drive.events.ResourceEvent {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.events.ChangeEvent> CREATOR = new K3.a();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.DriveId f16186a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16187b;

    public ChangeEvent(com.google.android.gms.drive.DriveId driveId, int i9) {
        this.f16186a = driveId;
        this.f16187b = i9;
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.US, "ChangeEvent [id=%s,changeFlags=%x]", this.f16186a, java.lang.Integer.valueOf(this.f16187b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f16186a, i9, false);
        A3.b.n(parcel, 3, this.f16187b);
        A3.b.b(parcel, a9);
    }
}
