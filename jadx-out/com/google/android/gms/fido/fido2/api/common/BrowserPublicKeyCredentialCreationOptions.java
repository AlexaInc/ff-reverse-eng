package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class BrowserPublicKeyCredentialCreationOptions extends com.google.android.gms.fido.fido2.api.common.BrowserRequestOptions {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions> CREATOR = new com.google.android.gms.fido.fido2.api.common.t();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions f16354a;

    /* renamed from: b, reason: collision with root package name */
    private final android.net.Uri f16355b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16356c;

    BrowserPublicKeyCredentialCreationOptions(com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, android.net.Uri uri, byte[] bArr) {
        this.f16354a = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions) z3.AbstractC3519k.l(publicKeyCredentialCreationOptions);
        L2(uri);
        this.f16355b = uri;
        M2(bArr);
        this.f16356c = bArr;
    }

    private static android.net.Uri L2(android.net.Uri uri) {
        z3.AbstractC3519k.l(uri);
        z3.AbstractC3519k.b(uri.getScheme() != null, "origin scheme must be non-empty");
        z3.AbstractC3519k.b(uri.getAuthority() != null, "origin authority must be non-empty");
        return uri;
    }

    private static byte[] M2(byte[] bArr) {
        boolean z9 = true;
        if (bArr != null && bArr.length != 32) {
            z9 = false;
        }
        z3.AbstractC3519k.b(z9, "clientDataHash must be 32 bytes long");
        return bArr;
    }

    public byte[] I2() {
        return this.f16356c;
    }

    public android.net.Uri J2() {
        return this.f16355b;
    }

    public com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions K2() {
        return this.f16354a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions browserPublicKeyCredentialCreationOptions = (com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions) obj;
        return z3.AbstractC3517i.a(this.f16354a, browserPublicKeyCredentialCreationOptions.f16354a) && z3.AbstractC3517i.a(this.f16355b, browserPublicKeyCredentialCreationOptions.f16355b);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16354a, this.f16355b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, K2(), i9, false);
        A3.b.u(parcel, 3, J2(), i9, false);
        A3.b.g(parcel, 4, I2(), false);
        A3.b.b(parcel, a9);
    }
}
