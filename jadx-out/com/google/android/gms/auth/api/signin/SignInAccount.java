package com.google.android.gms.auth.api.signin;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SignInAccount extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.SignInAccount> CREATOR = new com.google.android.gms.auth.api.signin.g();

    /* renamed from: a, reason: collision with root package name */
    final java.lang.String f15681a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.auth.api.signin.GoogleSignInAccount f15682b;

    /* renamed from: c, reason: collision with root package name */
    final java.lang.String f15683c;

    SignInAccount(java.lang.String str, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount, java.lang.String str2) {
        this.f15682b = googleSignInAccount;
        this.f15681a = z3.AbstractC3519k.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.f15683c = z3.AbstractC3519k.g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    public final com.google.android.gms.auth.api.signin.GoogleSignInAccount I2() {
        return this.f15682b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f15681a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 4, str, false);
        A3.b.u(parcel, 7, this.f15682b, i9, false);
        A3.b.w(parcel, 8, this.f15683c, false);
        A3.b.b(parcel, a9);
    }
}
