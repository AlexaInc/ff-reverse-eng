package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzfv extends com.google.android.gms.drive.zzu {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzfv> CREATOR = new com.google.android.gms.internal.drive.C1244t();

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.common.data.DataHolder f17180b;

    public zzfv(com.google.android.gms.common.data.DataHolder dataHolder) {
        this.f17180b = dataHolder;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void I2(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17180b, i9, false);
        A3.b.b(parcel, a9);
    }
}
