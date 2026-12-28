package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SignInPassword extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInPassword> CREATOR = new q3.e();

    /* renamed from: a, reason: collision with root package name */
    private final String f12534a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12535b;

    public SignInPassword(String str, String str2) {
        this.f12534a = AbstractC2546k.g(((String) AbstractC2546k.m(str, "Account identifier cannot be null")).trim(), "Account identifier cannot be empty");
        this.f12535b = AbstractC2546k.f(str2);
    }

    public String I2() {
        return this.f12534a;
    }

    public String J2() {
        return this.f12535b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInPassword)) {
            return false;
        }
        SignInPassword signInPassword = (SignInPassword) obj;
        return AbstractC2544i.a(this.f12534a, signInPassword.f12534a) && AbstractC2544i.a(this.f12535b, signInPassword.f12535b);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12534a, this.f12535b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, I2(), false);
        A3.b.w(parcel, 2, J2(), false);
        A3.b.b(parcel, a5);
    }
}
