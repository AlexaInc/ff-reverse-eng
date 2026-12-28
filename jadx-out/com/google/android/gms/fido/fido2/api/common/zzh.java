package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzh extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzh> CREATOR = new R3.q();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f16457a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f16458b;

    public zzh(boolean z9, byte[] bArr) {
        this.f16457a = z9;
        this.f16458b = bArr;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.zzh)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.zzh zzhVar = (com.google.android.gms.fido.fido2.api.common.zzh) obj;
        return this.f16457a == zzhVar.f16457a && java.util.Arrays.equals(this.f16458b, zzhVar.f16458b);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Boolean.valueOf(this.f16457a), this.f16458b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 1, this.f16457a);
        A3.b.g(parcel, 2, this.f16458b, false);
        A3.b.b(parcel, a9);
    }
}
