package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import g4.AbstractC1515h;
import g4.C1514g;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AuthenticatorErrorResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorErrorResponse> CREATOR = new r();

    /* renamed from: a, reason: collision with root package name */
    private final ErrorCode f13264a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13265b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13266c;

    AuthenticatorErrorResponse(int i5, String str, int i6) {
        try {
            this.f13264a = ErrorCode.m(i5);
            this.f13265b = str;
            this.f13266c = i6;
        } catch (ErrorCode.a e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public int I2() {
        return this.f13264a.l();
    }

    public String J2() {
        return this.f13265b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorErrorResponse)) {
            return false;
        }
        AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) obj;
        return AbstractC2544i.a(this.f13264a, authenticatorErrorResponse.f13264a) && AbstractC2544i.a(this.f13265b, authenticatorErrorResponse.f13265b) && AbstractC2544i.a(Integer.valueOf(this.f13266c), Integer.valueOf(authenticatorErrorResponse.f13266c));
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13264a, this.f13265b, Integer.valueOf(this.f13266c));
    }

    public String toString() {
        C1514g a5 = AbstractC1515h.a(this);
        a5.a("errorCode", this.f13264a.l());
        String str = this.f13265b;
        if (str != null) {
            a5.b("errorMessage", str);
        }
        return a5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, I2());
        A3.b.w(parcel, 3, J2(), false);
        A3.b.n(parcel, 4, this.f13266c);
        A3.b.b(parcel, a5);
    }
}
