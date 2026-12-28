package com.google.android.gms.auth.api.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class SignInConfiguration extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.internal.SignInConfiguration> CREATOR = new t3.C3285u();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15689a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.auth.api.signin.GoogleSignInOptions f15690b;

    public SignInConfiguration(java.lang.String str, com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions) {
        this.f15689a = z3.AbstractC3519k.f(str);
        this.f15690b = googleSignInOptions;
    }

    public final com.google.android.gms.auth.api.signin.GoogleSignInOptions I2() {
        return this.f15690b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.api.signin.internal.SignInConfiguration)) {
            return false;
        }
        com.google.android.gms.auth.api.signin.internal.SignInConfiguration signInConfiguration = (com.google.android.gms.auth.api.signin.internal.SignInConfiguration) obj;
        if (this.f15689a.equals(signInConfiguration.f15689a)) {
            com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions = this.f15690b;
            com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions2 = signInConfiguration.f15690b;
            if (googleSignInOptions == null) {
                if (googleSignInOptions2 == null) {
                    return true;
                }
            } else if (googleSignInOptions.equals(googleSignInOptions2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return new t3.C3265a().a(this.f15689a).a(this.f15690b).b();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f15689a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, str, false);
        A3.b.u(parcel, 5, this.f15690b, i9, false);
        A3.b.b(parcel, a9);
    }
}
