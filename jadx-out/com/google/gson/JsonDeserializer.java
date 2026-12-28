package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface JsonDeserializer<T> {
    T deserialize(com.google.gson.JsonElement jsonElement, java.lang.reflect.Type type, com.google.gson.JsonDeserializationContext jsonDeserializationContext) throws com.google.gson.JsonParseException;
}
