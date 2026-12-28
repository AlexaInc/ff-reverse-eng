package com.beetalk.sdk.networking;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ULongJsonAdapter implements com.google.gson.JsonDeserializer<java.lang.String>, com.google.gson.JsonSerializer<java.lang.String> {
    @Override // com.google.gson.JsonDeserializer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public java.lang.String deserialize(com.google.gson.JsonElement json, java.lang.reflect.Type typeOfT, com.google.gson.JsonDeserializationContext context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            java.lang.String bigInteger = json.getAsBigInteger().toString();
            kotlin.jvm.internal.Intrinsics.c(bigInteger);
            return bigInteger;
        } catch (java.lang.Exception unused) {
            return "";
        }
    }

    @Override // com.google.gson.JsonSerializer
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.gson.JsonElement serialize(java.lang.String src, java.lang.reflect.Type typeOfSrc, com.google.gson.JsonSerializationContext context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(src, "src");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.Number m9 = kotlin.text.StringsKt.m(src);
        if (m9 == null) {
            m9 = 0;
        }
        return new com.google.gson.JsonPrimitive(m9);
    }
}
