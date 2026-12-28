package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public com.google.gson.JsonElement serialize(java.lang.Long l9) {
            return l9 == null ? com.google.gson.JsonNull.INSTANCE : new com.google.gson.JsonPrimitive(l9);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public com.google.gson.JsonElement serialize(java.lang.Long l9) {
            return l9 == null ? com.google.gson.JsonNull.INSTANCE : new com.google.gson.JsonPrimitive(l9.toString());
        }
    };

    public abstract com.google.gson.JsonElement serialize(java.lang.Long l9);
}
