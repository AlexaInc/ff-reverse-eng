package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class n {
    public static void a(java.lang.StringBuilder sb, java.util.HashMap hashMap) {
        sb.append("{");
        boolean z9 = true;
        for (java.lang.String str : hashMap.keySet()) {
            if (!z9) {
                sb.append(",");
            }
            java.lang.String str2 = (java.lang.String) hashMap.get(str);
            sb.append("\"");
            sb.append(str);
            sb.append("\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append("\"");
                sb.append(str2);
                sb.append("\"");
            }
            z9 = false;
        }
        sb.append("}");
    }
}
