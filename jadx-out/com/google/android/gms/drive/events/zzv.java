package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzv extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.drive.events.DriveEvent {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.events.zzv> CREATOR = new K3.f();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f16209a;

    public zzv(java.util.List list) {
        this.f16209a = list;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null || obj.getClass() != com.google.android.gms.drive.events.zzv.class) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return z3.AbstractC3517i.a(this.f16209a, ((com.google.android.gms.drive.events.zzv) obj).f16209a);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16209a);
    }

    public final java.lang.String toString() {
        return java.lang.String.format("TransferStateEvent[%s]", android.text.TextUtils.join("','", this.f16209a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 3, this.f16209a, false);
        A3.b.b(parcel, a9);
    }
}
