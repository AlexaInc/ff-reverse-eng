package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class ErrorResponseData extends com.google.android.gms.fido.u2f.api.common.ResponseData {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.ErrorResponseData> CREATOR = new com.google.android.gms.fido.u2f.api.common.d();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.u2f.api.common.ErrorCode f16486a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16487b;

    ErrorResponseData(int i9, java.lang.String str) {
        this.f16486a = com.google.android.gms.fido.u2f.api.common.ErrorCode.m(i9);
        this.f16487b = str;
    }

    public int I2() {
        return this.f16486a.l();
    }

    public java.lang.String J2() {
        return this.f16487b;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.u2f.api.common.ErrorResponseData)) {
            return false;
        }
        com.google.android.gms.fido.u2f.api.common.ErrorResponseData errorResponseData = (com.google.android.gms.fido.u2f.api.common.ErrorResponseData) obj;
        return z3.AbstractC3517i.a(this.f16486a, errorResponseData.f16486a) && z3.AbstractC3517i.a(this.f16487b, errorResponseData.f16487b);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16486a, this.f16487b);
    }

    public java.lang.String toString() {
        g4.C1998g a9 = g4.AbstractC1999h.a(this);
        a9.a("errorCode", this.f16486a.l());
        java.lang.String str = this.f16487b;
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
        A3.b.b(parcel, a9);
    }
}
