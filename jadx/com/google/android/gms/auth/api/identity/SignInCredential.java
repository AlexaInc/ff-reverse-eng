package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SignInCredential extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInCredential> CREATOR = new k();

    /* renamed from: a, reason: collision with root package name */
    private final String f12525a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12526b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12527c;

    /* renamed from: d, reason: collision with root package name */
    private final String f12528d;

    /* renamed from: e, reason: collision with root package name */
    private final Uri f12529e;

    /* renamed from: f, reason: collision with root package name */
    private final String f12530f;

    /* renamed from: g, reason: collision with root package name */
    private final String f12531g;

    /* renamed from: h, reason: collision with root package name */
    private final String f12532h;

    /* renamed from: i, reason: collision with root package name */
    private final PublicKeyCredential f12533i;

    SignInCredential(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, PublicKeyCredential publicKeyCredential) {
        this.f12525a = (String) AbstractC2546k.l(str);
        this.f12526b = str2;
        this.f12527c = str3;
        this.f12528d = str4;
        this.f12529e = uri;
        this.f12530f = str5;
        this.f12531g = str6;
        this.f12532h = str7;
        this.f12533i = publicKeyCredential;
    }

    public String I2() {
        return this.f12528d;
    }

    public String J2() {
        return this.f12527c;
    }

    public String K2() {
        return this.f12531g;
    }

    public String L2() {
        return this.f12525a;
    }

    public String M2() {
        return this.f12530f;
    }

    public String N2() {
        return this.f12532h;
    }

    public Uri O2() {
        return this.f12529e;
    }

    public PublicKeyCredential P2() {
        return this.f12533i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return AbstractC2544i.a(this.f12525a, signInCredential.f12525a) && AbstractC2544i.a(this.f12526b, signInCredential.f12526b) && AbstractC2544i.a(this.f12527c, signInCredential.f12527c) && AbstractC2544i.a(this.f12528d, signInCredential.f12528d) && AbstractC2544i.a(this.f12529e, signInCredential.f12529e) && AbstractC2544i.a(this.f12530f, signInCredential.f12530f) && AbstractC2544i.a(this.f12531g, signInCredential.f12531g) && AbstractC2544i.a(this.f12532h, signInCredential.f12532h) && AbstractC2544i.a(this.f12533i, signInCredential.f12533i);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12525a, this.f12526b, this.f12527c, this.f12528d, this.f12529e, this.f12530f, this.f12531g, this.f12532h, this.f12533i);
    }

    public String k() {
        return this.f12526b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, L2(), false);
        A3.b.w(parcel, 2, k(), false);
        A3.b.w(parcel, 3, J2(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.u(parcel, 5, O2(), i5, false);
        A3.b.w(parcel, 6, M2(), false);
        A3.b.w(parcel, 7, K2(), false);
        A3.b.w(parcel, 8, N2(), false);
        A3.b.u(parcel, 9, P2(), i5, false);
        A3.b.b(parcel, a5);
    }
}
