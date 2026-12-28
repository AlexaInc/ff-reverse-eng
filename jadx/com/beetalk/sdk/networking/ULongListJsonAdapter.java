package com.beetalk.sdk.networking;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ULongListJsonAdapter implements JsonDeserializer<List<? extends String>>, JsonSerializer<List<? extends String>> {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public List deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        String str;
        Intrinsics.checkNotNullParameter(jsonElement, "json");
        Intrinsics.checkNotNullParameter(type, "typeOfT");
        Intrinsics.checkNotNullParameter(jsonDeserializationContext, "context");
        JsonArray asJsonArray = jsonElement.getAsJsonArray();
        Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.v(asJsonArray, 10));
        Iterator it = asJsonArray.iterator();
        while (it.hasNext()) {
            try {
                str = ((JsonElement) it.next()).getAsBigInteger().toString();
            } catch (Exception unused) {
                str = "";
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JsonElement serialize(List list, Type type, JsonSerializationContext jsonSerializationContext) {
        Intrinsics.checkNotNullParameter(list, "src");
        Intrinsics.checkNotNullParameter(type, "typeOfSrc");
        Intrinsics.checkNotNullParameter(jsonSerializationContext, "context");
        JsonArray jsonArray = new JsonArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Number m5 = StringsKt.m((String) it.next());
            if (m5 == null) {
                m5 = 0;
            }
            jsonArray.add(m5);
        }
        return jsonArray;
    }
}
