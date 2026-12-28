package y6;

/* renamed from: y6.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3487f {
    public static android.net.Uri.Builder a(android.net.Uri.Builder builder, java.util.Map map) {
        for (java.util.Map.Entry entry : map.entrySet()) {
            builder.appendQueryParameter((java.lang.String) entry.getKey(), (java.lang.String) entry.getValue());
        }
        return builder;
    }

    public static android.net.Uri b(android.net.Uri uri, java.util.Map map) {
        return a(f(uri, new java.lang.String[0]), map).build();
    }

    public static android.net.Uri c(java.lang.String str, java.util.Map map) {
        return b(android.net.Uri.parse(str), map);
    }

    public static java.util.Map d(java.lang.String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new java.lang.IllegalArgumentException("Odd number of key and Value");
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (int i9 = 0; i9 < strArr.length; i9 += 2) {
            linkedHashMap.put(strArr[i9], strArr[i9 + 1]);
        }
        return linkedHashMap;
    }

    public static android.net.Uri e(android.net.Uri uri, java.lang.String... strArr) {
        return f(uri, strArr).build();
    }

    public static android.net.Uri.Builder f(android.net.Uri uri, java.lang.String... strArr) {
        android.net.Uri.Builder buildUpon = uri.buildUpon();
        for (java.lang.String str : strArr) {
            buildUpon.appendEncodedPath(str);
        }
        return buildUpon;
    }
}
