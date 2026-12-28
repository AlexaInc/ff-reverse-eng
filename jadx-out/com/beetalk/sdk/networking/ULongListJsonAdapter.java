package com.beetalk.sdk.networking;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ULongListJsonAdapter implements com.google.gson.JsonDeserializer<java.util.List<? extends java.lang.String>>, com.google.gson.JsonSerializer<java.util.List<? extends java.lang.String>> {
    @Override // com.google.gson.JsonDeserializer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public java.util.List deserialize(com.google.gson.JsonElement json, java.lang.reflect.Type typeOfT, com.google.gson.JsonDeserializationContext context) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.google.gson.JsonArray asJsonArray = json.getAsJsonArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(asJsonArray, 10));
        java.util.Iterator<com.google.gson.JsonElement> it = asJsonArray.iterator();
        while (it.hasNext()) {
            try {
                str = it.next().getAsBigInteger().toString();
            } catch (java.lang.Exception unused) {
                str = "";
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // com.google.gson.JsonSerializer
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.gson.JsonElement serialize(java.util.List src, java.lang.reflect.Type typeOfSrc, com.google.gson.JsonSerializationContext context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(src, "src");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.google.gson.JsonArray jsonArray = new com.google.gson.JsonArray();
        java.util.Iterator it = src.iterator();
        while (it.hasNext()) {
            java.lang.Number m9 = kotlin.text.StringsKt.m((java.lang.String) it.next());
            if (m9 == null) {
                m9 = 0;
            }
            jsonArray.add(m9);
        }
        return jsonArray;
    }
}
