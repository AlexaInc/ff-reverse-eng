package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FidoAppIdExtension extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension> CREATOR = new R3.t();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16375a;

    public FidoAppIdExtension(java.lang.String str) {
        this.f16375a = (java.lang.String) z3.AbstractC3519k.l(str);
    }

    public java.lang.String I2() {
        return this.f16375a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension) {
            return this.f16375a.equals(((com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension) obj).f16375a);
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16375a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.b(parcel, a9);
    }
}
