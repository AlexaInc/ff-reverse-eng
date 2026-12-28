package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzq extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzq> CREATOR = new com.google.android.gms.fido.fido2.api.common.w();

    /* renamed from: a, reason: collision with root package name */
    private final long f16459a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f16460b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16461c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f16462d;

    zzq(long j9, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f16459a = j9;
        this.f16460b = (byte[]) z3.AbstractC3519k.l(bArr);
        this.f16461c = (byte[]) z3.AbstractC3519k.l(bArr2);
        this.f16462d = (byte[]) z3.AbstractC3519k.l(bArr3);
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.zzq)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.zzq zzqVar = (com.google.android.gms.fido.fido2.api.common.zzq) obj;
        return this.f16459a == zzqVar.f16459a && java.util.Arrays.equals(this.f16460b, zzqVar.f16460b) && java.util.Arrays.equals(this.f16461c, zzqVar.f16461c) && java.util.Arrays.equals(this.f16462d, zzqVar.f16462d);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Long.valueOf(this.f16459a), this.f16460b, this.f16461c, this.f16462d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 1, this.f16459a);
        A3.b.g(parcel, 2, this.f16460b, false);
        A3.b.g(parcel, 3, this.f16461c, false);
        A3.b.g(parcel, 4, this.f16462d, false);
        A3.b.b(parcel, a9);
    }
}
