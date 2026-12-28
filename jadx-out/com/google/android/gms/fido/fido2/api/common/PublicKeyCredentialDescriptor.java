package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PublicKeyCredentialDescriptor extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType f16403a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f16404b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f16405c;

    /* renamed from: d, reason: collision with root package name */
    private static final g4.r f16402d = g4.r.j(g4.I.f24127a, g4.I.f24128b);

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor> CREATOR = new R3.i();

    public PublicKeyCredentialDescriptor(java.lang.String str, byte[] bArr, java.util.List list) {
        z3.AbstractC3519k.l(str);
        try {
            this.f16403a = com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType.l(str);
            this.f16404b = (byte[]) z3.AbstractC3519k.l(bArr);
            this.f16405c = list;
        } catch (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType.a e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public byte[] I2() {
        return this.f16404b;
    }

    public java.util.List J2() {
        return this.f16405c;
    }

    public java.lang.String K2() {
        return this.f16403a.toString();
    }

    public boolean equals(java.lang.Object obj) {
        java.util.List list;
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor publicKeyCredentialDescriptor = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor) obj;
        if (!this.f16403a.equals(publicKeyCredentialDescriptor.f16403a) || !java.util.Arrays.equals(this.f16404b, publicKeyCredentialDescriptor.f16404b)) {
            return false;
        }
        java.util.List list2 = this.f16405c;
        if (list2 == null && publicKeyCredentialDescriptor.f16405c == null) {
            return true;
        }
        return list2 != null && (list = publicKeyCredentialDescriptor.f16405c) != null && list2.containsAll(list) && publicKeyCredentialDescriptor.f16405c.containsAll(this.f16405c);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16403a, java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16404b)), this.f16405c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, K2(), false);
        A3.b.g(parcel, 3, I2(), false);
        A3.b.A(parcel, 4, J2(), false);
        A3.b.b(parcel, a9);
    }
}
