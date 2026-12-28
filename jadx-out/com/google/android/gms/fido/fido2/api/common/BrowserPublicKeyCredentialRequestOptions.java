package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class BrowserPublicKeyCredentialRequestOptions extends com.google.android.gms.fido.fido2.api.common.BrowserRequestOptions {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions> CREATOR = new com.google.android.gms.fido.fido2.api.common.u();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions f16357a;

    /* renamed from: b, reason: collision with root package name */
    private final android.net.Uri f16358b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16359c;

    BrowserPublicKeyCredentialRequestOptions(com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions, android.net.Uri uri, byte[] bArr) {
        this.f16357a = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions) z3.AbstractC3519k.l(publicKeyCredentialRequestOptions);
        L2(uri);
        this.f16358b = uri;
        M2(bArr);
        this.f16359c = bArr;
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
        return this.f16359c;
    }

    public android.net.Uri J2() {
        return this.f16358b;
    }

    public com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions K2() {
        return this.f16357a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions browserPublicKeyCredentialRequestOptions = (com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions) obj;
        return z3.AbstractC3517i.a(this.f16357a, browserPublicKeyCredentialRequestOptions.f16357a) && z3.AbstractC3517i.a(this.f16358b, browserPublicKeyCredentialRequestOptions.f16358b);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16357a, this.f16358b);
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
