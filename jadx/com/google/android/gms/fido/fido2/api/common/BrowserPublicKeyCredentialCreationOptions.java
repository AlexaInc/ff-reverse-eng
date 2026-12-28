package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class BrowserPublicKeyCredentialCreationOptions extends BrowserRequestOptions {

    @NonNull
    public static final Parcelable.Creator<BrowserPublicKeyCredentialCreationOptions> CREATOR = new t();

    /* renamed from: a, reason: collision with root package name */
    private final PublicKeyCredentialCreationOptions f13271a;

    /* renamed from: b, reason: collision with root package name */
    private final Uri f13272b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13273c;

    BrowserPublicKeyCredentialCreationOptions(PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, Uri uri, byte[] bArr) {
        this.f13271a = (PublicKeyCredentialCreationOptions) AbstractC2546k.l(publicKeyCredentialCreationOptions);
        L2(uri);
        this.f13272b = uri;
        M2(bArr);
        this.f13273c = bArr;
    }

    private static Uri L2(Uri uri) {
        AbstractC2546k.l(uri);
        AbstractC2546k.b(uri.getScheme() != null, "origin scheme must be non-empty");
        AbstractC2546k.b(uri.getAuthority() != null, "origin authority must be non-empty");
        return uri;
    }

    private static byte[] M2(byte[] bArr) {
        boolean z5 = true;
        if (bArr != null && bArr.length != 32) {
            z5 = false;
        }
        AbstractC2546k.b(z5, "clientDataHash must be 32 bytes long");
        return bArr;
    }

    public byte[] I2() {
        return this.f13273c;
    }

    public Uri J2() {
        return this.f13272b;
    }

    public PublicKeyCredentialCreationOptions K2() {
        return this.f13271a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BrowserPublicKeyCredentialCreationOptions)) {
            return false;
        }
        BrowserPublicKeyCredentialCreationOptions browserPublicKeyCredentialCreationOptions = (BrowserPublicKeyCredentialCreationOptions) obj;
        return AbstractC2544i.a(this.f13271a, browserPublicKeyCredentialCreationOptions.f13271a) && AbstractC2544i.a(this.f13272b, browserPublicKeyCredentialCreationOptions.f13272b);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13271a, this.f13272b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, K2(), i5, false);
        A3.b.u(parcel, 3, J2(), i5, false);
        A3.b.g(parcel, 4, I2(), false);
        A3.b.b(parcel, a5);
    }
}
