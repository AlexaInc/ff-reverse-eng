package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzx extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.events.zzx> CREATOR = new com.google.android.gms.drive.events.c();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f16210a;

    zzx(java.util.List list) {
        this.f16210a = list;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null || obj.getClass() != com.google.android.gms.drive.events.zzx.class) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return z3.AbstractC3517i.a(this.f16210a, ((com.google.android.gms.drive.events.zzx) obj).f16210a);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16210a);
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.US, "TransferStateOptions[Spaces=%s]", this.f16210a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 2, this.f16210a, false);
        A3.b.b(parcel, a9);
    }
}
