package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PublicKeyCredentialParameters extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters> CREATOR = new R3.j();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType f16406a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier f16407b;

    public PublicKeyCredentialParameters(java.lang.String str, int i9) {
        z3.AbstractC3519k.l(str);
        try {
            this.f16406a = com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType.l(str);
            z3.AbstractC3519k.l(java.lang.Integer.valueOf(i9));
            try {
                this.f16407b = com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier.i(i9);
            } catch (com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier.a e9) {
                throw new java.lang.IllegalArgumentException(e9);
            }
        } catch (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType.a e10) {
            throw new java.lang.IllegalArgumentException(e10);
        }
    }

    public int I2() {
        return this.f16407b.l();
    }

    public java.lang.String J2() {
        return this.f16406a.toString();
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters publicKeyCredentialParameters = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters) obj;
        return this.f16406a.equals(publicKeyCredentialParameters.f16406a) && this.f16407b.equals(publicKeyCredentialParameters.f16407b);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16406a, this.f16407b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, J2(), false);
        A3.b.q(parcel, 3, java.lang.Integer.valueOf(I2()), false);
        A3.b.b(parcel, a9);
    }
}
