package com.android.billingclient.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Purchase {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f12657a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f12658b;

    /* renamed from: c, reason: collision with root package name */
    private final org.json.JSONObject f12659c;

    public Purchase(java.lang.String str, java.lang.String str2) {
        this.f12657a = str;
        this.f12658b = str2;
        this.f12659c = new org.json.JSONObject(str);
    }

    private final java.util.ArrayList m() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        org.json.JSONObject jSONObject = this.f12659c;
        if (jSONObject.has("productIds")) {
            org.json.JSONArray optJSONArray = jSONObject.optJSONArray("productIds");
            if (optJSONArray != null) {
                for (int i9 = 0; i9 < optJSONArray.length(); i9++) {
                    arrayList.add(optJSONArray.optString(i9));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayList.add(jSONObject.optString("productId"));
        }
        return arrayList;
    }

    public com.android.billingclient.api.C0993a a() {
        org.json.JSONObject jSONObject = this.f12659c;
        java.lang.String optString = jSONObject.optString("obfuscatedAccountId");
        java.lang.String optString2 = jSONObject.optString("obfuscatedProfileId");
        if (optString == null && optString2 == null) {
            return null;
        }
        return new com.android.billingclient.api.C0993a(optString, optString2);
    }

    public java.lang.String b() {
        java.lang.String optString = this.f12659c.optString("orderId");
        if (android.text.TextUtils.isEmpty(optString)) {
            return null;
        }
        return optString;
    }

    public java.lang.String c() {
        return this.f12657a;
    }

    public java.util.List d() {
        return m();
    }

    public int e() {
        return this.f12659c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.android.billingclient.api.Purchase)) {
            return false;
        }
        com.android.billingclient.api.Purchase purchase = (com.android.billingclient.api.Purchase) obj;
        return android.text.TextUtils.equals(this.f12657a, purchase.c()) && android.text.TextUtils.equals(this.f12658b, purchase.i());
    }

    public long f() {
        return this.f12659c.optLong("purchaseTime");
    }

    public java.lang.String g() {
        org.json.JSONObject jSONObject = this.f12659c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public int h() {
        return this.f12659c.optInt("quantity", 1);
    }

    public int hashCode() {
        return this.f12657a.hashCode();
    }

    public java.lang.String i() {
        return this.f12658b;
    }

    public java.util.ArrayList j() {
        return m();
    }

    public boolean k() {
        return this.f12659c.optBoolean("acknowledged", true);
    }

    public boolean l() {
        return this.f12659c.optBoolean("autoRenewing");
    }

    public java.lang.String toString() {
        return "Purchase. Json: ".concat(java.lang.String.valueOf(this.f12657a));
    }
}
