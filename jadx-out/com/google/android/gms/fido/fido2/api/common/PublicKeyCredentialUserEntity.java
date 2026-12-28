package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PublicKeyCredentialUserEntity extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity> CREATOR = new R3.l();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f16423a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16424b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16425c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16426d;

    public PublicKeyCredentialUserEntity(byte[] bArr, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f16423a = (byte[]) z3.AbstractC3519k.l(bArr);
        this.f16424b = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f16425c = str2;
        this.f16426d = (java.lang.String) z3.AbstractC3519k.l(str3);
    }

    public java.lang.String I2() {
        return this.f16425c;
    }

    public byte[] J2() {
        return this.f16423a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity) obj;
        return java.util.Arrays.equals(this.f16423a, publicKeyCredentialUserEntity.f16423a) && z3.AbstractC3517i.a(this.f16424b, publicKeyCredentialUserEntity.f16424b) && z3.AbstractC3517i.a(this.f16425c, publicKeyCredentialUserEntity.f16425c) && z3.AbstractC3517i.a(this.f16426d, publicKeyCredentialUserEntity.f16426d);
    }

    public java.lang.String getName() {
        return this.f16424b;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16423a, this.f16424b, this.f16425c, this.f16426d);
    }

    public java.lang.String k() {
        return this.f16426d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.g(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, getName(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.w(parcel, 5, k(), false);
        A3.b.b(parcel, a9);
    }
}
