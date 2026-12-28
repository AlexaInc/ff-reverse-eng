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
public class AuthenticatorAssertionResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAssertionResponse> CREATOR = new p();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f13255a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f13256b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13257c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f13258d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f13259e;

    AuthenticatorAssertionResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f13255a = (byte[]) AbstractC2546k.l(bArr);
        this.f13256b = (byte[]) AbstractC2546k.l(bArr2);
        this.f13257c = (byte[]) AbstractC2546k.l(bArr3);
        this.f13258d = (byte[]) AbstractC2546k.l(bArr4);
        this.f13259e = bArr5;
    }

    public byte[] I2() {
        return this.f13257c;
    }

    public byte[] J2() {
        return this.f13256b;
    }

    public byte[] K2() {
        return this.f13255a;
    }

    public byte[] L2() {
        return this.f13258d;
    }

    public byte[] M2() {
        return this.f13259e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAssertionResponse)) {
            return false;
        }
        AuthenticatorAssertionResponse authenticatorAssertionResponse = (AuthenticatorAssertionResponse) obj;
        return Arrays.equals(this.f13255a, authenticatorAssertionResponse.f13255a) && Arrays.equals(this.f13256b, authenticatorAssertionResponse.f13256b) && Arrays.equals(this.f13257c, authenticatorAssertionResponse.f13257c) && Arrays.equals(this.f13258d, authenticatorAssertionResponse.f13258d) && Arrays.equals(this.f13259e, authenticatorAssertionResponse.f13259e);
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(Arrays.hashCode(this.f13255a)), Integer.valueOf(Arrays.hashCode(this.f13256b)), Integer.valueOf(Arrays.hashCode(this.f13257c)), Integer.valueOf(Arrays.hashCode(this.f13258d)), Integer.valueOf(Arrays.hashCode(this.f13259e)));
    }

    public String toString() {
        C1514g a5 = AbstractC1515h.a(this);
        C c5 = C.c();
        byte[] bArr = this.f13255a;
        a5.b("keyHandle", c5.d(bArr, 0, bArr.length));
        C c6 = C.c();
        byte[] bArr2 = this.f13256b;
        a5.b("clientDataJSON", c6.d(bArr2, 0, bArr2.length));
        C c7 = C.c();
        byte[] bArr3 = this.f13257c;
        a5.b("authenticatorData", c7.d(bArr3, 0, bArr3.length));
        C c8 = C.c();
        byte[] bArr4 = this.f13258d;
        a5.b("signature", c8.d(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.f13259e;
        if (bArr5 != null) {
            a5.b("userHandle", C.c().d(bArr5, 0, bArr5.length));
        }
        return a5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.g(parcel, 2, K2(), false);
        A3.b.g(parcel, 3, J2(), false);
        A3.b.g(parcel, 4, I2(), false);
        A3.b.g(parcel, 5, L2(), false);
        A3.b.g(parcel, 6, M2(), false);
        A3.b.b(parcel, a5);
    }
}
