package com.garena.pay.android.ndk;

/* loaded from: /home/user/ff_apk/classes.dex */
public class RebateOptionItem {
    public long rebateId = 0;
    public int rebateAmount = 0;
    public int remainingDays = 0;
    public int rebateDays = 0;
    public boolean validToPurchase = false;
    public boolean validToRedeem = false;
    public boolean owned = false;
    public java.lang.String name = "";
    public java.lang.String description = "";

    public static java.util.List a(java.lang.String str) {
        if (str == null) {
            return null;
        }
        try {
            return b(new org.json.JSONObject(str).getJSONArray("rebates"));
        } catch (java.lang.Exception e9) {
            com.beetalk.sdk.helper.C1073k.b(e9);
            return null;
        }
    }

    public static java.util.List b(org.json.JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            try {
                org.json.JSONObject jSONObject = jSONArray.getJSONObject(i9);
                com.garena.pay.android.ndk.RebateOptionItem rebateOptionItem = new com.garena.pay.android.ndk.RebateOptionItem();
                rebateOptionItem.rebateId = jSONObject.optLong("id");
                org.json.JSONObject jSONObject2 = jSONObject.getJSONObject("info");
                rebateOptionItem.name = jSONObject2.optString("name");
                rebateOptionItem.description = jSONObject2.optString("description");
                rebateOptionItem.rebateDays = jSONObject2.optInt("rebate_days");
                rebateOptionItem.rebateAmount = jSONObject2.optInt("rebate_amount");
                org.json.JSONObject jSONObject3 = jSONObject.getJSONObject("user");
                rebateOptionItem.owned = jSONObject3.optBoolean("owned");
                rebateOptionItem.validToPurchase = jSONObject3.optBoolean("valid_to_purchase");
                rebateOptionItem.validToRedeem = jSONObject3.optBoolean("valid_to_redeem");
                rebateOptionItem.remainingDays = jSONObject3.optInt("remaining_days");
                arrayList.add(rebateOptionItem);
            } catch (org.json.JSONException e9) {
                com.beetalk.sdk.helper.C1073k.b(e9);
                return null;
            }
        }
        return arrayList;
    }
}
