package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzab extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzab> CREATOR = new R3.d();

    /* renamed from: a, reason: collision with root package name */
    private final long f16446a;

    public zzab(long j9) {
        this.f16446a = ((java.lang.Long) z3.AbstractC3519k.l(java.lang.Long.valueOf(j9))).longValue();
    }

    public final boolean equals(java.lang.Object obj) {
        return (obj instanceof com.google.android.gms.fido.fido2.api.common.zzab) && this.f16446a == ((com.google.android.gms.fido.fido2.api.common.zzab) obj).f16446a;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Long.valueOf(this.f16446a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 1, this.f16446a);
        A3.b.b(parcel, a9);
    }
}
