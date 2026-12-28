package com.garena.pay.android.data;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GGRebateItem {
    private long id = 0;
    private int days = 0;
    private double amount = 0.0d;
    private String description = "";
    private String name = "";
    private boolean valid = false;

    public static GGRebateItem c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        GGRebateItem gGRebateItem = new GGRebateItem();
        gGRebateItem.h(jSONObject.optLong("id"));
        gGRebateItem.j(jSONObject.optBoolean("valid"));
        gGRebateItem.f(jSONObject.optInt("rebate_days"));
        gGRebateItem.e(jSONObject.optDouble("rebate_amount"));
        gGRebateItem.i(jSONObject.optString("name"));
        gGRebateItem.g(jSONObject.optString("description"));
        return gGRebateItem;
    }

    public static List d(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            GGRebateItem c5 = c(jSONArray.optJSONObject(i5));
            if (c5 != null) {
                arrayList.add(c5);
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

    public void e(double d5) {
        this.amount = d5;
    }

    public void f(int i5) {
        this.days = i5;
    }

    public void g(String str) {
        this.description = str;
    }

    public void h(long j5) {
        this.id = j5;
    }

    public void i(String str) {
        this.name = str;
    }

    public void j(boolean z5) {
        this.valid = z5;
    }
}
