package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class UserVerificationMethodExtension extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension> CREATOR = new R3.m();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f16441a;

    public UserVerificationMethodExtension(boolean z9) {
        this.f16441a = z9;
    }

    public boolean I2() {
        return this.f16441a;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension) && this.f16441a == ((com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension) obj).f16441a;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Boolean.valueOf(this.f16441a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 1, I2());
        A3.b.b(parcel, a9);
    }
}
