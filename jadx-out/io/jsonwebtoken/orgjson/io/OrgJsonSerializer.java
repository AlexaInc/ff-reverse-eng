package io.jsonwebtoken.orgjson.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class OrgJsonSerializer<T> implements io.jsonwebtoken.io.Serializer<T> {
    private static final java.lang.Class JSON_STRING_CLASS;
    private static final java.lang.String JSON_STRING_CLASS_NAME = "org.json.JSONString";
    private static final java.lang.String JSON_WRITER_CLASS_NAME = "org.json.JSONWriter";
    private static final java.lang.Class[] VALUE_TO_STRING_ARG_TYPES = {java.lang.Object.class};

    static {
        if (io.jsonwebtoken.lang.Classes.isAvailable(JSON_STRING_CLASS_NAME)) {
            JSON_STRING_CLASS = io.jsonwebtoken.lang.Classes.forName(JSON_STRING_CLASS_NAME);
        } else {
            JSON_STRING_CLASS = null;
        }
    }

    private static boolean isJSONString(java.lang.Object obj) {
        java.lang.Class cls = JSON_STRING_CLASS;
        if (cls != null) {
            return cls.isInstance(obj);
        }
        return false;
    }

    private org.json.JSONArray toJSONArray(java.util.Collection collection) {
        org.json.JSONArray jSONArray = new org.json.JSONArray();
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            jSONArray.put(toJSONInstance(it.next()));
        }
        return jSONArray;
    }

    private java.lang.Object toJSONInstance(java.lang.Object obj) {
        if (obj == null) {
            return org.json.JSONObject.NULL;
        }
        if ((obj instanceof org.json.JSONObject) || (obj instanceof org.json.JSONArray) || org.json.JSONObject.NULL.equals(obj) || isJSONString(obj) || (obj instanceof java.lang.Byte) || (obj instanceof java.lang.Character) || (obj instanceof java.lang.Short) || (obj instanceof java.lang.Integer) || (obj instanceof java.lang.Long) || (obj instanceof java.lang.Boolean) || (obj instanceof java.lang.Float) || (obj instanceof java.lang.Double) || (obj instanceof java.lang.String) || (obj instanceof java.math.BigInteger) || (obj instanceof java.math.BigDecimal)) {
            return obj;
        }
        if (obj instanceof java.lang.Enum) {
            return obj;
        }
        if (obj instanceof java.util.Calendar) {
            obj = ((java.util.Calendar) obj).getTime();
        }
        if (obj instanceof java.util.Date) {
            return io.jsonwebtoken.lang.DateFormats.formatIso8601((java.util.Date) obj);
        }
        if (obj instanceof byte[]) {
            return io.jsonwebtoken.io.Encoders.BASE64.encode((byte[]) obj);
        }
        if (obj instanceof char[]) {
            return new java.lang.String((char[]) obj);
        }
        if (obj instanceof java.util.Map) {
            return toJSONObject((java.util.Map) obj);
        }
        if (obj instanceof java.util.Collection) {
            return toJSONArray((java.util.Collection) obj);
        }
        if (io.jsonwebtoken.lang.Objects.isArray(obj)) {
            return toJSONArray(io.jsonwebtoken.lang.Collections.arrayToList(obj));
        }
        throw new io.jsonwebtoken.io.SerializationException("Unable to serialize object of type " + obj.getClass().getName() + " to JSON using known heuristics.");
    }

    private org.json.JSONObject toJSONObject(java.util.Map<?, ?> map) {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        for (java.util.Map.Entry<?, ?> entry : map.entrySet()) {
            jSONObject.put(java.lang.String.valueOf(entry.getKey()), toJSONInstance(entry.getValue()));
        }
        return jSONObject;
    }

    @Override // io.jsonwebtoken.io.Serializer
    public byte[] serialize(T t9) throws io.jsonwebtoken.io.SerializationException {
        try {
            return toBytes(toJSONInstance(t9));
        } catch (io.jsonwebtoken.io.SerializationException e9) {
            throw e9;
        } catch (java.lang.Exception e10) {
            throw new io.jsonwebtoken.io.SerializationException("Unable to serialize object of type " + t9.getClass().getName() + " to JSON: " + e10.getMessage(), e10);
        }
    }

    protected byte[] toBytes(java.lang.Object obj) {
        return (obj instanceof org.json.JSONObject ? obj.toString() : (java.lang.String) io.jsonwebtoken.lang.Classes.invokeStatic(JSON_WRITER_CLASS_NAME, "valueToString", VALUE_TO_STRING_ARG_TYPES, obj)).getBytes(io.jsonwebtoken.lang.Strings.UTF_8);
    }
}
