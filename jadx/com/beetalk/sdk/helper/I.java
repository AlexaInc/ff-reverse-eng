package com.beetalk.sdk.helper;

import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Charsets;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class I {
    private static String a(String str, boolean z5) {
        return z5 ? URLEncoder.encode(str, Charsets.UTF_8.name()) : str;
    }

    public static String b(List list) {
        return c(list, true);
    }

    public static String c(List list, boolean z5) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.beetalk.sdk.networking.c cVar = (com.beetalk.sdk.networking.c) it.next();
            sb.append(a(cVar.f10348a, z5));
            sb.append("=");
            sb.append(a(cVar.f10349b, z5));
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return sb.toString();
    }
}
