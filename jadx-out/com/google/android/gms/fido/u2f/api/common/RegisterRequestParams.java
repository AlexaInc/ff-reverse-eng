package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class RegisterRequestParams extends com.google.android.gms.fido.u2f.api.common.RequestParams {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.RegisterRequestParams> CREATOR = new com.google.android.gms.fido.u2f.api.common.h();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Integer f16501a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Double f16502b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f16503c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f16504d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.List f16505e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.fido.u2f.api.common.ChannelIdValue f16506f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f16507g;

    /* renamed from: h, reason: collision with root package name */
    private java.util.Set f16508h;

    RegisterRequestParams(java.lang.Integer num, java.lang.Double d9, android.net.Uri uri, java.util.List list, java.util.List list2, com.google.android.gms.fido.u2f.api.common.ChannelIdValue channelIdValue, java.lang.String str) {
        this.f16501a = num;
        this.f16502b = d9;
        this.f16503c = uri;
        z3.AbstractC3519k.b((list == null || list.isEmpty()) ? false : true, "empty list of register requests is provided");
        this.f16504d = list;
        this.f16505e = list2;
        this.f16506f = channelIdValue;
        java.util.HashSet hashSet = new java.util.HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.fido.u2f.api.common.RegisterRequest registerRequest = (com.google.android.gms.fido.u2f.api.common.RegisterRequest) it.next();
            z3.AbstractC3519k.b((uri == null && registerRequest.I2() == null) ? false : true, "register request has null appId and no request appId is provided");
            if (registerRequest.I2() != null) {
                hashSet.add(android.net.Uri.parse(registerRequest.I2()));
            }
        }
        java.util.Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            com.google.android.gms.fido.u2f.api.common.RegisteredKey registeredKey = (com.google.android.gms.fido.u2f.api.common.RegisteredKey) it2.next();
            z3.AbstractC3519k.b((uri == null && registeredKey.I2() == null) ? false : true, "registered key has null appId and no request appId is provided");
            if (registeredKey.I2() != null) {
                hashSet.add(android.net.Uri.parse(registeredKey.I2()));
            }
        }
        this.f16508h = hashSet;
        z3.AbstractC3519k.b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.f16507g = str;
    }

    public android.net.Uri I2() {
        return this.f16503c;
    }

    public com.google.android.gms.fido.u2f.api.common.ChannelIdValue J2() {
        return this.f16506f;
    }

    public java.lang.String K2() {
        return this.f16507g;
    }

    public java.util.List L2() {
        return this.f16504d;
    }

    public java.util.List M2() {
        return this.f16505e;
    }

    public java.lang.Integer N2() {
        return this.f16501a;
    }

    public java.lang.Double O2() {
        return this.f16502b;
    }

    public boolean equals(java.lang.Object obj) {
        java.util.List list;
        java.util.List list2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.fido.u2f.api.common.RegisterRequestParams)) {
            return false;
        }
        com.google.android.gms.fido.u2f.api.common.RegisterRequestParams registerRequestParams = (com.google.android.gms.fido.u2f.api.common.RegisterRequestParams) obj;
        return z3.AbstractC3517i.a(this.f16501a, registerRequestParams.f16501a) && z3.AbstractC3517i.a(this.f16502b, registerRequestParams.f16502b) && z3.AbstractC3517i.a(this.f16503c, registerRequestParams.f16503c) && z3.AbstractC3517i.a(this.f16504d, registerRequestParams.f16504d) && (((list = this.f16505e) == null && registerRequestParams.f16505e == null) || (list != null && (list2 = registerRequestParams.f16505e) != null && list.containsAll(list2) && registerRequestParams.f16505e.containsAll(this.f16505e))) && z3.AbstractC3517i.a(this.f16506f, registerRequestParams.f16506f) && z3.AbstractC3517i.a(this.f16507g, registerRequestParams.f16507g);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16501a, this.f16503c, this.f16502b, this.f16504d, this.f16505e, this.f16506f, this.f16507g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.q(parcel, 2, N2(), false);
        A3.b.j(parcel, 3, O2(), false);
        A3.b.u(parcel, 4, I2(), i9, false);
        A3.b.A(parcel, 5, L2(), false);
        A3.b.A(parcel, 6, M2(), false);
        A3.b.u(parcel, 7, J2(), i9, false);
        A3.b.w(parcel, 8, K2(), false);
        A3.b.b(parcel, a9);
    }
}
