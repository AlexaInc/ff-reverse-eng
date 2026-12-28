package C6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class c {
    public static java.util.TreeMap a(java.lang.String str, boolean z9) {
        java.util.TreeMap treeMap = new java.util.TreeMap();
        if (str != null) {
            for (java.lang.String str2 : str.split("&")) {
                java.lang.String[] split = str2.split("=");
                if (split.length == 2) {
                    if (z9) {
                        treeMap.put(d(split[0]), d(split[1]));
                    } else {
                        treeMap.put(split[0], split[1]);
                    }
                } else if (!android.text.TextUtils.isEmpty(split[0])) {
                    if (z9) {
                        treeMap.put(d(split[0]), "");
                    } else {
                        treeMap.put(split[0], "");
                    }
                }
            }
        }
        return treeMap;
    }

    public static java.util.TreeMap b(java.net.URI uri, boolean z9) {
        return a(uri.getRawQuery(), z9);
    }

    public static java.lang.String c(java.lang.String str) {
        int i9;
        if (str == null) {
            return "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String e9 = e(str);
        int length = e9.length();
        int i10 = 0;
        while (i10 < length) {
            char charAt = e9.charAt(i10);
            if (charAt == '*') {
                sb.append("%2A");
            } else if (charAt == '+') {
                sb.append("%20");
            } else if (charAt == '%' && (i9 = i10 + 2) < length && e9.charAt(i10 + 1) == '7' && e9.charAt(i9) == 'E') {
                sb.append('~');
                i10 = i9;
            } else {
                sb.append(charAt);
            }
            i10++;
        }
        return sb.toString();
    }

    public static java.lang.String d(java.lang.String str) {
        if (str == null) {
            return "";
        }
        try {
            return java.net.URLDecoder.decode(str, "UTF8");
        } catch (java.io.UnsupportedEncodingException e9) {
            throw new java.lang.RuntimeException(e9.getMessage(), e9);
        }
    }

    public static java.lang.String e(java.lang.String str) {
        if (str == null) {
            return "";
        }
        try {
            return java.net.URLEncoder.encode(str, "UTF8");
        } catch (java.io.UnsupportedEncodingException e9) {
            throw new java.lang.RuntimeException(e9.getMessage(), e9);
        }
    }
}
