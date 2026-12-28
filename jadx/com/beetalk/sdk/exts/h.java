package com.beetalk.sdk.exts;

import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h {
    public static final String a(Gson gson, Object obj, String str) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        Intrinsics.checkNotNullParameter(str, "default");
        if (obj != null) {
            try {
                String json = gson.toJson(obj);
                Intrinsics.c(json);
                return json;
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static final String b(Gson gson, Object obj) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        return a(gson, obj, "");
    }
}
