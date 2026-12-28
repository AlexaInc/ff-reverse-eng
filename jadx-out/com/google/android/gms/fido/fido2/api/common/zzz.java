package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzz extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzz> CREATOR = new R3.c();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f16465a;

    public zzz(boolean z9) {
        this.f16465a = ((java.lang.Boolean) z3.AbstractC3519k.l(java.lang.Boolean.valueOf(z9))).booleanValue();
    }

    public final boolean equals(java.lang.Object obj) {
        return (obj instanceof com.google.android.gms.fido.fido2.api.common.zzz) && this.f16465a == ((com.google.android.gms.fido.fido2.api.common.zzz) obj).f16465a;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Boolean.valueOf(this.f16465a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 1, this.f16465a);
        A3.b.b(parcel, a9);
    }
}
