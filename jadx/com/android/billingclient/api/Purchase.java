package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Purchase {

    /* renamed from: a, reason: collision with root package name */
    private final String f9574a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9575b;

    /* renamed from: c, reason: collision with root package name */
    private final JSONObject f9576c;

    public Purchase(String str, String str2) {
        this.f9574a = str;
        this.f9575b = str2;
        this.f9576c = new JSONObject(str);
    }

    private final ArrayList m() {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f9576c;
        if (jSONObject.has("productIds")) {
            JSONArray optJSONArray = jSONObject.optJSONArray("productIds");
            if (optJSONArray != null) {
                for (int i5 = 0; i5 < optJSONArray.length(); i5++) {
                    arrayList.add(optJSONArray.optString(i5));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayList.add(jSONObject.optString("productId"));
        }
        return arrayList;
    }

    public C0633a a() {
        JSONObject jSONObject = this.f9576c;
        String optString = jSONObject.optString("obfuscatedAccountId");
        String optString2 = jSONObject.optString("obfuscatedProfileId");
        if (optString == null && optString2 == null) {
            return null;
        }
        return new C0633a(optString, optString2);
    }

    public String b() {
        String optString = this.f9576c.optString("orderId");
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        return optString;
    }

    public String c() {
        return this.f9574a;
    }

    public List d() {
        return m();
    }

    public int e() {
        return this.f9576c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        return TextUtils.equals(this.f9574a, purchase.c()) && TextUtils.equals(this.f9575b, purchase.i());
    }

    public long f() {
        return this.f9576c.optLong("purchaseTime");
    }

    public String g() {
        JSONObject jSONObject = this.f9576c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public int h() {
        return this.f9576c.optInt("quantity", 1);
    }

    public int hashCode() {
        return this.f9574a.hashCode();
    }

    public String i() {
        return this.f9575b;
    }

    public ArrayList j() {
        return m();
    }

    public boolean k() {
        return this.f9576c.optBoolean("acknowledged", true);
    }

    public boolean l() {
        return this.f9576c.optBoolean("autoRenewing");
    }

    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f9574a));
    }
}
