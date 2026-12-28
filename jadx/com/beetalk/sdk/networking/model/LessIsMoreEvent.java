package com.beetalk.sdk.networking.model;

import com.beetalk.sdk.helper.C0713k;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class LessIsMoreEvent {
    public List<LessIsMoreEventConfig> configs;
    public long id = 0;
    public long start_time = 0;
    public long end_time = 0;
    public String region = "";
    public String type = "";

    public static List a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                LessIsMoreEvent lessIsMoreEvent = new LessIsMoreEvent();
                lessIsMoreEvent.type = jSONObject.optString("type");
                lessIsMoreEvent.start_time = jSONObject.optLong("start_time");
                lessIsMoreEvent.id = jSONObject.optLong("id");
                lessIsMoreEvent.end_time = jSONObject.optLong("end_time");
                lessIsMoreEvent.region = jSONObject.optString("region");
                lessIsMoreEvent.configs = LessIsMoreEventConfig.a(jSONObject.optJSONArray("configs"));
                arrayList.add(lessIsMoreEvent);
            } catch (JSONException e5) {
                C0713k.b(e5);
                return null;
            }
        }
        return arrayList;
    }
}
