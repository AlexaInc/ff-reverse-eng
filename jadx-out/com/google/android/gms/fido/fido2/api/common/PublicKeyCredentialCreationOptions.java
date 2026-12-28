package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PublicKeyCredentialCreationOptions extends com.google.android.gms.fido.fido2.api.common.RequestOptions {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions> CREATOR = new com.google.android.gms.fido.fido2.api.common.c();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity f16391a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity f16392b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16393c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f16394d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Double f16395e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f16396f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria f16397g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.Integer f16398h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.TokenBinding f16399i;

    /* renamed from: j, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference f16400j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions f16401k;

    PublicKeyCredentialCreationOptions(com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, byte[] bArr, java.util.List list, java.lang.Double d9, java.util.List list2, com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria authenticatorSelectionCriteria, java.lang.Integer num, com.google.android.gms.fido.fido2.api.common.TokenBinding tokenBinding, java.lang.String str, com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions authenticationExtensions) {
        this.f16391a = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity) z3.AbstractC3519k.l(publicKeyCredentialRpEntity);
        this.f16392b = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity) z3.AbstractC3519k.l(publicKeyCredentialUserEntity);
        this.f16393c = (byte[]) z3.AbstractC3519k.l(bArr);
        this.f16394d = (java.util.List) z3.AbstractC3519k.l(list);
        this.f16395e = d9;
        this.f16396f = list2;
        this.f16397g = authenticatorSelectionCriteria;
        this.f16398h = num;
        this.f16399i = tokenBinding;
        if (str != null) {
            try {
                this.f16400j = com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference.l(str);
            } catch (com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference.a e9) {
                throw new java.lang.IllegalArgumentException(e9);
            }
        } else {
            this.f16400j = null;
        }
        this.f16401k = authenticationExtensions;
    }

    public java.lang.String I2() {
        com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference attestationConveyancePreference = this.f16400j;
        if (attestationConveyancePreference == null) {
            return null;
        }
        return attestationConveyancePreference.toString();
    }

    public com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions J2() {
        return this.f16401k;
    }

    public com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria K2() {
        return this.f16397g;
    }

    public byte[] L2() {
        return this.f16393c;
    }

    public java.util.List M2() {
        return this.f16396f;
    }

    public java.util.List N2() {
        return this.f16394d;
    }

    public java.lang.Integer O2() {
        return this.f16398h;
    }

    public com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity P2() {
        return this.f16391a;
    }

    public java.lang.Double Q2() {
        return this.f16395e;
    }

    public com.google.android.gms.fido.fido2.api.common.TokenBinding R2() {
        return this.f16399i;
    }

    public com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity S2() {
        return this.f16392b;
    }

    public boolean equals(java.lang.Object obj) {
        java.util.List list;
        java.util.List list2;
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions) obj;
        return z3.AbstractC3517i.a(this.f16391a, publicKeyCredentialCreationOptions.f16391a) && z3.AbstractC3517i.a(this.f16392b, publicKeyCredentialCreationOptions.f16392b) && java.util.Arrays.equals(this.f16393c, publicKeyCredentialCreationOptions.f16393c) && z3.AbstractC3517i.a(this.f16395e, publicKeyCredentialCreationOptions.f16395e) && this.f16394d.containsAll(publicKeyCredentialCreationOptions.f16394d) && publicKeyCredentialCreationOptions.f16394d.containsAll(this.f16394d) && (((list = this.f16396f) == null && publicKeyCredentialCreationOptions.f16396f == null) || (list != null && (list2 = publicKeyCredentialCreationOptions.f16396f) != null && list.containsAll(list2) && publicKeyCredentialCreationOptions.f16396f.containsAll(this.f16396f))) && z3.AbstractC3517i.a(this.f16397g, publicKeyCredentialCreationOptions.f16397g) && z3.AbstractC3517i.a(this.f16398h, publicKeyCredentialCreationOptions.f16398h) && z3.AbstractC3517i.a(this.f16399i, publicKeyCredentialCreationOptions.f16399i) && z3.AbstractC3517i.a(this.f16400j, publicKeyCredentialCreationOptions.f16400j) && z3.AbstractC3517i.a(this.f16401k, publicKeyCredentialCreationOptions.f16401k);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16391a, this.f16392b, java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16393c)), this.f16394d, this.f16395e, this.f16396f, this.f16397g, this.f16398h, this.f16399i, this.f16400j, this.f16401k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, P2(), i9, false);
        A3.b.u(parcel, 3, S2(), i9, false);
        A3.b.g(parcel, 4, L2(), false);
        A3.b.A(parcel, 5, N2(), false);
        A3.b.j(parcel, 6, Q2(), false);
        A3.b.A(parcel, 7, M2(), false);
        A3.b.u(parcel, 8, K2(), i9, false);
        A3.b.q(parcel, 9, O2(), false);
        A3.b.u(parcel, 10, R2(), i9, false);
        A3.b.w(parcel, 11, I2(), false);
        A3.b.u(parcel, 12, J2(), i9, false);
        A3.b.b(parcel, a9);
    }
}
