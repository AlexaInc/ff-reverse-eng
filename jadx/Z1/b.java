package Z1;

import android.os.Build;
import android.os.Bundle;
import com.facebook.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2235w;
import n2.W;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    private static boolean f3660b;

    /* renamed from: c, reason: collision with root package name */
    private static JSONArray f3661c;

    /* renamed from: a, reason: collision with root package name */
    public static final b f3659a = new b();

    /* renamed from: d, reason: collision with root package name */
    private static String[] f3662d = {"event", "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    private b() {
    }

    public static final void a() {
        f3659a.g();
        if (f3661c != null) {
            f3660b = true;
        }
    }

    public static final void b(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "params");
        Intrinsics.checkNotNullParameter(str, "event");
        bundle.putString("event", str);
        W w5 = W.f22449a;
        Locale I5 = w5.I();
        String language = I5 != null ? I5.getLanguage() : null;
        if (language == null) {
            language = "";
        }
        Locale I6 = w5.I();
        String country = I6 != null ? I6.getCountry() : null;
        if (country == null) {
            country = "";
        }
        bundle.putString("_locale", language + "_" + country);
        String Q5 = w5.Q();
        if (Q5 == null) {
            Q5 = "";
        }
        bundle.putString("_appVersion", Q5);
        bundle.putString("_deviceOS", "ANDROID");
        bundle.putString("_platform", "mobile");
        String str2 = Build.MODEL;
        if (str2 == null) {
            str2 = "";
        }
        bundle.putString("_deviceModel", str2);
        bundle.putString("_nativeAppID", e.m());
        String Q6 = w5.Q();
        bundle.putString("_nativeAppShortVersion", Q6 != null ? Q6 : "");
        bundle.putString("_timezone", w5.D());
        bundle.putString("_carrier", w5.y());
        bundle.putString("_deviceOSTypeName", "ANDROID");
        bundle.putString("_deviceOSVersion", Build.VERSION.RELEASE);
        bundle.putLong("_remainingDiskGB", w5.w());
    }

    public static final String c(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "logic");
        Iterator<String> keys = jSONObject.keys();
        if (keys.hasNext()) {
            return keys.next();
        }
        return null;
    }

    public static final String d(Bundle bundle) {
        String optString;
        JSONArray jSONArray = f3661c;
        if (jSONArray == null) {
            return "[]";
        }
        if (jSONArray != null && jSONArray.length() == 0) {
            return "[]";
        }
        JSONArray jSONArray2 = f3661c;
        Intrinsics.d(jSONArray2, "null cannot be cast to non-null type org.json.JSONArray");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray2.length();
        for (int i5 = 0; i5 < length; i5++) {
            String optString2 = jSONArray2.optString(i5);
            if (optString2 != null) {
                JSONObject jSONObject = new JSONObject(optString2);
                long optLong = jSONObject.optLong("id");
                if (optLong != 0 && (optString = jSONObject.optString("rule")) != null && f(optString, bundle)) {
                    arrayList.add(Long.valueOf(optLong));
                }
            }
        }
        String jSONArray3 = new JSONArray((Collection) arrayList).toString();
        Intrinsics.checkNotNullExpressionValue(jSONArray3, "toString(...)");
        return jSONArray3;
    }

    public static final ArrayList e(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            arrayList.add(jSONArray.get(i5).toString());
        }
        return arrayList;
    }

    public static final boolean f(String str, Bundle bundle) {
        JSONObject jSONObject;
        String c5;
        if (str == null || bundle == null || (c5 = c((jSONObject = new JSONObject(str)))) == null) {
            return false;
        }
        Object obj = jSONObject.get(c5);
        int hashCode = c5.hashCode();
        if (hashCode != 3555) {
            if (hashCode != 96727) {
                if (hashCode == 109267 && c5.equals("not")) {
                    return !f(obj.toString(), bundle);
                }
            } else if (c5.equals("and")) {
                JSONArray jSONArray = (JSONArray) obj;
                if (jSONArray == null) {
                    return false;
                }
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    if (!f(jSONArray.get(i5).toString(), bundle)) {
                        return false;
                    }
                }
                return true;
            }
        } else if (c5.equals("or")) {
            JSONArray jSONArray2 = (JSONArray) obj;
            if (jSONArray2 == null) {
                return false;
            }
            int length2 = jSONArray2.length();
            for (int i6 = 0; i6 < length2; i6++) {
                if (f(jSONArray2.get(i6).toString(), bundle)) {
                    return true;
                }
            }
            return false;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 == null) {
            return false;
        }
        return j(c5, jSONObject2, bundle);
    }

    private final void g() {
        C2235w o5 = C2200A.o(e.m(), false);
        if (o5 == null) {
            return;
        }
        f3661c = o5.g();
    }

    public static final void h(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "event");
        if (!f3660b || bundle == null) {
            return;
        }
        try {
            b(bundle, str);
            bundle.putString("_audiencePropertyIds", d(bundle));
            bundle.putString("cs_maca", "1");
            i(bundle);
        } catch (Exception unused) {
        }
    }

    public static final void i(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "params");
        for (String str : f3662d) {
            bundle.remove(str);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x030f, code lost:
    
        return r8.contains(r6.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0142, code lost:
    
        if (r0.equals("gt") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01ca, code lost:
    
        if (java.lang.Double.parseDouble(r6.toString()) <= java.lang.Double.parseDouble(r2)) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01cc, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01cd, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x014c, code lost:
    
        if (r0.equals("ge") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0156, code lost:
    
        if (r0.equals("eq") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01e0, code lost:
    
        return kotlin.jvm.internal.Intrinsics.a(r6.toString(), r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0160, code lost:
    
        if (r0.equals(">=") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x017c, code lost:
    
        if (r0.equals("==") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0186, code lost:
    
        if (r0.equals("<=") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01a2, code lost:
    
        if (r0.equals("!=") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01b8, code lost:
    
        if (r0.equals(">") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d4, code lost:
    
        if (r0.equals("=") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01e7, code lost:
    
        if (r0.equals("<") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0203, code lost:
    
        if (r0.equals("i_str_not_in") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0242, code lost:
    
        if (r0.equals("i_is_any") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ba, code lost:
    
        if (r0.equals("is_not_any") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02ef, code lost:
    
        if (r8 != null) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02f1, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02fa, code lost:
    
        return r8.contains(r6.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02ec, code lost:
    
        if (r0.equals("not_in") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0301, code lost:
    
        if (r0.equals("is_any") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        if (r6 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
    
        if (r0.equals("i_is_not_any") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0207, code lost:
    
        if (r8 != null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0209, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x020e, code lost:
    
        if (r8.isEmpty() == false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0210, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0211, code lost:
    
        r7 = r8.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0216, code lost:
    
        if (r9 >= r7) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0218, code lost:
    
        r0 = r8.get(r9);
        r9 = r9 + 1;
        r2 = java.util.Locale.ROOT;
        r0 = ((java.lang.String) r0).toLowerCase(r2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        r2 = r6.toString().toLowerCase(r2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0238, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r0, r2) == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x023a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x023b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cf, code lost:
    
        if (r0.equals("i_str_in") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0246, code lost:
    
        if (r8 != null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0248, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x024d, code lost:
    
        if (r8.isEmpty() == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x024f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0250, code lost:
    
        r7 = r8.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0255, code lost:
    
        if (r9 >= r7) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0257, code lost:
    
        r0 = r8.get(r9);
        r9 = r9 + 1;
        r2 = java.util.Locale.ROOT;
        r0 = ((java.lang.String) r0).toLowerCase(r2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        r2 = r6.toString().toLowerCase(r2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0277, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r0, r2) == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0279, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x027a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fc, code lost:
    
        if (r0.equals("neq") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01ae, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r6.toString(), r2) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b0, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b1, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0106, code lost:
    
        if (r0.equals("lte") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0198, code lost:
    
        if (java.lang.Double.parseDouble(r6.toString()) > java.lang.Double.parseDouble(r2)) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x019a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x019b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0110, code lost:
    
        if (r0.equals("gte") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0172, code lost:
    
        if (java.lang.Double.parseDouble(r6.toString()) < java.lang.Double.parseDouble(r2)) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0174, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0175, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x011a, code lost:
    
        if (r0.equals("ne") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0124, code lost:
    
        if (r0.equals("lt") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01f9, code lost:
    
        if (java.lang.Double.parseDouble(r6.toString()) >= java.lang.Double.parseDouble(r2)) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01fb, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01fc, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x012e, code lost:
    
        if (r0.equals("le") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0138, code lost:
    
        if (r0.equals("in") == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0304, code lost:
    
        if (r8 != null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0306, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean j(java.lang.String r7, org.json.JSONObject r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z1.b.j(java.lang.String, org.json.JSONObject, android.os.Bundle):boolean");
    }
}
