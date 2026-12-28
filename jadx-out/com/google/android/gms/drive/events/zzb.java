package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzb extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.drive.events.DriveEvent {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.events.zzb> CREATOR = new K3.b();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.events.zze f16200a;

    public zzb(com.google.android.gms.drive.events.zze zzeVar) {
        this.f16200a = zzeVar;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null || obj.getClass() != com.google.android.gms.drive.events.zzb.class) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return z3.AbstractC3517i.a(this.f16200a, ((com.google.android.gms.drive.events.zzb) obj).f16200a);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16200a);
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.US, "ChangesAvailableEvent [changesAvailableOptions=%s]", this.f16200a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 3, this.f16200a, i9, false);
        A3.b.b(parcel, a9);
    }
}
