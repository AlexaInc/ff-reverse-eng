package com.beetalk.sdk.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class I {
    private static java.lang.String a(java.lang.String str, boolean z9) {
        return z9 ? java.net.URLEncoder.encode(str, kotlin.text.Charsets.UTF_8.name()) : str;
    }

    public static java.lang.String b(java.util.List list) {
        return c(list, true);
    }

    public static java.lang.String c(java.util.List list, boolean z9) {
        if (list == null) {
            return "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            com.beetalk.sdk.networking.c cVar = (com.beetalk.sdk.networking.c) it.next();
            sb.append(a(cVar.f13431a, z9));
            sb.append("=");
            sb.append(a(cVar.f13432b, z9));
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return sb.toString();
    }
}
