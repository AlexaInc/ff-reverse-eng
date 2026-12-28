package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class LessIsMoreEventConfig {
    public long rebate_id = 0;
    public long item_id = 0;
    public double price = 0.0d;
    public java.lang.String extra_info = "";

    public static java.util.List a(org.json.JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            try {
                org.json.JSONObject jSONObject = jSONArray.getJSONObject(i9);
                com.beetalk.sdk.networking.model.LessIsMoreEventConfig lessIsMoreEventConfig = new com.beetalk.sdk.networking.model.LessIsMoreEventConfig();
                lessIsMoreEventConfig.rebate_id = jSONObject.optLong("rebate_id");
                lessIsMoreEventConfig.item_id = jSONObject.optLong("item_id");
                lessIsMoreEventConfig.price = jSONObject.optDouble("price");
                org.json.JSONObject optJSONObject = jSONObject.optJSONObject("extra_info");
                if (optJSONObject != null) {
                    lessIsMoreEventConfig.extra_info = optJSONObject.toString();
                }
                arrayList.add(lessIsMoreEventConfig);
            } catch (org.json.JSONException e9) {
                com.beetalk.sdk.helper.C1073k.b(e9);
                return null;
            }
        }
        return arrayList;
    }

    public java.lang.String toString() {
        return "rebate_id = " + this.rebate_id + ", item_id = " + this.item_id + ", price = " + this.price + "\nextra_info = " + this.extra_info;
    }
}
