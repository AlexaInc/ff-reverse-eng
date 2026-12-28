package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzad extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzad> CREATOR = new R3.e();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f16447a;

    public zzad(boolean z9) {
        this.f16447a = ((java.lang.Boolean) z3.AbstractC3519k.l(java.lang.Boolean.valueOf(z9))).booleanValue();
    }

    public final boolean equals(java.lang.Object obj) {
        return (obj instanceof com.google.android.gms.fido.fido2.api.common.zzad) && this.f16447a == ((com.google.android.gms.fido.fido2.api.common.zzad) obj).f16447a;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Boolean.valueOf(this.f16447a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 1, this.f16447a);
        A3.b.b(parcel, a9);
    }
}
