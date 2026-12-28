package com.google.android.gms.auth.api.signin;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class GoogleSignInAccount extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.GoogleSignInAccount> CREATOR = new com.google.android.gms.auth.api.signin.c();

    /* renamed from: v, reason: collision with root package name */
    public static final com.google.android.gms.common.util.e f15640v = com.google.android.gms.common.util.h.d();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15641a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15642b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f15643c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f15644d;

    /* renamed from: e, reason: collision with root package name */
    private final android.net.Uri f15645e;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.String f15646f;

    /* renamed from: g, reason: collision with root package name */
    private final long f15647g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f15648h;

    /* renamed from: i, reason: collision with root package name */
    final java.util.List f15649i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f15650j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f15651k;

    /* renamed from: l, reason: collision with root package name */
    private final java.util.Set f15652l = new java.util.HashSet();

    GoogleSignInAccount(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, android.net.Uri uri, java.lang.String str5, long j9, java.lang.String str6, java.util.List list, java.lang.String str7, java.lang.String str8) {
        this.f15641a = str;
        this.f15642b = str2;
        this.f15643c = str3;
        this.f15644d = str4;
        this.f15645e = uri;
        this.f15646f = str5;
        this.f15647g = j9;
        this.f15648h = str6;
        this.f15649i = list;
        this.f15650j = str7;
        this.f15651k = str8;
    }

    public static com.google.android.gms.auth.api.signin.GoogleSignInAccount I2() {
        return X2(new android.accounts.Account("<<default account>>", "com.google"), new java.util.HashSet());
    }

    public static com.google.android.gms.auth.api.signin.GoogleSignInAccount T2(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, android.net.Uri uri, java.lang.Long l9, java.lang.String str7, java.util.Set set) {
        return new com.google.android.gms.auth.api.signin.GoogleSignInAccount(str, str2, str3, str4, uri, null, l9.longValue(), z3.AbstractC3519k.f(str7), new java.util.ArrayList((java.util.Collection) z3.AbstractC3519k.l(set)), str5, str6);
    }

    public static com.google.android.gms.auth.api.signin.GoogleSignInAccount U2(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        org.json.JSONObject jSONObject = new org.json.JSONObject(str);
        java.lang.String optString = jSONObject.optString("photoUrl");
        android.net.Uri parse = !android.text.TextUtils.isEmpty(optString) ? android.net.Uri.parse(optString) : null;
        long parseLong = java.lang.Long.parseLong(jSONObject.getString("expirationTime"));
        java.util.HashSet hashSet = new java.util.HashSet();
        org.json.JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            hashSet.add(new com.google.android.gms.common.api.Scope(jSONArray.getString(i9)));
        }
        com.google.android.gms.auth.api.signin.GoogleSignInAccount T22 = T2(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, parse, java.lang.Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        T22.f15646f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return T22;
    }

    private static com.google.android.gms.auth.api.signin.GoogleSignInAccount X2(android.accounts.Account account, java.util.Set set) {
        return T2(null, null, account.name, null, null, null, null, 0L, account.name, set);
    }

    public android.accounts.Account J2() {
        java.lang.String str = this.f15643c;
        if (str == null) {
            return null;
        }
        return new android.accounts.Account(str, "com.google");
    }

    public java.lang.String K2() {
        return this.f15643c;
    }

    public java.lang.String L2() {
        return this.f15651k;
    }

    public java.lang.String M2() {
        return this.f15650j;
    }

    public java.lang.String N2() {
        return this.f15641a;
    }

    public java.lang.String O2() {
        return this.f15642b;
    }

    public android.net.Uri P2() {
        return this.f15645e;
    }

    public java.util.Set Q2() {
        java.util.HashSet hashSet = new java.util.HashSet(this.f15649i);
        hashSet.addAll(this.f15652l);
        return hashSet;
    }

    public java.lang.String R2() {
        return this.f15646f;
    }

    public boolean S2() {
        return f15640v.a() / 1000 >= this.f15647g + (-300);
    }

    public final java.lang.String V2() {
        return this.f15648h;
    }

    public final java.lang.String W2() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            if (N2() != null) {
                jSONObject.put("id", N2());
            }
            if (O2() != null) {
                jSONObject.put("tokenId", O2());
            }
            if (K2() != null) {
                jSONObject.put("email", K2());
            }
            if (k() != null) {
                jSONObject.put("displayName", k());
            }
            if (M2() != null) {
                jSONObject.put("givenName", M2());
            }
            if (L2() != null) {
                jSONObject.put("familyName", L2());
            }
            android.net.Uri P22 = P2();
            if (P22 != null) {
                jSONObject.put("photoUrl", P22.toString());
            }
            if (R2() != null) {
                jSONObject.put("serverAuthCode", R2());
            }
            jSONObject.put("expirationTime", this.f15647g);
            jSONObject.put("obfuscatedIdentifier", this.f15648h);
            org.json.JSONArray jSONArray = new org.json.JSONArray();
            java.util.List list = this.f15649i;
            com.google.android.gms.common.api.Scope[] scopeArr = (com.google.android.gms.common.api.Scope[]) list.toArray(new com.google.android.gms.common.api.Scope[list.size()]);
            java.util.Arrays.sort(scopeArr, new java.util.Comparator() { // from class: s3.c
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.GoogleSignInAccount> creator = com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR;
                    return ((com.google.android.gms.common.api.Scope) obj).I2().compareTo(((com.google.android.gms.common.api.Scope) obj2).I2());
                }
            });
            for (com.google.android.gms.common.api.Scope scope : scopeArr) {
                jSONArray.put(scope.I2());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (org.json.JSONException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.auth.api.signin.GoogleSignInAccount)) {
            return false;
        }
        com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) obj;
        return googleSignInAccount.f15648h.equals(this.f15648h) && googleSignInAccount.Q2().equals(Q2());
    }

    public int hashCode() {
        return ((this.f15648h.hashCode() + 527) * 31) + Q2().hashCode();
    }

    public java.lang.String k() {
        return this.f15644d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, N2(), false);
        A3.b.w(parcel, 3, O2(), false);
        A3.b.w(parcel, 4, K2(), false);
        A3.b.w(parcel, 5, k(), false);
        A3.b.u(parcel, 6, P2(), i9, false);
        A3.b.w(parcel, 7, R2(), false);
        A3.b.r(parcel, 8, this.f15647g);
        A3.b.w(parcel, 9, this.f15648h, false);
        A3.b.A(parcel, 10, this.f15649i, false);
        A3.b.w(parcel, 11, M2(), false);
        A3.b.w(parcel, 12, L2(), false);
        A3.b.b(parcel, a9);
    }
}
