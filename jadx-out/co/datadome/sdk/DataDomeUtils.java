package co.datadome.sdk;

@androidx.annotation.Keep
/* loaded from: /home/user/ff_apk/classes.dex */
public class DataDomeUtils {
    DataDomeUtils() {
        throw new java.lang.IllegalStateException("Utility class");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(android.webkit.ValueCallback valueCallback, java.lang.Boolean bool) {
        valueCallback.onReceiveValue(java.lang.Boolean.TRUE);
    }

    @androidx.annotation.NonNull
    private static java.lang.String cleanCookie(@androidx.annotation.NonNull java.lang.String str) {
        java.lang.String[] split = str.split("; ");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.lang.String str2 : split) {
            if (!str2.startsWith(co.datadome.sdk.o.DATADOME_COOKIE_PREFIX)) {
                sb.append("; ");
                sb.append(str2);
            }
        }
        return sb.toString();
    }

    @androidx.annotation.NonNull
    static java.lang.String getCookieValueName(java.lang.String str) {
        return str.split(";")[0];
    }

    @androidx.annotation.NonNull
    public static java.lang.Boolean isNullOrEmpty(java.lang.String str) {
        return str == null ? java.lang.Boolean.TRUE : java.lang.Boolean.valueOf(str.isEmpty());
    }

    @androidx.annotation.NonNull
    public static java.lang.Boolean isValidCookie(java.lang.String str) {
        if (str != null && str.startsWith(co.datadome.sdk.o.DATADOME_COOKIE_PREFIX)) {
            return java.lang.Boolean.valueOf(!isNullOrEmpty(parseCookieValue(str)).booleanValue());
        }
        return java.lang.Boolean.FALSE;
    }

    public static java.lang.Boolean isValidParameter(java.lang.String str) {
        return java.lang.Boolean.valueOf((str == null || str.trim().isEmpty()) ? false : true);
    }

    @androidx.annotation.NonNull
    public static java.lang.String mergeCookie(@androidx.annotation.NonNull java.lang.String str, java.lang.String str2) {
        if (str2 == null) {
            return str;
        }
        return str + cleanCookie(str2);
    }

    @androidx.annotation.NonNull
    static java.lang.String parseCookieValue(java.lang.String str) {
        java.lang.String[] split = str.split("=");
        return split.length > 1 ? split[1].contains(";") ? split[1].split(";")[0] : split[1] : "";
    }

    static void removeCookiesSequentially(final android.webkit.ValueCallback<java.lang.Boolean> valueCallback) {
        android.webkit.CookieManager.getInstance().removeAllCookies(new android.webkit.ValueCallback() { // from class: co.datadome.sdk.d
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(java.lang.Object obj) {
                co.datadome.sdk.DataDomeUtils.a(valueCallback, (java.lang.Boolean) obj);
            }
        });
    }

    private static void setCookieRecursively(final java.lang.String str, final java.util.List<java.lang.String> list, final int i9, final android.webkit.ValueCallback<java.lang.Boolean> valueCallback) {
        if (i9 >= list.size()) {
            valueCallback.onReceiveValue(java.lang.Boolean.TRUE);
            return;
        }
        java.lang.String str2 = list.get(i9);
        if (android.text.TextUtils.isEmpty(str2)) {
            setCookieRecursively(str, list, i9 + 1, valueCallback);
        } else {
            android.webkit.CookieManager.getInstance().setCookie(str, str2, new android.webkit.ValueCallback() { // from class: co.datadome.sdk.e
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(java.lang.Object obj) {
                    co.datadome.sdk.DataDomeUtils.a(str, list, i9, valueCallback, (java.lang.Boolean) obj);
                }
            });
        }
    }

    static void setCookiesSequentially(java.lang.String str, java.util.List<java.lang.String> list, android.webkit.ValueCallback<java.lang.Boolean> valueCallback) {
        if (list == null || list.isEmpty()) {
            valueCallback.onReceiveValue(java.lang.Boolean.FALSE);
        } else {
            setCookieRecursively(str, list, 0, valueCallback);
        }
    }

    @androidx.annotation.NonNull
    static java.lang.String stringOrEmpty(java.lang.Object obj) {
        return obj == null ? "" : obj instanceof java.lang.String ? (java.lang.String) obj : new com.google.gson.Gson().toJson(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(java.lang.String str, java.util.List list, int i9, android.webkit.ValueCallback valueCallback, java.lang.Boolean bool) {
        setCookieRecursively(str, list, i9 + 1, valueCallback);
    }
}
