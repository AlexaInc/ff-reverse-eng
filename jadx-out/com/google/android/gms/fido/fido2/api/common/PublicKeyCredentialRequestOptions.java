package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PublicKeyCredentialRequestOptions extends com.google.android.gms.fido.fido2.api.common.RequestOptions {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions> CREATOR = new com.google.android.gms.fido.fido2.api.common.e();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f16408a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Double f16409b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16410c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f16411d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Integer f16412e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.TokenBinding f16413f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzay f16414g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions f16415h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.Long f16416i;

    PublicKeyCredentialRequestOptions(byte[] bArr, java.lang.Double d9, java.lang.String str, java.util.List list, java.lang.Integer num, com.google.android.gms.fido.fido2.api.common.TokenBinding tokenBinding, java.lang.String str2, com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions authenticationExtensions, java.lang.Long l9) {
        this.f16408a = (byte[]) z3.AbstractC3519k.l(bArr);
        this.f16409b = d9;
        this.f16410c = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f16411d = list;
        this.f16412e = num;
        this.f16413f = tokenBinding;
        this.f16416i = l9;
        if (str2 != null) {
            try {
                this.f16414g = com.google.android.gms.fido.fido2.api.common.zzay.l(str2);
            } catch (R3.n e9) {
                throw new java.lang.IllegalArgumentException(e9);
            }
        } else {
            this.f16414g = null;
        }
        this.f16415h = authenticationExtensions;
    }

    public java.util.List I2() {
        return this.f16411d;
    }

    public com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions J2() {
        return this.f16415h;
    }

    public byte[] K2() {
        return this.f16408a;
    }

    public java.lang.Integer L2() {
        return this.f16412e;
    }

    public java.lang.String M2() {
        return this.f16410c;
    }

    public java.lang.Double N2() {
        return this.f16409b;
    }

    public com.google.android.gms.fido.fido2.api.common.TokenBinding O2() {
        return this.f16413f;
    }

    public boolean equals(java.lang.Object obj) {
        java.util.List list;
        java.util.List list2;
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions) obj;
        return java.util.Arrays.equals(this.f16408a, publicKeyCredentialRequestOptions.f16408a) && z3.AbstractC3517i.a(this.f16409b, publicKeyCredentialRequestOptions.f16409b) && z3.AbstractC3517i.a(this.f16410c, publicKeyCredentialRequestOptions.f16410c) && (((list = this.f16411d) == null && publicKeyCredentialRequestOptions.f16411d == null) || (list != null && (list2 = publicKeyCredentialRequestOptions.f16411d) != null && list.containsAll(list2) && publicKeyCredentialRequestOptions.f16411d.containsAll(this.f16411d))) && z3.AbstractC3517i.a(this.f16412e, publicKeyCredentialRequestOptions.f16412e) && z3.AbstractC3517i.a(this.f16413f, publicKeyCredentialRequestOptions.f16413f) && z3.AbstractC3517i.a(this.f16414g, publicKeyCredentialRequestOptions.f16414g) && z3.AbstractC3517i.a(this.f16415h, publicKeyCredentialRequestOptions.f16415h) && z3.AbstractC3517i.a(this.f16416i, publicKeyCredentialRequestOptions.f16416i);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16408a)), this.f16409b, this.f16410c, this.f16411d, this.f16412e, this.f16413f, this.f16414g, this.f16415h, this.f16416i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.g(parcel, 2, K2(), false);
        A3.b.j(parcel, 3, N2(), false);
        A3.b.w(parcel, 4, M2(), false);
        A3.b.A(parcel, 5, I2(), false);
        A3.b.q(parcel, 6, L2(), false);
        A3.b.u(parcel, 7, O2(), i9, false);
        com.google.android.gms.fido.fido2.api.common.zzay zzayVar = this.f16414g;
        A3.b.w(parcel, 8, zzayVar == null ? null : zzayVar.toString(), false);
        A3.b.u(parcel, 9, J2(), i9, false);
        A3.b.s(parcel, 10, this.f16416i, false);
        A3.b.b(parcel, a9);
    }
}
