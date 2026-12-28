package e2;

/* renamed from: e2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1924a {

    /* renamed from: a, reason: collision with root package name */
    public static final e2.C1924a f23460a = new e2.C1924a();

    /* renamed from: b, reason: collision with root package name */
    private static java.util.Map f23461b;

    /* renamed from: c, reason: collision with root package name */
    private static java.util.Map f23462c;

    /* renamed from: d, reason: collision with root package name */
    private static java.util.Map f23463d;

    /* renamed from: e, reason: collision with root package name */
    private static org.json.JSONObject f23464e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f23465f;

    private C1924a() {
    }

    public static final float[] a(org.json.JSONObject viewHierarchy, java.lang.String appName) {
        java.lang.String lowerCase;
        org.json.JSONObject jSONObject;
        java.lang.String optString;
        org.json.JSONArray jSONArray;
        e2.C1924a c1924a;
        org.json.JSONObject b9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(viewHierarchy, "viewHierarchy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appName, "appName");
        if (!f23465f) {
            return null;
        }
        float[] fArr = new float[30];
        for (int i9 = 0; i9 < 30; i9++) {
            fArr[i9] = 0.0f;
        }
        try {
            lowerCase = appName.toLowerCase();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            jSONObject = new org.json.JSONObject(viewHierarchy.optJSONObject("view").toString());
            optString = viewHierarchy.optString("screenname");
            jSONArray = new org.json.JSONArray();
            c1924a = f23460a;
            c1924a.j(jSONObject, jSONArray);
            c1924a.m(fArr, c1924a.i(jSONObject));
            b9 = c1924a.b(jSONObject);
        } catch (org.json.JSONException unused) {
        }
        if (b9 == null) {
            return null;
        }
        kotlin.jvm.internal.Intrinsics.c(optString);
        java.lang.String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        c1924a.m(fArr, c1924a.h(b9, jSONArray, optString, jSONObject2, lowerCase));
        return fArr;
    }

    private final org.json.JSONObject b(org.json.JSONObject jSONObject) {
        if (jSONObject.optBoolean("is_interacted")) {
            return jSONObject;
        }
        org.json.JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
        if (optJSONArray == null) {
            return null;
        }
        int length = optJSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            org.json.JSONObject jSONObject2 = optJSONArray.getJSONObject(i9);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            org.json.JSONObject b9 = b(jSONObject2);
            if (b9 != null) {
                return b9;
            }
        }
        return null;
    }

    public static final java.lang.String c(java.lang.String buttonText, java.lang.String activityName, java.lang.String appName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activityName, "activityName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appName, "appName");
        java.lang.String lowerCase = (appName + " | " + activityName + ", " + buttonText).toLowerCase();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        return lowerCase;
    }

    public static final void d(java.io.File file) {
        try {
            f23464e = new org.json.JSONObject();
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            f23464e = new org.json.JSONObject(new java.lang.String(bArr, kotlin.text.Charsets.UTF_8));
            f23461b = kotlin.collections.F.l(s7.AbstractC3248u.a("ENGLISH", "1"), s7.AbstractC3248u.a("GERMAN", "2"), s7.AbstractC3248u.a("SPANISH", "3"), s7.AbstractC3248u.a("JAPANESE", "4"));
            f23462c = kotlin.collections.F.l(s7.AbstractC3248u.a("VIEW_CONTENT", "0"), s7.AbstractC3248u.a("SEARCH", "1"), s7.AbstractC3248u.a("ADD_TO_CART", "2"), s7.AbstractC3248u.a("ADD_TO_WISHLIST", "3"), s7.AbstractC3248u.a("INITIATE_CHECKOUT", "4"), s7.AbstractC3248u.a("ADD_PAYMENT_INFO", "5"), s7.AbstractC3248u.a("PURCHASE", "6"), s7.AbstractC3248u.a("LEAD", "7"), s7.AbstractC3248u.a("COMPLETE_REGISTRATION", "8"));
            f23463d = kotlin.collections.F.l(s7.AbstractC3248u.a("BUTTON_TEXT", "1"), s7.AbstractC3248u.a("PAGE_TITLE", "2"), s7.AbstractC3248u.a("RESOLVED_DOCUMENT_LINK", "3"), s7.AbstractC3248u.a("BUTTON_ID", "4"));
            f23465f = true;
        } catch (java.lang.Exception unused) {
        }
    }

    private final boolean e(org.json.JSONObject jSONObject) {
        return ((jSONObject.optInt("classtypebitmask") & 1) << 5) > 0;
    }

    public static final boolean f() {
        return f23465f;
    }

    private final boolean g(java.lang.String[] strArr, java.lang.String[] strArr2) {
        for (java.lang.String str : strArr) {
            for (java.lang.String str2 : strArr2) {
                if (kotlin.text.StringsKt.P(str2, str, false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final float[] h(org.json.JSONObject jSONObject, org.json.JSONArray jSONArray, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        float[] fArr = new float[30];
        int i9 = 0;
        while (true) {
            if (i9 >= 30) {
                break;
            }
            fArr[i9] = 0.0f;
            i9++;
        }
        int length = jSONArray.length();
        fArr[3] = length > 1 ? length - 1.0f : 0.0f;
        try {
            int length2 = jSONArray.length();
            for (int i10 = 0; i10 < length2; i10++) {
                org.json.JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                if (e(jSONObject2)) {
                    fArr[9] = fArr[9] + 1.0f;
                }
            }
        } catch (org.json.JSONException unused) {
        }
        fArr[13] = -1.0f;
        fArr[14] = -1.0f;
        java.lang.String str4 = str + "|" + str3;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        n(jSONObject, sb2, sb);
        java.lang.String sb3 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        java.lang.String sb4 = sb2.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
        fArr[15] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_TEXT", sb4) ? 1.0f : 0.0f;
        fArr[16] = l("ENGLISH", "COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        fArr[17] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_ID", sb3) ? 1.0f : 0.0f;
        fArr[18] = kotlin.text.StringsKt.P(str2, "password", false, 2, null) ? 1.0f : 0.0f;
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

    private final float[] i(org.json.JSONObject jSONObject) {
        float[] fArr = new float[30];
        for (int i9 = 0; i9 < 30; i9++) {
            fArr[i9] = 0.0f;
        }
        java.lang.String optString = jSONObject.optString("text");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        java.lang.String lowerCase = optString.toLowerCase();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        java.lang.String optString2 = jSONObject.optString("hint");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        java.lang.String lowerCase2 = optString2.toLowerCase();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase()");
        java.lang.String optString3 = jSONObject.optString("classname");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
        java.lang.String lowerCase3 = optString3.toLowerCase();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase()");
        int optInt = jSONObject.optInt("inputtype", -1);
        java.lang.String[] strArr = {lowerCase, lowerCase2};
        if (g(new java.lang.String[]{"$", "amount", "price", "total"}, strArr)) {
            fArr[0] = fArr[0] + 1.0f;
        }
        if (g(new java.lang.String[]{"password", "pwd"}, strArr)) {
            fArr[1] = fArr[1] + 1.0f;
        }
        if (g(new java.lang.String[]{"tel", "phone"}, strArr)) {
            fArr[2] = fArr[2] + 1.0f;
        }
        if (g(new java.lang.String[]{"search"}, strArr)) {
            fArr[4] = fArr[4] + 1.0f;
        }
        if (optInt >= 0) {
            fArr[5] = fArr[5] + 1.0f;
        }
        if (optInt == 2 || optInt == 3) {
            fArr[6] = fArr[6] + 1.0f;
        }
        if (optInt == 32 || android.util.Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
            fArr[7] = fArr[7] + 1.0f;
        }
        if (kotlin.text.StringsKt.P(lowerCase3, "checkbox", false, 2, null)) {
            fArr[8] = fArr[8] + 1.0f;
        }
        if (g(new java.lang.String[]{"complete", "confirm", "done", "submit"}, new java.lang.String[]{lowerCase})) {
            fArr[10] = fArr[10] + 1.0f;
        }
        if (kotlin.text.StringsKt.P(lowerCase3, "radio", false, 2, null) && kotlin.text.StringsKt.P(lowerCase3, "button", false, 2, null)) {
            fArr[12] = fArr[12] + 1.0f;
        }
        try {
            org.json.JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
            int length = optJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                org.json.JSONObject jSONObject2 = optJSONArray.getJSONObject(i10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                m(fArr, i(jSONObject2));
            }
        } catch (org.json.JSONException unused) {
        }
        return fArr;
    }

    private final boolean j(org.json.JSONObject jSONObject, org.json.JSONArray jSONArray) {
        boolean z9;
        boolean z10;
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            org.json.JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
            int length = optJSONArray.length();
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    z9 = false;
                    z10 = false;
                    break;
                }
                if (optJSONArray.getJSONObject(i9).optBoolean("is_interacted")) {
                    z9 = true;
                    z10 = true;
                    break;
                }
                i9++;
            }
            org.json.JSONArray jSONArray2 = new org.json.JSONArray();
            if (z9) {
                int length2 = optJSONArray.length();
                for (int i10 = 0; i10 < length2; i10++) {
                    jSONArray.put(optJSONArray.getJSONObject(i10));
                }
                return z10;
            }
            int length3 = optJSONArray.length();
            for (int i11 = 0; i11 < length3; i11++) {
                org.json.JSONObject jSONObject2 = optJSONArray.getJSONObject(i11);
                kotlin.jvm.internal.Intrinsics.c(jSONObject2);
                if (j(jSONObject2, jSONArray)) {
                    jSONArray2.put(jSONObject2);
                    z10 = true;
                }
            }
            jSONObject.put("childviews", jSONArray2);
            return z10;
        } catch (org.json.JSONException unused) {
            return false;
        }
    }

    private final boolean k(java.lang.String str, java.lang.String str2) {
        return java.util.regex.Pattern.compile(str).matcher(str2).find();
    }

    private final boolean l(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        org.json.JSONObject optJSONObject;
        org.json.JSONObject optJSONObject2;
        org.json.JSONObject jSONObject = f23464e;
        java.lang.String str5 = null;
        java.util.Map map = null;
        str5 = null;
        str5 = null;
        str5 = null;
        str5 = null;
        if (jSONObject == null) {
            kotlin.jvm.internal.Intrinsics.q("rules");
            jSONObject = null;
        }
        org.json.JSONObject optJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
        if (optJSONObject3 != null) {
            java.util.Map map2 = f23461b;
            if (map2 == null) {
                kotlin.jvm.internal.Intrinsics.q("languageInfo");
                map2 = null;
            }
            org.json.JSONObject optJSONObject4 = optJSONObject3.optJSONObject((java.lang.String) map2.get(str));
            if (optJSONObject4 != null && (optJSONObject = optJSONObject4.optJSONObject("rulesForEvent")) != null) {
                java.util.Map map3 = f23462c;
                if (map3 == null) {
                    kotlin.jvm.internal.Intrinsics.q("eventInfo");
                    map3 = null;
                }
                org.json.JSONObject optJSONObject5 = optJSONObject.optJSONObject((java.lang.String) map3.get(str2));
                if (optJSONObject5 != null && (optJSONObject2 = optJSONObject5.optJSONObject("positiveRules")) != null) {
                    java.util.Map map4 = f23463d;
                    if (map4 == null) {
                        kotlin.jvm.internal.Intrinsics.q("textTypeInfo");
                    } else {
                        map = map4;
                    }
                    str5 = optJSONObject2.optString((java.lang.String) map.get(str3));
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
        for (int i9 = 0; i9 < length; i9++) {
            fArr[i9] = fArr[i9] + fArr2[i9];
        }
    }

    private final void n(org.json.JSONObject jSONObject, java.lang.StringBuilder sb, java.lang.StringBuilder sb2) {
        java.lang.String optString = jSONObject.optString("text", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        java.lang.String lowerCase = optString.toLowerCase();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        java.lang.String optString2 = jSONObject.optString("hint", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        java.lang.String lowerCase2 = optString2.toLowerCase();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase()");
        if (lowerCase.length() > 0) {
            sb.append(lowerCase);
            sb.append(" ");
        }
        if (lowerCase2.length() > 0) {
            sb2.append(lowerCase2);
            sb2.append(" ");
        }
        org.json.JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
        if (optJSONArray == null) {
            return;
        }
        int length = optJSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            try {
                org.json.JSONObject jSONObject2 = optJSONArray.getJSONObject(i9);
                kotlin.jvm.internal.Intrinsics.c(jSONObject2);
                n(jSONObject2, sb, sb2);
            } catch (org.json.JSONException unused) {
            }
        }
    }
}
