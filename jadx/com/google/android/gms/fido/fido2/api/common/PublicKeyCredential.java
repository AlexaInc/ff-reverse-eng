package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PublicKeyCredential extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredential> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    private final String f13300a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13301b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13302c;

    /* renamed from: d, reason: collision with root package name */
    private final AuthenticatorAttestationResponse f13303d;

    /* renamed from: e, reason: collision with root package name */
    private final AuthenticatorAssertionResponse f13304e;

    /* renamed from: f, reason: collision with root package name */
    private final AuthenticatorErrorResponse f13305f;

    /* renamed from: g, reason: collision with root package name */
    private final AuthenticationExtensionsClientOutputs f13306g;

    /* renamed from: h, reason: collision with root package name */
    private final String f13307h;

    PublicKeyCredential(String str, String str2, byte[] bArr, AuthenticatorAttestationResponse authenticatorAttestationResponse, AuthenticatorAssertionResponse authenticatorAssertionResponse, AuthenticatorErrorResponse authenticatorErrorResponse, AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs, String str3) {
        boolean z5 = true;
        if ((authenticatorAttestationResponse == null || authenticatorAssertionResponse != null || authenticatorErrorResponse != null) && ((authenticatorAttestationResponse != null || authenticatorAssertionResponse == null || authenticatorErrorResponse != null) && (authenticatorAttestationResponse != null || authenticatorAssertionResponse != null || authenticatorErrorResponse == null))) {
            z5 = false;
        }
        AbstractC2546k.a(z5);
        this.f13300a = str;
        this.f13301b = str2;
        this.f13302c = bArr;
        this.f13303d = authenticatorAttestationResponse;
        this.f13304e = authenticatorAssertionResponse;
        this.f13305f = authenticatorErrorResponse;
        this.f13306g = authenticationExtensionsClientOutputs;
        this.f13307h = str3;
    }

    public String I2() {
        return this.f13307h;
    }

    public AuthenticationExtensionsClientOutputs J2() {
        return this.f13306g;
    }

    public String K2() {
        return this.f13300a;
    }

    public byte[] L2() {
        return this.f13302c;
    }

    public String M2() {
        return this.f13301b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredential)) {
            return false;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) obj;
        return AbstractC2544i.a(this.f13300a, publicKeyCredential.f13300a) && AbstractC2544i.a(this.f13301b, publicKeyCredential.f13301b) && Arrays.equals(this.f13302c, publicKeyCredential.f13302c) && AbstractC2544i.a(this.f13303d, publicKeyCredential.f13303d) && AbstractC2544i.a(this.f13304e, publicKeyCredential.f13304e) && AbstractC2544i.a(this.f13305f, publicKeyCredential.f13305f) && AbstractC2544i.a(this.f13306g, publicKeyCredential.f13306g) && AbstractC2544i.a(this.f13307h, publicKeyCredential.f13307h);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13300a, this.f13301b, this.f13302c, this.f13304e, this.f13303d, this.f13305f, this.f13306g, this.f13307h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, K2(), false);
        A3.b.w(parcel, 2, M2(), false);
        A3.b.g(parcel, 3, L2(), false);
        A3.b.u(parcel, 4, this.f13303d, i5, false);
        A3.b.u(parcel, 5, this.f13304e, i5, false);
        A3.b.u(parcel, 6, this.f13305f, i5, false);
        A3.b.u(parcel, 7, J2(), i5, false);
        A3.b.w(parcel, 8, I2(), false);
        A3.b.b(parcel, a5);
    }
}
