package com.garena.pay.android.ndk;

import com.beetalk.sdk.helper.C0713k;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RebateOptionItem {
    public long rebateId = 0;
    public int rebateAmount = 0;
    public int remainingDays = 0;
    public int rebateDays = 0;
    public boolean validToPurchase = false;
    public boolean validToRedeem = false;
    public boolean owned = false;
    public String name = "";
    public String description = "";

    public static List a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return b(new JSONObject(str).getJSONArray("rebates"));
        } catch (Exception e5) {
            C0713k.b(e5);
            return null;
        }
    }

    public static List b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                RebateOptionItem rebateOptionItem = new RebateOptionItem();
                rebateOptionItem.rebateId = jSONObject.optLong("id");
                JSONObject jSONObject2 = jSONObject.getJSONObject("info");
                rebateOptionItem.name = jSONObject2.optString("name");
                rebateOptionItem.description = jSONObject2.optString("description");
                rebateOptionItem.rebateDays = jSONObject2.optInt("rebate_days");
                rebateOptionItem.rebateAmount = jSONObject2.optInt("rebate_amount");
                JSONObject jSONObject3 = jSONObject.getJSONObject("user");
                rebateOptionItem.owned = jSONObject3.optBoolean("owned");
                rebateOptionItem.validToPurchase = jSONObject3.optBoolean("valid_to_purchase");
                rebateOptionItem.validToRedeem = jSONObject3.optBoolean("valid_to_redeem");
                rebateOptionItem.remainingDays = jSONObject3.optInt("remaining_days");
                arrayList.add(rebateOptionItem);
            } catch (JSONException e5) {
                C0713k.b(e5);
                return null;
            }
        }
        return arrayList;
    }
}
