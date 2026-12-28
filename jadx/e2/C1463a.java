package e2;

import android.util.Patterns;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s7.u;

/* renamed from: e2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1463a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1463a f18415a = new C1463a();

    /* renamed from: b, reason: collision with root package name */
    private static Map f18416b;

    /* renamed from: c, reason: collision with root package name */
    private static Map f18417c;

    /* renamed from: d, reason: collision with root package name */
    private static Map f18418d;

    /* renamed from: e, reason: collision with root package name */
    private static JSONObject f18419e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f18420f;

    private C1463a() {
    }

    public static final float[] a(JSONObject jSONObject, String str) {
        String lowerCase;
        JSONObject jSONObject2;
        String optString;
        JSONArray jSONArray;
        C1463a c1463a;
        JSONObject b5;
        Intrinsics.checkNotNullParameter(jSONObject, "viewHierarchy");
        Intrinsics.checkNotNullParameter(str, "appName");
        if (!f18420f) {
            return null;
        }
        float[] fArr = new float[30];
        for (int i5 = 0; i5 < 30; i5++) {
            fArr[i5] = 0.0f;
        }
        try {
            lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            jSONObject2 = new JSONObject(jSONObject.optJSONObject("view").toString());
            optString = jSONObject.optString("screenname");
            jSONArray = new JSONArray();
            c1463a = f18415a;
            c1463a.j(jSONObject2, jSONArray);
            c1463a.m(fArr, c1463a.i(jSONObject2));
            b5 = c1463a.b(jSONObject2);
        } catch (JSONException unused) {
        }
        if (b5 == null) {
            return null;
        }
        Intrinsics.c(optString);
        String jSONObject3 = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
        c1463a.m(fArr, c1463a.h(b5, jSONArray, optString, jSONObject3, lowerCase));
        return fArr;
    }

    private final JSONObject b(JSONObject jSONObject) {
        if (jSONObject.optBoolean("is_interacted")) {
            return jSONObject;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
        if (optJSONArray == null) {
            return null;
        }
        int length = optJSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            JSONObject jSONObject2 = optJSONArray.getJSONObject(i5);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            JSONObject b5 = b(jSONObject2);
            if (b5 != null) {
                return b5;
            }
        }
        return null;
    }

    public static final String c(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "buttonText");
        Intrinsics.checkNotNullParameter(str2, "activityName");
        Intrinsics.checkNotNullParameter(str3, "appName");
        String lowerCase = (str3 + " | " + str2 + ", " + str).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        return lowerCase;
    }

    public static final void d(File file) {
        try {
            f18419e = new JSONObject();
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            f18419e = new JSONObject(new String(bArr, Charsets.UTF_8));
            f18416b = F.l(new Pair[]{u.a("ENGLISH", "1"), u.a("GERMAN", "2"), u.a("SPANISH", "3"), u.a("JAPANESE", "4")});
            f18417c = F.l(new Pair[]{u.a("VIEW_CONTENT", "0"), u.a("SEARCH", "1"), u.a("ADD_TO_CART", "2"), u.a("ADD_TO_WISHLIST", "3"), u.a("INITIATE_CHECKOUT", "4"), u.a("ADD_PAYMENT_INFO", "5"), u.a("PURCHASE", "6"), u.a("LEAD", "7"), u.a("COMPLETE_REGISTRATION", "8")});
            f18418d = F.l(new Pair[]{u.a("BUTTON_TEXT", "1"), u.a("PAGE_TITLE", "2"), u.a("RESOLVED_DOCUMENT_LINK", "3"), u.a("BUTTON_ID", "4")});
            f18420f = true;
        } catch (Exception unused) {
        }
    }

    private final boolean e(JSONObject jSONObject) {
        return ((jSONObject.optInt("classtypebitmask") & 1) << 5) > 0;
    }

    public static final boolean f() {
        return f18420f;
    }

    private final boolean g(String[] strArr, String[] strArr2) {
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (StringsKt.P(str2, str, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final float[] h(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr = new float[30];
        int i5 = 0;
        while (true) {
            if (i5 >= 30) {
                break;
            }
            fArr[i5] = 0.0f;
            i5++;
        }
        int length = jSONArray.length();
        fArr[3] = length > 1 ? length - 1.0f : 0.0f;
        try {
            int length2 = jSONArray.length();
            for (int i6 = 0; i6 < length2; i6++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i6);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                if (e(jSONObject2)) {
                    fArr[9] = fArr[9] + 1.0f;
                }
            }
        } catch (JSONException unused) {
        }
        fArr[13] = -1.0f;
        fArr[14] = -1.0f;
        String str4 = str + "|" + str3;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        n(jSONObject, sb2, sb);
        String sb3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        String sb4 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
        fArr[15] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_TEXT", sb4) ? 1.0f : 0.0f;
        fArr[16] = l("ENGLISH", "COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        fArr[17] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_ID", sb3) ? 1.0f : 0.0f;
        fArr[18] = StringsKt.P(str2, "password", false, 2, (Object) null) ? 1.0f : 0.0f;
        fArr[19] = k("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? 1.0f : 0.0f;
        fArr[20] = k("(?i)(sign in)|login|signIn", str2) ? 1.0f : 0.0f;
        fArr[21] = k("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? 1.0f : 0.0f;
        fArr[22] = l("ENGLISH", "PURCHASE", "BUTTON_TEXT", sb4) ? 1.0f : 0.0f;
        fArr[24] = l("ENGLISH", "PURCHASE", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        fArr[25] = k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", sb4) ? 1.0f : 0.0f;
        fArr[27] = k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? 1.0f : 0.0f;
        fArr[28] = l("ENGLISH", "LEAD", "BUTTON_TEXT", sb4) ? 1.0f : 0.0f;
        fArr[29] = l("ENGLISH", "LEAD", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        return fArr;
    }

    private final float[] i(JSONObject jSONObject) {
        float[] fArr = new float[30];
        for (int i5 = 0; i5 < 30; i5++) {
            fArr[i5] = 0.0f;
        }
        String optString = jSONObject.optString("text");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String lowerCase = optString.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        String optString2 = jSONObject.optString("hint");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        String lowerCase2 = optString2.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase()");
        String optString3 = jSONObject.optString("classname");
        Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
        String lowerCase3 = optString3.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase()");
        int optInt = jSONObject.optInt("inputtype", -1);
        String[] strArr = {lowerCase, lowerCase2};
        if (g(new String[]{"$", "amount", "price", "total"}, strArr)) {
            fArr[0] = fArr[0] + 1.0f;
        }
        if (g(new String[]{"password", "pwd"}, strArr)) {
            fArr[1] = fArr[1] + 1.0f;
        }
        if (g(new String[]{"tel", "phone"}, strArr)) {
            fArr[2] = fArr[2] + 1.0f;
        }
        if (g(new String[]{"search"}, strArr)) {
            fArr[4] = fArr[4] + 1.0f;
        }
        if (optInt >= 0) {
            fArr[5] = fArr[5] + 1.0f;
        }
        if (optInt == 2 || optInt == 3) {
            fArr[6] = fArr[6] + 1.0f;
        }
        if (optInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
            fArr[7] = fArr[7] + 1.0f;
        }
        if (StringsKt.P(lowerCase3, "checkbox", false, 2, (Object) null)) {
            fArr[8] = fArr[8] + 1.0f;
        }
        if (g(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
            fArr[10] = fArr[10] + 1.0f;
        }
        if (StringsKt.P(lowerCase3, "radio", false, 2, (Object) null) && StringsKt.P(lowerCase3, "button", false, 2, (Object) null)) {
            fArr[12] = fArr[12] + 1.0f;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
            int length = optJSONArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i6);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                m(fArr, i(jSONObject2));
            }
        } catch (JSONException unused) {
        }
        return fArr;
    }

    private final boolean j(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z5;
        boolean z6;
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
            int length = optJSONArray.length();
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    z5 = false;
                    z6 = false;
                    break;
                }
                if (optJSONArray.getJSONObject(i5).optBoolean("is_interacted")) {
                    z5 = true;
                    z6 = true;
                    break;
                }
                i5++;
            }
            JSONArray jSONArray2 = new JSONArray();
            if (z5) {
                int length2 = optJSONArray.length();
                for (int i6 = 0; i6 < length2; i6++) {
                    jSONArray.put(optJSONArray.getJSONObject(i6));
                }
                return z6;
            }
            int length3 = optJSONArray.length();
            for (int i7 = 0; i7 < length3; i7++) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i7);
                Intrinsics.c(jSONObject2);
                if (j(jSONObject2, jSONArray)) {
                    jSONArray2.put(jSONObject2);
                    z6 = true;
                }
            }
            jSONObject.put("childviews", jSONArray2);
            return z6;
        } catch (JSONException unused) {
            return false;
        }
    }

    private final boolean k(String str, String str2) {
        return Pattern.compile(str).matcher(str2).find();
    }

    private final boolean l(String str, String str2, String str3, String str4) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject jSONObject = f18419e;
        String str5 = null;
        Map map = null;
        str5 = null;
        str5 = null;
        str5 = null;
        str5 = null;
        if (jSONObject == null) {
            Intrinsics.q("rules");
            jSONObject = null;
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
        if (optJSONObject3 != null) {
            Map map2 = f18416b;
            if (map2 == null) {
                Intrinsics.q("languageInfo");
                map2 = null;
            }
            JSONObject optJSONObject4 = optJSONObject3.optJSONObject((String) map2.get(str));
            if (optJSONObject4 != null && (optJSONObject = optJSONObject4.optJSONObject("rulesForEvent")) != null) {
                Map map3 = f18417c;
                if (map3 == null) {
                    Intrinsics.q("eventInfo");
                    map3 = null;
                }
                JSONObject optJSONObject5 = optJSONObject.optJSONObject((String) map3.get(str2));
                if (optJSONObject5 != null && (optJSONObject2 = optJSONObject5.optJSONObject("positiveRules")) != null) {
                    Map map4 = f18418d;
                    if (map4 == null) {
                        Intrinsics.q("textTypeInfo");
                    } else {
                        map = map4;
                    }
                    str5 = optJSONObject2.optString((String) map.get(str3));
                }
            }
        }
        if (str5 == null) {
            return false;
        }
        return k(str5, str4);
    }

    private final void m(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            fArr[i5] = fArr[i5] + fArr2[i5];
        }
    }

    private final void n(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        String optString = jSONObject.optString("text", "");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        String lowerCase = optString.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        String optString2 = jSONObject.optString("hint", "");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        String lowerCase2 = optString2.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase()");
        if (lowerCase.length() > 0) {
            sb.append(lowerCase);
            sb.append(" ");
        }
        if (lowerCase2.length() > 0) {
            sb2.append(lowerCase2);
            sb2.append(" ");
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
        if (optJSONArray == null) {
            return;
        }
        int length = optJSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            try {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i5);
                Intrinsics.c(jSONObject2);
                n(jSONObject2, sb, sb2);
            } catch (JSONException unused) {
            }
        }
    }
}
