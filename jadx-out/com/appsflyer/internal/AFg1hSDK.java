package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1hSDK {
    public static org.json.JSONObject getCurrencyIso4217Code(java.util.Map<java.lang.String, ?> map) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        for (java.util.Map.Entry<java.lang.String, ?> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), getRevenue(entry.getValue()));
            } catch (org.json.JSONException unused) {
            }
        }
        return jSONObject;
    }

    public static org.json.JSONObject getMonetizationNetwork(java.lang.String str) {
        if (str == null) {
            return null;
        }
        try {
            return new org.json.JSONObject(str);
        } catch (org.json.JSONException unused) {
            return null;
        }
    }

    private static java.lang.Object getRevenue(java.lang.Object obj) {
        if (obj == null) {
            return org.json.JSONObject.NULL;
        }
        if ((obj instanceof org.json.JSONArray) || (obj instanceof org.json.JSONObject) || obj.equals(org.json.JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof java.util.Collection) {
                org.json.JSONArray jSONArray = new org.json.JSONArray();
                java.util.Iterator it = ((java.util.Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(getRevenue(it.next()));
                }
                return jSONArray;
            }
            if (!obj.getClass().isArray()) {
                return obj instanceof java.util.Map ? getCurrencyIso4217Code((java.util.Map) obj) : ((obj instanceof java.lang.Boolean) || (obj instanceof java.lang.Byte) || (obj instanceof java.lang.Character) || (obj instanceof java.lang.Double) || (obj instanceof java.lang.Float) || (obj instanceof java.lang.Integer) || (obj instanceof java.lang.Long) || (obj instanceof java.lang.Short) || (obj instanceof java.lang.String)) ? obj : obj.toString();
            }
            int length = java.lang.reflect.Array.getLength(obj);
            org.json.JSONArray jSONArray2 = new org.json.JSONArray();
            for (int i9 = 0; i9 < length; i9++) {
                jSONArray2.put(getRevenue(java.lang.reflect.Array.get(obj, i9)));
            }
            return jSONArray2;
        } catch (java.lang.Exception unused) {
            return org.json.JSONObject.NULL;
        }
    }

    public static java.util.Map<java.lang.String, java.lang.Object> getMonetizationNetwork(@androidx.annotation.NonNull org.json.JSONObject jSONObject) throws org.json.JSONException {
        java.util.HashMap hashMap = new java.util.HashMap();
        java.util.Iterator<java.lang.String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            java.lang.String next = keys.next();
            java.lang.Object obj = jSONObject.get(next);
            if (obj instanceof org.json.JSONArray) {
                obj = getRevenue((org.json.JSONArray) obj);
            } else if (obj instanceof org.json.JSONObject) {
                obj = getMonetizationNetwork((org.json.JSONObject) obj);
            }
            hashMap.put(next, obj);
        }
        return hashMap;
    }

    private static java.util.List<java.lang.Object> getRevenue(org.json.JSONArray jSONArray) throws org.json.JSONException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            java.lang.Object obj = jSONArray.get(i9);
            if (obj instanceof org.json.JSONArray) {
                obj = getRevenue((org.json.JSONArray) obj);
            } else if (obj instanceof org.json.JSONObject) {
                obj = getMonetizationNetwork((org.json.JSONObject) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }
}
