package com.garena.pay.android.data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GGPaymentAppItem implements Serializable {
    private long id;
    private Info info;

    public static class Info implements Serializable {
        private String name = "";
        private String description = "";
        private String icon = "";

        /* JADX INFO: Access modifiers changed from: private */
        public static Info b(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            Info info = new Info();
            info.name = jSONObject.optString("name", "");
            info.description = jSONObject.optString("description", "");
            info.icon = jSONObject.optString("icon", "");
            return info;
        }
    }

    private static GGPaymentAppItem a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        GGPaymentAppItem gGPaymentAppItem = new GGPaymentAppItem();
        long optLong = jSONObject.optLong("id", 0L);
        Info b5 = Info.b(jSONObject.optJSONObject("info"));
        gGPaymentAppItem.c(optLong);
        gGPaymentAppItem.d(b5);
        return gGPaymentAppItem;
    }

    public static List b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            GGPaymentAppItem a5 = a(jSONArray.optJSONObject(i5));
            if (a5 != null) {
                arrayList.add(a5);
            }
        }
        return arrayList;
    }

    public void c(long j5) {
        this.id = j5;
    }

    public void d(Info info) {
        this.info = info;
    }
}
