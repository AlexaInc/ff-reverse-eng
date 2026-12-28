package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzf extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzf> CREATOR = new R3.p();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f16455a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f16456b;

    public zzf(byte[] bArr, byte[] bArr2) {
        this.f16455a = bArr;
        this.f16456b = bArr2;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.zzf)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.zzf zzfVar = (com.google.android.gms.fido.fido2.api.common.zzf) obj;
        return java.util.Arrays.equals(this.f16455a, zzfVar.f16455a) && java.util.Arrays.equals(this.f16456b, zzfVar.f16456b);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16455a, this.f16456b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.g(parcel, 1, this.f16455a, false);
        A3.b.g(parcel, 2, this.f16456b, false);
        A3.b.b(parcel, a9);
    }
}
