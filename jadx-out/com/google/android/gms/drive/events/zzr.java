package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzr extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.drive.events.DriveEvent {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.events.zzr> CREATOR = new K3.d();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.drive.zzh f16207a;

    public zzr(com.google.android.gms.internal.drive.zzh zzhVar) {
        this.f16207a = zzhVar;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null || obj.getClass() != com.google.android.gms.drive.events.zzr.class) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return z3.AbstractC3517i.a(this.f16207a, ((com.google.android.gms.drive.events.zzr) obj).f16207a);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16207a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f16207a, i9, false);
        A3.b.b(parcel, a9);
    }
}
