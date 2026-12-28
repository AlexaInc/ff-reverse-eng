package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzai extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzai> CREATOR = new R3.h();

    /* renamed from: a, reason: collision with root package name */
    private final byte[][] f16449a;

    public zzai(byte[][] bArr) {
        z3.AbstractC3519k.a(bArr != null);
        z3.AbstractC3519k.a(1 == ((bArr.length & 1) ^ 1));
        int i9 = 0;
        while (i9 < bArr.length) {
            z3.AbstractC3519k.a(i9 == 0 || bArr[i9] != null);
            int i10 = i9 + 1;
            z3.AbstractC3519k.a(bArr[i10] != null);
            int length = bArr[i10].length;
            z3.AbstractC3519k.a(length == 32 || length == 64);
            i9 += 2;
        }
        this.f16449a = bArr;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.fido.fido2.api.common.zzai) {
            return java.util.Arrays.deepEquals(this.f16449a, ((com.google.android.gms.fido.fido2.api.common.zzai) obj).f16449a);
        }
        return false;
    }

    public final int hashCode() {
        int i9 = 0;
        for (byte[] bArr : this.f16449a) {
            i9 ^= z3.AbstractC3517i.b(bArr);
        }
        return i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.h(parcel, 1, this.f16449a, false);
        A3.b.b(parcel, a9);
    }
}
