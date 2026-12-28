package io.jsonwebtoken.orgjson.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class OrgJsonDeserializer implements io.jsonwebtoken.io.Deserializer<java.lang.Object> {
    private java.lang.Object convertIfNecessary(java.lang.Object obj) {
        if (org.json.JSONObject.NULL.equals(obj)) {
            return null;
        }
        return obj instanceof org.json.JSONArray ? toList((org.json.JSONArray) obj) : obj instanceof org.json.JSONObject ? toMap((org.json.JSONObject) obj) : obj;
    }

    private java.lang.Object parse(java.lang.String str) throws org.json.JSONException {
        org.json.JSONTokener jSONTokener = new org.json.JSONTokener(str);
        char nextClean = jSONTokener.nextClean();
        jSONTokener.back();
        return nextClean == '{' ? toMap(new org.json.JSONObject(jSONTokener)) : nextClean == '[' ? toList(new org.json.JSONArray(jSONTokener)) : convertIfNecessary(jSONTokener.nextValue());
    }

    private java.util.List<java.lang.Object> toList(org.json.JSONArray jSONArray) {
        int length = jSONArray.length();
        java.util.ArrayList arrayList = new java.util.ArrayList(length);
        for (int i9 = 0; i9 < length; i9++) {
            arrayList.add(convertIfNecessary(jSONArray.get(i9)));
        }
        return arrayList;
    }

    private java.util.Map<java.lang.String, java.lang.Object> toMap(org.json.JSONObject jSONObject) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.util.Iterator<java.lang.String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            java.lang.String next = keys.next();
            linkedHashMap.put(next, convertIfNecessary(jSONObject.get(next)));
        }
        return linkedHashMap;
    }

    @Override // io.jsonwebtoken.io.Deserializer
    public java.lang.Object deserialize(byte[] bArr) throws io.jsonwebtoken.io.DeserializationException {
        io.jsonwebtoken.lang.Assert.notNull(bArr, "JSON byte array cannot be null");
        if (bArr.length == 0) {
            throw new io.jsonwebtoken.io.DeserializationException("Invalid JSON: zero length byte array.");
        }
        try {
            return parse(new java.lang.String(bArr, io.jsonwebtoken.lang.Strings.UTF_8));
        } catch (java.lang.Exception e9) {
            throw new io.jsonwebtoken.io.DeserializationException("Invalid JSON: " + e9.getMessage(), e9);
        }
    }
}
