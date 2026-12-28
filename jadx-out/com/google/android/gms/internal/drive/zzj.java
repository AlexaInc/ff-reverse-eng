package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzj extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzj> CREATOR = new com.google.android.gms.internal.drive.K0();

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.drive.DriveId f17216a;

    /* renamed from: b, reason: collision with root package name */
    final int f17217b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.drive.events.zze f17218c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.drive.events.zzx f17219d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.drive.events.zzt f17220e;

    zzj(com.google.android.gms.drive.DriveId driveId, int i9, com.google.android.gms.drive.events.zze zzeVar, com.google.android.gms.drive.events.zzx zzxVar, com.google.android.gms.drive.events.zzt zztVar) {
        this.f17216a = driveId;
        this.f17217b = i9;
        this.f17218c = zzeVar;
        this.f17219d = zzxVar;
        this.f17220e = zztVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17216a, i9, false);
        A3.b.n(parcel, 3, this.f17217b);
        A3.b.u(parcel, 4, this.f17218c, i9, false);
        A3.b.u(parcel, 5, this.f17219d, i9, false);
        A3.b.u(parcel, 6, this.f17220e, i9, false);
        A3.b.b(parcel, a9);
    }
}
