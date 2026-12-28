package com.google.android.gms.auth.api.identity;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AuthorizationRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.AuthorizationRequest> CREATOR = new com.google.android.gms.auth.api.identity.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f15548a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15549b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f15550c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f15551d;

    /* renamed from: e, reason: collision with root package name */
    private final android.accounts.Account f15552e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f15553f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f15554g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f15555h;

    /* renamed from: i, reason: collision with root package name */
    private final android.os.Bundle f15556i;

    AuthorizationRequest(java.util.List list, java.lang.String str, boolean z9, boolean z10, android.accounts.Account account, java.lang.String str2, java.lang.String str3, boolean z11, android.os.Bundle bundle) {
        boolean z12 = false;
        if (list != null && !list.isEmpty()) {
            z12 = true;
        }
        z3.AbstractC3519k.b(z12, "requestedScopes cannot be null or empty");
        this.f15548a = list;
        this.f15549b = str;
        this.f15550c = z9;
        this.f15551d = z10;
        this.f15552e = account;
        this.f15553f = str2;
        this.f15554g = str3;
        this.f15555h = z11;
        this.f15556i = bundle;
    }

    public android.accounts.Account I2() {
        return this.f15552e;
    }

    public java.lang.String J2() {
        return this.f15553f;
    }

    public java.util.List K2() {
        return this.f15548a;
    }

    public java.lang.String L2() {
        return this.f15549b;
    }

    public boolean M2() {
        return this.f15555h;
    }

    public boolean N2() {
        return this.f15550c;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.api.identity.AuthorizationRequest)) {
            return false;
        }
        com.google.android.gms.auth.api.identity.AuthorizationRequest authorizationRequest = (com.google.android.gms.auth.api.identity.AuthorizationRequest) obj;
        if (this.f15548a.size() == authorizationRequest.f15548a.size() && this.f15548a.containsAll(authorizationRequest.f15548a)) {
            android.os.Bundle bundle = authorizationRequest.f15556i;
            android.os.Bundle bundle2 = this.f15556i;
            if (bundle2 == null) {
                if (bundle == null) {
                    bundle = null;
                }
                return false;
            }
            if (bundle2 == null || bundle != null) {
                if (bundle2 != null) {
                    if (bundle2.size() != bundle.size()) {
                        return false;
                    }
                    for (java.lang.String str : this.f15556i.keySet()) {
                        if (!z3.AbstractC3517i.a(this.f15556i.getString(str), bundle.getString(str))) {
                            return false;
                        }
                    }
                }
                if (this.f15550c == authorizationRequest.f15550c && this.f15555h == authorizationRequest.f15555h && this.f15551d == authorizationRequest.f15551d && z3.AbstractC3517i.a(this.f15549b, authorizationRequest.f15549b) && z3.AbstractC3517i.a(this.f15552e, authorizationRequest.f15552e) && z3.AbstractC3517i.a(this.f15553f, authorizationRequest.f15553f) && z3.AbstractC3517i.a(this.f15554g, authorizationRequest.f15554g)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15548a, this.f15549b, java.lang.Boolean.valueOf(this.f15550c), java.lang.Boolean.valueOf(this.f15555h), java.lang.Boolean.valueOf(this.f15551d), this.f15552e, this.f15553f, this.f15554g, this.f15556i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, K2(), false);
        A3.b.w(parcel, 2, L2(), false);
        A3.b.c(parcel, 3, N2());
        A3.b.c(parcel, 4, this.f15551d);
        A3.b.u(parcel, 5, I2(), i9, false);
        A3.b.w(parcel, 6, J2(), false);
        A3.b.w(parcel, 7, this.f15554g, false);
        A3.b.c(parcel, 8, M2());
        A3.b.f(parcel, 9, this.f15556i, false);
        A3.b.b(parcel, a9);
    }
}
