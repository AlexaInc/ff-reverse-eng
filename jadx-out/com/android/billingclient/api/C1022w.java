package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1022w {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f12884a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f12885b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f12886c;

    /* renamed from: d, reason: collision with root package name */
    private final int f12887d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f12888e;

    C1022w(java.lang.String str) {
        this.f12884a = str;
        org.json.JSONObject jSONObject = new org.json.JSONObject(str);
        this.f12885b = jSONObject.optString("productId");
        java.lang.String optString = jSONObject.optString("type");
        this.f12886c = optString;
        this.f12887d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (android.text.TextUtils.isEmpty(optString)) {
            throw new java.lang.IllegalArgumentException("Product type cannot be empty.");
        }
        this.f12888e = jSONObject.optString("serializedDocid");
    }

    public java.lang.String a() {
        return this.f12885b;
    }

    public int b() {
        return this.f12887d;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.android.billingclient.api.C1022w) {
            return android.text.TextUtils.equals(this.f12884a, ((com.android.billingclient.api.C1022w) obj).f12884a);
        }
        return false;
    }

    public int hashCode() {
        return this.f12884a.hashCode();
    }

    public java.lang.String toString() {
        return "UnfetchedProduct{productId='" + this.f12885b + "', productType='" + this.f12886c + "', statusCode=" + this.f12887d + "}";
    }
}
