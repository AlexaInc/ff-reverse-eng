package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzv extends com.google.android.gms.drive.query.internal.zza {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.query.internal.zzv> CREATOR = new com.google.android.gms.drive.query.internal.h();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.FilterHolder f16258a;

    zzv(com.google.android.gms.drive.query.internal.FilterHolder filterHolder) {
        this.f16258a = filterHolder;
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final java.lang.Object X0(O3.c cVar) {
        return cVar.d(this.f16258a.I2().X0(cVar));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16258a, i9, false);
        A3.b.b(parcel, a9);
    }
}
