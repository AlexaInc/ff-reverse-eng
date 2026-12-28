package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzft extends com.google.android.gms.drive.zzu {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzft> CREATOR = new com.google.android.gms.internal.drive.C1241s();

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.common.data.DataHolder f17178b;

    /* renamed from: c, reason: collision with root package name */
    final boolean f17179c;

    public zzft(com.google.android.gms.common.data.DataHolder dataHolder, boolean z9) {
        this.f17178b = dataHolder;
        this.f17179c = z9;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void I2(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17178b, i9, false);
        A3.b.c(parcel, 3, this.f17179c);
        A3.b.b(parcel, a9);
    }
}
