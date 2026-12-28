package com.google.android.gms.auth.api.identity;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class GetSignInIntentRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.GetSignInIntentRequest> CREATOR = new com.google.android.gms.auth.api.identity.d();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15591a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15592b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f15593c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f15594d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f15595e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15596f;

    GetSignInIntentRequest(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, boolean z9, int i9) {
        z3.AbstractC3519k.l(str);
        this.f15591a = str;
        this.f15592b = str2;
        this.f15593c = str3;
        this.f15594d = str4;
        this.f15595e = z9;
        this.f15596f = i9;
    }

    public java.lang.String I2() {
        return this.f15592b;
    }

    public java.lang.String J2() {
        return this.f15594d;
    }

    public java.lang.String K2() {
        return this.f15591a;
    }

    public boolean L2() {
        return this.f15595e;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.api.identity.GetSignInIntentRequest)) {
            return false;
        }
        com.google.android.gms.auth.api.identity.GetSignInIntentRequest getSignInIntentRequest = (com.google.android.gms.auth.api.identity.GetSignInIntentRequest) obj;
        return z3.AbstractC3517i.a(this.f15591a, getSignInIntentRequest.f15591a) && z3.AbstractC3517i.a(this.f15594d, getSignInIntentRequest.f15594d) && z3.AbstractC3517i.a(this.f15592b, getSignInIntentRequest.f15592b) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(this.f15595e), java.lang.Boolean.valueOf(getSignInIntentRequest.f15595e)) && this.f15596f == getSignInIntentRequest.f15596f;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15591a, this.f15592b, this.f15594d, java.lang.Boolean.valueOf(this.f15595e), java.lang.Integer.valueOf(this.f15596f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, K2(), false);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.w(parcel, 3, this.f15593c, false);
        A3.b.w(parcel, 4, J2(), false);
        A3.b.c(parcel, 5, L2());
        A3.b.n(parcel, 6, this.f15596f);
        A3.b.b(parcel, a9);
    }
}
