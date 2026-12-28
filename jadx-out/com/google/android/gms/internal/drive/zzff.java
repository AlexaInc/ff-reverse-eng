package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzff extends com.google.android.gms.drive.zzu {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzff> CREATOR = new com.google.android.gms.internal.drive.C1221l();

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.data.DataHolder f17157b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f17158c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.drive.zza f17159d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f17160e;

    public zzff(com.google.android.gms.common.data.DataHolder dataHolder, java.util.List list, com.google.android.gms.drive.zza zzaVar, boolean z9) {
        this.f17157b = dataHolder;
        this.f17158c = list;
        this.f17159d = zzaVar;
        this.f17160e = z9;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void I2(android.os.Parcel parcel, int i9) {
        int i10 = i9 | 1;
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17157b, i10, false);
        A3.b.A(parcel, 3, this.f17158c, false);
        A3.b.u(parcel, 4, this.f17159d, i10, false);
        A3.b.c(parcel, 5, this.f17160e);
        A3.b.b(parcel, a9);
    }
}
