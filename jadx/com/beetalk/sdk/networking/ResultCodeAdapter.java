package com.beetalk.sdk.networking;

import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ResultCodeAdapter extends TypeAdapter<s> {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public s read(JsonReader jsonReader) {
        return s.e(((Number) TypeAdapters.INTEGER.read(jsonReader)).intValue());
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, s sVar) {
        TypeAdapters.INTEGER.write(jsonWriter, Integer.valueOf(sVar.b()));
    }
}
