package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class LessIsMoreEvent {
    public java.util.List<com.beetalk.sdk.networking.model.LessIsMoreEventConfig> configs;
    public long id = 0;
    public long start_time = 0;
    public long end_time = 0;
    public java.lang.String region = "";
    public java.lang.String type = "";

    public static java.util.List a(org.json.JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            try {
                org.json.JSONObject jSONObject = jSONArray.getJSONObject(i9);
                com.beetalk.sdk.networking.model.LessIsMoreEvent lessIsMoreEvent = new com.beetalk.sdk.networking.model.LessIsMoreEvent();
                lessIsMoreEvent.type = jSONObject.optString("type");
                lessIsMoreEvent.start_time = jSONObject.optLong("start_time");
                lessIsMoreEvent.id = jSONObject.optLong("id");
                lessIsMoreEvent.end_time = jSONObject.optLong("end_time");
                lessIsMoreEvent.region = jSONObject.optString("region");
                lessIsMoreEvent.configs = com.beetalk.sdk.networking.model.LessIsMoreEventConfig.a(jSONObject.optJSONArray("configs"));
                arrayList.add(lessIsMoreEvent);
            } catch (org.json.JSONException e9) {
                com.beetalk.sdk.helper.C1073k.b(e9);
                return null;
            }
        }
        return arrayList;
    }
}
