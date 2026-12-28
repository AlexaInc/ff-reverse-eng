package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class GGPaymentAppItem implements java.io.Serializable {
    private long id;
    private com.garena.pay.android.data.GGPaymentAppItem.Info info;

    public static class Info implements java.io.Serializable {
        private java.lang.String name = "";
        private java.lang.String description = "";
        private java.lang.String icon = "";

        /* JADX INFO: Access modifiers changed from: private */
        public static com.garena.pay.android.data.GGPaymentAppItem.Info b(org.json.JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            com.garena.pay.android.data.GGPaymentAppItem.Info info = new com.garena.pay.android.data.GGPaymentAppItem.Info();
            info.name = jSONObject.optString("name", "");
            info.description = jSONObject.optString("description", "");
            info.icon = jSONObject.optString("icon", "");
            return info;
        }
    }

    private static com.garena.pay.android.data.GGPaymentAppItem a(org.json.JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.garena.pay.android.data.GGPaymentAppItem gGPaymentAppItem = new com.garena.pay.android.data.GGPaymentAppItem();
        long optLong = jSONObject.optLong("id", 0L);
        com.garena.pay.android.data.GGPaymentAppItem.Info b9 = com.garena.pay.android.data.GGPaymentAppItem.Info.b(jSONObject.optJSONObject("info"));
        gGPaymentAppItem.c(optLong);
        gGPaymentAppItem.d(b9);
        return gGPaymentAppItem;
    }

    public static java.util.List b(org.json.JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            com.garena.pay.android.data.GGPaymentAppItem a9 = a(jSONArray.optJSONObject(i9));
            if (a9 != null) {
                arrayList.add(a9);
            }
        }
        return arrayList;
    }

    public void c(long j9) {
        this.id = j9;
    }

    public void d(com.garena.pay.android.data.GGPaymentAppItem.Info info) {
        this.info = info;
    }
}
