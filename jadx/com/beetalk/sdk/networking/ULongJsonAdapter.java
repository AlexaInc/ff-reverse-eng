package com.beetalk.sdk.networking;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ULongJsonAdapter implements JsonDeserializer<String>, JsonSerializer<String> {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Intrinsics.checkNotNullParameter(jsonElement, "json");
        Intrinsics.checkNotNullParameter(type, "typeOfT");
        Intrinsics.checkNotNullParameter(jsonDeserializationContext, "context");
        try {
            String bigInteger = jsonElement.getAsBigInteger().toString();
            Intrinsics.c(bigInteger);
            return bigInteger;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JsonElement serialize(String str, Type type, JsonSerializationContext jsonSerializationContext) {
        Intrinsics.checkNotNullParameter(str, "src");
        Intrinsics.checkNotNullParameter(type, "typeOfSrc");
        Intrinsics.checkNotNullParameter(jsonSerializationContext, "context");
        Number m5 = StringsKt.m(str);
        if (m5 == null) {
            m5 = 0;
        }
        return new JsonPrimitive(m5);
    }
}
