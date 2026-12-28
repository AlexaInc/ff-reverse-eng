package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzo extends com.google.android.gms.drive.zzu implements com.google.android.gms.drive.events.DriveEvent {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.events.zzo> CREATOR = new K3.c();

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.data.DataHolder f16204b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f16205c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16206d;

    public zzo(com.google.android.gms.common.data.DataHolder dataHolder, boolean z9, int i9) {
        this.f16204b = dataHolder;
        this.f16205c = z9;
        this.f16206d = i9;
    }

    @Override // com.google.android.gms.drive.zzu
    public final void I2(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f16204b, i9, false);
        A3.b.c(parcel, 3, this.f16205c);
        A3.b.n(parcel, 4, this.f16206d);
        A3.b.b(parcel, a9);
    }
}
