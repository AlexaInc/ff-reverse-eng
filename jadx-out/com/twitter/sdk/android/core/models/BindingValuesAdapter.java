package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class BindingValuesAdapter implements com.google.gson.JsonSerializer<com.twitter.sdk.android.core.models.BindingValues>, com.google.gson.JsonDeserializer<com.twitter.sdk.android.core.models.BindingValues> {
    private static final java.lang.String BOOLEAN_MEMBER = "boolean_value";
    private static final java.lang.String BOOLEAN_TYPE = "BOOLEAN";
    private static final java.lang.String IMAGE_TYPE = "IMAGE";
    private static final java.lang.String IMAGE_VALUE_MEMBER = "image_value";
    private static final java.lang.String STRING_TYPE = "STRING";
    private static final java.lang.String TYPE_MEMBER = "type";
    private static final java.lang.String TYPE_VALUE_MEMBER = "string_value";
    private static final java.lang.String USER_TYPE = "USER";
    private static final java.lang.String USER_VALUE_MEMBER = "user_value";

    java.lang.Object getValue(com.google.gson.JsonObject jsonObject, com.google.gson.JsonDeserializationContext jsonDeserializationContext) {
        com.google.gson.JsonElement jsonElement = jsonObject.get(TYPE_MEMBER);
        if (jsonElement == null || !jsonElement.isJsonPrimitive()) {
            return null;
        }
        java.lang.String asString = jsonElement.getAsString();
        asString.getClass();
        switch (asString) {
            case "STRING":
                return jsonDeserializationContext.deserialize(jsonObject.get(TYPE_VALUE_MEMBER), java.lang.String.class);
            case "USER":
                return jsonDeserializationContext.deserialize(jsonObject.get(USER_VALUE_MEMBER), com.twitter.sdk.android.core.models.UserValue.class);
            case "IMAGE":
                return jsonDeserializationContext.deserialize(jsonObject.get(IMAGE_VALUE_MEMBER), com.twitter.sdk.android.core.models.ImageValue.class);
            case "BOOLEAN":
                return jsonDeserializationContext.deserialize(jsonObject.get(BOOLEAN_MEMBER), java.lang.Boolean.class);
            default:
                return null;
        }
    }

    @Override // com.google.gson.JsonSerializer
    public com.google.gson.JsonElement serialize(com.twitter.sdk.android.core.models.BindingValues bindingValues, java.lang.reflect.Type type, com.google.gson.JsonSerializationContext jsonSerializationContext) {
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public com.twitter.sdk.android.core.models.BindingValues deserialize(com.google.gson.JsonElement jsonElement, java.lang.reflect.Type type, com.google.gson.JsonDeserializationContext jsonDeserializationContext) throws com.google.gson.JsonParseException {
        if (!jsonElement.isJsonObject()) {
            return new com.twitter.sdk.android.core.models.BindingValues();
        }
        java.util.Set<java.util.Map.Entry<java.lang.String, com.google.gson.JsonElement>> entrySet = jsonElement.getAsJsonObject().entrySet();
        java.util.HashMap hashMap = new java.util.HashMap(32);
        for (java.util.Map.Entry<java.lang.String, com.google.gson.JsonElement> entry : entrySet) {
            hashMap.put(entry.getKey(), getValue(entry.getValue().getAsJsonObject(), jsonDeserializationContext));
        }
        return new com.twitter.sdk.android.core.models.BindingValues(hashMap);
    }
}
