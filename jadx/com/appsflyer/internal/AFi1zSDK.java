package com.appsflyer.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s7.p;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFi1zSDK {
    public final AFi1xSDK AFAdRevenueData;
    public final AFh1aSDK getCurrencyIso4217Code;
    public AFi1ySDK getMediationNetwork;

    public AFi1zSDK(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "");
        this.getMediationNetwork = getCurrencyIso4217Code(jSONObject);
        this.getCurrencyIso4217Code = getRevenue(jSONObject);
        this.AFAdRevenueData = getMediationNetwork(jSONObject);
    }

    private static JSONObject AFAdRevenueData(JSONObject jSONObject, String str) throws JSONException, NullPointerException {
        JSONObject optJSONObject;
        if (!jSONObject.has(str) || (optJSONObject = jSONObject.getJSONArray(str).optJSONObject(0).optJSONObject("data")) == null) {
            return null;
        }
        return optJSONObject.optJSONObject("v1");
    }

    private static AFi1ySDK getCurrencyIso4217Code(JSONObject jSONObject) {
        Object b5;
        AFi1ySDK aFi1ySDK;
        List k5;
        try {
            p.a aVar = s7.p.b;
            JSONObject AFAdRevenueData = AFAdRevenueData(jSONObject, "r_debugger");
            if (AFAdRevenueData != null) {
                long j5 = AFAdRevenueData.getLong("ttl");
                int i5 = AFAdRevenueData.getInt("counter");
                String optString = AFAdRevenueData.optString("app_ver", "");
                String optString2 = AFAdRevenueData.optString("sdk_ver", "");
                float optDouble = (float) AFAdRevenueData.optDouble("ratio", 1.0d);
                JSONArray optJSONArray = AFAdRevenueData.optJSONArray("tags");
                if (optJSONArray != null) {
                    Intrinsics.checkNotNullExpressionValue(optJSONArray, "");
                    k5 = new ArrayList();
                    int length = optJSONArray.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        String string = optJSONArray.getString(i6);
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        k5.add(string);
                    }
                } else {
                    k5 = CollectionsKt.k();
                }
                List list = k5;
                Intrinsics.checkNotNullExpressionValue(optString, "");
                Intrinsics.checkNotNullExpressionValue(optString2, "");
                aFi1ySDK = new AFi1ySDK(j5, optDouble, list, i5, optString, optString2);
            } else {
                aFi1ySDK = null;
            }
            b5 = s7.p.b(aFi1ySDK);
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            b5 = s7.p.b(s7.q.a(th));
        }
        return (AFi1ySDK) (s7.p.f(b5) ? null : b5);
    }

    private static AFi1xSDK getMediationNetwork(JSONObject jSONObject) {
        Object b5;
        try {
            p.a aVar = s7.p.b;
            JSONObject AFAdRevenueData = AFAdRevenueData(jSONObject, "meta_data");
            b5 = s7.p.b(AFAdRevenueData != null ? new AFi1xSDK(AFAdRevenueData.optDouble("send_rate", 1.0d)) : null);
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            b5 = s7.p.b(s7.q.a(th));
        }
        return (AFi1xSDK) (s7.p.f(b5) ? null : b5);
    }

    private static AFh1aSDK getRevenue(JSONObject jSONObject) {
        Object b5;
        try {
            p.a aVar = s7.p.b;
            JSONObject AFAdRevenueData = AFAdRevenueData(jSONObject, "exc_mngr");
            b5 = s7.p.b(AFAdRevenueData != null ? new AFh1aSDK(AFAdRevenueData.getString("sdk_ver"), AFAdRevenueData.optInt("min", -1), AFAdRevenueData.optInt("expire", -1), AFAdRevenueData.optLong("ttl", -1L)) : null);
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            b5 = s7.p.b(s7.q.a(th));
        }
        return (AFh1aSDK) (s7.p.f(b5) ? null : b5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.a(AFi1zSDK.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.d(obj, "");
        AFi1zSDK aFi1zSDK = (AFi1zSDK) obj;
        return Intrinsics.a(this.getCurrencyIso4217Code, aFi1zSDK.getCurrencyIso4217Code) && Intrinsics.a(this.AFAdRevenueData, aFi1zSDK.AFAdRevenueData) && Intrinsics.a(this.getMediationNetwork, aFi1zSDK.getMediationNetwork);
    }

    public final int hashCode() {
        AFh1aSDK aFh1aSDK = this.getCurrencyIso4217Code;
        int hashCode = (aFh1aSDK != null ? aFh1aSDK.hashCode() : 0) * 31;
        AFi1xSDK aFi1xSDK = this.AFAdRevenueData;
        int hashCode2 = (hashCode + (aFi1xSDK != null ? aFi1xSDK.hashCode() : 0)) * 31;
        AFi1ySDK aFi1ySDK = this.getMediationNetwork;
        return hashCode2 + (aFi1ySDK != null ? aFi1ySDK.hashCode() : 0);
    }
}
