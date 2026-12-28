package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AuthenticatorErrorResponse extends com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse> CREATOR = new com.google.android.gms.fido.fido2.api.common.r();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.ErrorCode f16347a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16348b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16349c;

    AuthenticatorErrorResponse(int i9, java.lang.String str, int i10) {
        try {
            this.f16347a = com.google.android.gms.fido.fido2.api.common.ErrorCode.m(i9);
            this.f16348b = str;
            this.f16349c = i10;
        } catch (com.google.android.gms.fido.fido2.api.common.ErrorCode.a e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public int I2() {
        return this.f16347a.l();
    }

    public java.lang.String J2() {
        return this.f16348b;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse authenticatorErrorResponse = (com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse) obj;
        return z3.AbstractC3517i.a(this.f16347a, authenticatorErrorResponse.f16347a) && z3.AbstractC3517i.a(this.f16348b, authenticatorErrorResponse.f16348b) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(this.f16349c), java.lang.Integer.valueOf(authenticatorErrorResponse.f16349c));
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16347a, this.f16348b, java.lang.Integer.valueOf(this.f16349c));
    }

    public java.lang.String toString() {
        g4.C1998g a9 = g4.AbstractC1999h.a(this);
        a9.a("errorCode", this.f16347a.l());
        java.lang.String str = this.f16348b;
        if (str != null) {
            a9.b("errorMessage", str);
        }
        return a9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, I2());
        A3.b.w(parcel, 3, J2(), false);
        A3.b.n(parcel, 4, this.f16349c);
        A3.b.b(parcel, a9);
    }
}
