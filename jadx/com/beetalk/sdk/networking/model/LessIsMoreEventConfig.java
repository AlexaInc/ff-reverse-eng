package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.helper.C0713k;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class LessIsMoreEventConfig {
    public long rebate_id = 0;
    public long item_id = 0;
    public double price = 0.0d;
    public String extra_info = "";

    public static List a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                LessIsMoreEventConfig lessIsMoreEventConfig = new LessIsMoreEventConfig();
                lessIsMoreEventConfig.rebate_id = jSONObject.optLong("rebate_id");
                lessIsMoreEventConfig.item_id = jSONObject.optLong("item_id");
                lessIsMoreEventConfig.price = jSONObject.optDouble("price");
                JSONObject optJSONObject = jSONObject.optJSONObject("extra_info");
                if (optJSONObject != null) {
                    lessIsMoreEventConfig.extra_info = optJSONObject.toString();
                }
                arrayList.add(lessIsMoreEventConfig);
            } catch (JSONException e5) {
                C0713k.b(e5);
                return null;
            }
        }
        return arrayList;
    }

    public String toString() {
        return "rebate_id = " + this.rebate_id + ", item_id = " + this.item_id + ", price = " + this.price + "\nextra_info = " + this.extra_info;
    }
}
