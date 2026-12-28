package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import g4.AbstractC1515h;
import g4.C;
import g4.C1514g;
import java.util.Arrays;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AuthenticatorAttestationResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAttestationResponse> CREATOR = new q();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f13260a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f13261b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13262c;

    /* renamed from: d, reason: collision with root package name */
    private final String[] f13263d;

    AuthenticatorAttestationResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        this.f13260a = (byte[]) AbstractC2546k.l(bArr);
        this.f13261b = (byte[]) AbstractC2546k.l(bArr2);
        this.f13262c = (byte[]) AbstractC2546k.l(bArr3);
        this.f13263d = (String[]) AbstractC2546k.l(strArr);
    }

    public byte[] I2() {
        return this.f13262c;
    }

    public byte[] J2() {
        return this.f13261b;
    }

    public byte[] K2() {
        return this.f13260a;
    }

    public String[] L2() {
        return this.f13263d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAttestationResponse)) {
            return false;
        }
        AuthenticatorAttestationResponse authenticatorAttestationResponse = (AuthenticatorAttestationResponse) obj;
        return Arrays.equals(this.f13260a, authenticatorAttestationResponse.f13260a) && Arrays.equals(this.f13261b, authenticatorAttestationResponse.f13261b) && Arrays.equals(this.f13262c, authenticatorAttestationResponse.f13262c);
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(Arrays.hashCode(this.f13260a)), Integer.valueOf(Arrays.hashCode(this.f13261b)), Integer.valueOf(Arrays.hashCode(this.f13262c)));
    }

    public String toString() {
        C1514g a5 = AbstractC1515h.a(this);
        C c5 = C.c();
        byte[] bArr = this.f13260a;
        a5.b("keyHandle", c5.d(bArr, 0, bArr.length));
        C c6 = C.c();
        byte[] bArr2 = this.f13261b;
        a5.b("clientDataJSON", c6.d(bArr2, 0, bArr2.length));
        C c7 = C.c();
        byte[] bArr3 = this.f13262c;
        a5.b("attestationObject", c7.d(bArr3, 0, bArr3.length));
        a5.b("transports", Arrays.toString(this.f13263d));
        return a5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.g(parcel, 2, K2(), false);
        A3.b.g(parcel, 3, J2(), false);
        A3.b.g(parcel, 4, I2(), false);
        A3.b.x(parcel, 5, L2(), false);
        A3.b.b(parcel, a5);
    }
}
