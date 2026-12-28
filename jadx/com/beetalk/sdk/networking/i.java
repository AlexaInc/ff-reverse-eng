package com.beetalk.sdk.networking;

import com.beetalk.sdk.networking.h;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i {
    public static final Object a(h.d dVar, String str, Map map, Class cls) {
        Intrinsics.checkNotNullParameter(dVar, "requestType");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map, "params");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        return c(dVar, str, map, cls, false, false, 48, null);
    }

    public static final Object b(h.d dVar, String str, Map map, Class cls, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(dVar, "requestType");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map, "params");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String h5 = h.h(dVar, str, linkedHashMap, z5, z6);
        if (h5 == null) {
            h5 = "";
        }
        if (h5.length() != 0) {
            return h.f10358f.fromJson(h5, cls);
        }
        throw new W2.b(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL);
    }

    public static /* synthetic */ Object c(h.d dVar, String str, Map map, Class cls, boolean z5, boolean z6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            dVar = h.d.POST;
        }
        if ((i5 & 16) != 0) {
            z5 = false;
        }
        return b(dVar, str, map, cls, z5, (i5 & 32) != 0 ? false : z6);
    }
}
