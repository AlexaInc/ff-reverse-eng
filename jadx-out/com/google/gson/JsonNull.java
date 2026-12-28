package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class JsonNull extends com.google.gson.JsonElement {
    public static final com.google.gson.JsonNull INSTANCE = new com.google.gson.JsonNull();

    @java.lang.Deprecated
    public JsonNull() {
    }

    public boolean equals(java.lang.Object obj) {
        return obj instanceof com.google.gson.JsonNull;
    }

    public int hashCode() {
        return com.google.gson.JsonNull.class.hashCode();
    }

    @Override // com.google.gson.JsonElement
    public com.google.gson.JsonNull deepCopy() {
        return INSTANCE;
    }
}
