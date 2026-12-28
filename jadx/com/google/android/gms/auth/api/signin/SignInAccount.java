package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInAccount> CREATOR = new g();

    /* renamed from: a, reason: collision with root package name */
    final String f12598a;

    /* renamed from: b, reason: collision with root package name */
    private final GoogleSignInAccount f12599b;

    /* renamed from: c, reason: collision with root package name */
    final String f12600c;

    SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f12599b = googleSignInAccount;
        this.f12598a = AbstractC2546k.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.f12600c = AbstractC2546k.g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    public final GoogleSignInAccount I2() {
        return this.f12599b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f12598a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 4, str, false);
        A3.b.u(parcel, 7, this.f12599b, i5, false);
        A3.b.w(parcel, 8, this.f12600c, false);
        A3.b.b(parcel, a5);
    }
}
