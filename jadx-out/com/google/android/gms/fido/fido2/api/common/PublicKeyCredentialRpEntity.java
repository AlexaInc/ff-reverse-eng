package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PublicKeyCredentialRpEntity extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity> CREATOR = new R3.k();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16417a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16418b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16419c;

    public PublicKeyCredentialRpEntity(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f16417a = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f16418b = (java.lang.String) z3.AbstractC3519k.l(str2);
        this.f16419c = str3;
    }

    public java.lang.String I2() {
        return this.f16419c;
    }

    public java.lang.String J2() {
        return this.f16417a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity) obj;
        return z3.AbstractC3517i.a(this.f16417a, publicKeyCredentialRpEntity.f16417a) && z3.AbstractC3517i.a(this.f16418b, publicKeyCredentialRpEntity.f16418b) && z3.AbstractC3517i.a(this.f16419c, publicKeyCredentialRpEntity.f16419c);
    }

    public java.lang.String getName() {
        return this.f16418b;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16417a, this.f16418b, this.f16419c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, getName(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a9);
    }
}
