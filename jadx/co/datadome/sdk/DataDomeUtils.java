package co.datadome.sdk;

import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import java.util.List;

@Keep
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DataDomeUtils {
    DataDomeUtils() {
        throw new IllegalStateException("Utility class");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ValueCallback valueCallback, Boolean bool) {
        valueCallback.onReceiveValue(Boolean.TRUE);
    }

    @NonNull
    private static String cleanCookie(@NonNull String str) {
        String[] split = str.split("; ");
        StringBuilder sb = new StringBuilder();
        for (String str2 : split) {
            if (!str2.startsWith(o.DATADOME_COOKIE_PREFIX)) {
                sb.append("; ");
                sb.append(str2);
            }
        }
        return sb.toString();
    }

    @NonNull
    static String getCookieValueName(String str) {
        return str.split(";")[0];
    }

    @NonNull
    public static Boolean isNullOrEmpty(String str) {
        return str == null ? Boolean.TRUE : Boolean.valueOf(str.isEmpty());
    }

    @NonNull
    public static Boolean isValidCookie(String str) {
        if (str != null && str.startsWith(o.DATADOME_COOKIE_PREFIX)) {
            return Boolean.valueOf(!isNullOrEmpty(parseCookieValue(str)).booleanValue());
        }
        return Boolean.FALSE;
    }

    public static Boolean isValidParameter(String str) {
        return Boolean.valueOf((str == null || str.trim().isEmpty()) ? false : true);
    }

    @NonNull
    public static String mergeCookie(@NonNull String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + cleanCookie(str2);
    }

    @NonNull
    static String parseCookieValue(String str) {
        String[] split = str.split("=");
        return split.length > 1 ? split[1].contains(";") ? split[1].split(";")[0] : split[1] : "";
    }

    static void removeCookiesSequentially(final ValueCallback<Boolean> valueCallback) {
        CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: co.datadome.sdk.d
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                DataDomeUtils.a(valueCallback, (Boolean) obj);
            }
        });
    }

    private static void setCookieRecursively(final String str, final List<String> list, final int i5, final ValueCallback<Boolean> valueCallback) {
        if (i5 >= list.size()) {
            valueCallback.onReceiveValue(Boolean.TRUE);
            return;
        }
        String str2 = list.get(i5);
        if (TextUtils.isEmpty(str2)) {
            setCookieRecursively(str, list, i5 + 1, valueCallback);
        } else {
            CookieManager.getInstance().setCookie(str, str2, new ValueCallback() { // from class: co.datadome.sdk.e
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    DataDomeUtils.a(str, list, i5, valueCallback, (Boolean) obj);
                }
            });
        }
    }

    static void setCookiesSequentially(String str, List<String> list, ValueCallback<Boolean> valueCallback) {
        if (list == null || list.isEmpty()) {
            valueCallback.onReceiveValue(Boolean.FALSE);
        } else {
            setCookieRecursively(str, list, 0, valueCallback);
        }
    }

    @NonNull
    static String stringOrEmpty(Object obj) {
        return obj == null ? "" : obj instanceof String ? (String) obj : new Gson().toJson(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, List list, int i5, ValueCallback valueCallback, Boolean bool) {
        setCookieRecursively(str, list, i5 + 1, valueCallback);
    }
}
