package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import t3.C2376a;
import t3.C2396u;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SignInConfiguration extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new C2396u();

    /* renamed from: a, reason: collision with root package name */
    private final String f12606a;

    /* renamed from: b, reason: collision with root package name */
    private final GoogleSignInOptions f12607b;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        this.f12606a = AbstractC2546k.f(str);
        this.f12607b = googleSignInOptions;
    }

    public final GoogleSignInOptions I2() {
        return this.f12607b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f12606a.equals(signInConfiguration.f12606a)) {
            GoogleSignInOptions googleSignInOptions = this.f12607b;
            GoogleSignInOptions googleSignInOptions2 = signInConfiguration.f12607b;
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
        return new C2376a().a(this.f12606a).a(this.f12607b).b();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f12606a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, str, false);
        A3.b.u(parcel, 5, this.f12607b, i5, false);
        A3.b.b(parcel, a5);
    }
}
