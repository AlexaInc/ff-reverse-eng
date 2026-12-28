package com.beetalk.sdk.networking;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ResultCodeAdapter extends com.google.gson.TypeAdapter<com.beetalk.sdk.networking.s> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.beetalk.sdk.networking.s read2(com.google.gson.stream.JsonReader jsonReader) {
        return com.beetalk.sdk.networking.s.e(com.google.gson.internal.bind.TypeAdapters.INTEGER.read2(jsonReader).intValue());
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(com.google.gson.stream.JsonWriter jsonWriter, com.beetalk.sdk.networking.s sVar) {
        com.google.gson.internal.bind.TypeAdapters.INTEGER.write(jsonWriter, java.lang.Integer.valueOf(sVar.b()));
    }
}
