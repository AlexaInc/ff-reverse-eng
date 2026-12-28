package com.google.android.gms.auth.api.identity;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class SignInPassword extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.SignInPassword> CREATOR = new q3.e();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15617a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15618b;

    public SignInPassword(java.lang.String str, java.lang.String str2) {
        this.f15617a = z3.AbstractC3519k.g(((java.lang.String) z3.AbstractC3519k.m(str, "Account identifier cannot be null")).trim(), "Account identifier cannot be empty");
        this.f15618b = z3.AbstractC3519k.f(str2);
    }

    public java.lang.String I2() {
        return this.f15617a;
    }

    public java.lang.String J2() {
        return this.f15618b;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.api.identity.SignInPassword)) {
            return false;
        }
        com.google.android.gms.auth.api.identity.SignInPassword signInPassword = (com.google.android.gms.auth.api.identity.SignInPassword) obj;
        return z3.AbstractC3517i.a(this.f15617a, signInPassword.f15617a) && z3.AbstractC3517i.a(this.f15618b, signInPassword.f15618b);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15617a, this.f15618b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, I2(), false);
        A3.b.w(parcel, 2, J2(), false);
        A3.b.b(parcel, a9);
    }
}
