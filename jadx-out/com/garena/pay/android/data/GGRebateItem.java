package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GGRebateItem {
    private long id = 0;
    private int days = 0;
    private double amount = 0.0d;
    private java.lang.String description = "";
    private java.lang.String name = "";
    private boolean valid = false;

    public static com.garena.pay.android.data.GGRebateItem c(org.json.JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.garena.pay.android.data.GGRebateItem gGRebateItem = new com.garena.pay.android.data.GGRebateItem();
        gGRebateItem.h(jSONObject.optLong("id"));
        gGRebateItem.j(jSONObject.optBoolean("valid"));
        gGRebateItem.f(jSONObject.optInt("rebate_days"));
        gGRebateItem.e(jSONObject.optDouble("rebate_amount"));
        gGRebateItem.i(jSONObject.optString("name"));
        gGRebateItem.g(jSONObject.optString("description"));
        return gGRebateItem;
    }

    public static java.util.List d(org.json.JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            com.garena.pay.android.data.GGRebateItem c9 = c(jSONArray.optJSONObject(i9));
            if (c9 != null) {
                arrayList.add(c9);
            }
        }
        return arrayList;
    }

    public long a() {
        return this.id;
    }

    public boolean b() {
        return this.valid;
    }

    public void e(double d9) {
        this.amount = d9;
    }

    public void f(int i9) {
        this.days = i9;
    }

    public void g(java.lang.String str) {
        this.description = str;
    }

    public void h(long j9) {
        this.id = j9;
    }

    public void i(java.lang.String str) {
        this.name = str;
    }

    public void j(boolean z9) {
        this.valid = z9;
    }
}
