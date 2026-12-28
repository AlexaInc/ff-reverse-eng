package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class SignRequestParams extends com.google.android.gms.fido.u2f.api.common.RequestParams {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.SignRequestParams> CREATOR = new com.google.android.gms.fido.u2f.api.common.j();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Integer f16515a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Double f16516b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f16517c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f16518d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.List f16519e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.fido.u2f.api.common.ChannelIdValue f16520f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f16521g;

    /* renamed from: h, reason: collision with root package name */
    private final java.util.Set f16522h;

    SignRequestParams(java.lang.Integer num, java.lang.Double d9, android.net.Uri uri, byte[] bArr, java.util.List list, com.google.android.gms.fido.u2f.api.common.ChannelIdValue channelIdValue, java.lang.String str) {
        this.f16515a = num;
        this.f16516b = d9;
        this.f16517c = uri;
        this.f16518d = bArr;
        z3.AbstractC3519k.b((list == null || list.isEmpty()) ? false : true, "registeredKeys must not be null or empty");
        this.f16519e = list;
        this.f16520f = channelIdValue;
        java.util.HashSet hashSet = new java.util.HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.fido.u2f.api.common.RegisteredKey registeredKey = (com.google.android.gms.fido.u2f.api.common.RegisteredKey) it.next();
            z3.AbstractC3519k.b((registeredKey.I2() == null && uri == null) ? false : true, "registered key has null appId and no request appId is provided");
            registeredKey.J2();
            z3.AbstractC3519k.b(true, "register request has null challenge and no default challenge isprovided");
            if (registeredKey.I2() != null) {
                hashSet.add(android.net.Uri.parse(registeredKey.I2()));
            }
        }
        this.f16522h = hashSet;
        z3.AbstractC3519k.b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.f16521g = str;
    }

    public android.net.Uri I2() {
        return this.f16517c;
    }

    public com.google.android.gms.fido.u2f.api.common.ChannelIdValue J2() {
        return this.f16520f;
    }

    public byte[] K2() {
        return this.f16518d;
    }

    public java.lang.String L2() {
        return this.f16521g;
    }

    public java.util.List M2() {
        return this.f16519e;
    }

    public java.lang.Integer N2() {
        return this.f16515a;
    }

    public java.lang.Double O2() {
        return this.f16516b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.fido.u2f.api.common.SignRequestParams)) {
            return false;
        }
        com.google.android.gms.fido.u2f.api.common.SignRequestParams signRequestParams = (com.google.android.gms.fido.u2f.api.common.SignRequestParams) obj;
        return z3.AbstractC3517i.a(this.f16515a, signRequestParams.f16515a) && z3.AbstractC3517i.a(this.f16516b, signRequestParams.f16516b) && z3.AbstractC3517i.a(this.f16517c, signRequestParams.f16517c) && java.util.Arrays.equals(this.f16518d, signRequestParams.f16518d) && this.f16519e.containsAll(signRequestParams.f16519e) && signRequestParams.f16519e.containsAll(this.f16519e) && z3.AbstractC3517i.a(this.f16520f, signRequestParams.f16520f) && z3.AbstractC3517i.a(this.f16521g, signRequestParams.f16521g);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16515a, this.f16517c, this.f16516b, this.f16519e, this.f16520f, this.f16521g, java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16518d)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.q(parcel, 2, N2(), false);
        A3.b.j(parcel, 3, O2(), false);
        A3.b.u(parcel, 4, I2(), i9, false);
        A3.b.g(parcel, 5, K2(), false);
        A3.b.A(parcel, 6, M2(), false);
        A3.b.u(parcel, 7, J2(), i9, false);
        A3.b.w(parcel, 8, L2(), false);
        A3.b.b(parcel, a9);
    }
}
