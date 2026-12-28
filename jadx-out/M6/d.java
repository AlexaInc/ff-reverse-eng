package M6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final M6.d f2636a = new M6.d();

    private d() {
    }

    private final java.util.Set a(org.json.JSONObject jSONObject) {
        java.util.HashSet hashSet = new java.util.HashSet();
        org.json.JSONArray jSONArray = jSONObject.getJSONArray("execute_errors");
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            hashSet.add(java.lang.Integer.valueOf(jSONArray.getJSONObject(i9).getInt("error_code")));
        }
        return hashSet;
    }

    private final K6.f d(org.json.JSONArray jSONArray, java.lang.String str, int[] iArr) {
        int i9;
        try {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            int length = jSONArray.length();
            while (i9 < length) {
                org.json.JSONObject jSONObject = jSONArray.getJSONObject(i9);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject, "errorsJson.getJSONObject(i)");
                K6.f g9 = g(this, jSONObject, null, null, 6, null);
                if (!(g9 instanceof K6.g)) {
                    return g9;
                }
                int j9 = ((K6.g) g9).j();
                if (j9 == 1 || j9 == 14 || j9 == 17 || j9 == 3610 || j9 == 4 || j9 == 5 || j9 == 6 || j9 == 9 || j9 == 10 || j9 == 24 || j9 == 25) {
                    return g9;
                }
                i9 = (iArr != null && kotlin.collections.AbstractC2701j.v(iArr, ((K6.g) g9).j())) ? i9 + 1 : 0;
                arrayList.add(g9);
            }
            return new K6.g(Integer.MIN_VALUE, str, false, "", null, arrayList, null, null, 0, null, 960, null);
        } catch (org.json.JSONException e9) {
            return new K6.h(e9);
        }
    }

    public static /* synthetic */ K6.f g(M6.d dVar, org.json.JSONObject jSONObject, java.lang.String str, java.lang.String str2, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            str = null;
        }
        if ((i9 & 4) != 0) {
            str2 = null;
        }
        return dVar.f(jSONObject, str, str2);
    }

    private final android.os.Bundle h(android.os.Bundle bundle, org.json.JSONObject jSONObject) {
        bundle.putString("captcha_sid", jSONObject.getString("captcha_sid"));
        bundle.putString("captcha_img", jSONObject.getString("captcha_img"));
        bundle.putInt("captcha_height", jSONObject.optInt("captcha_height"));
        bundle.putInt("captcha_width", jSONObject.optInt("captcha_width"));
        bundle.putDouble("captcha_ratio", jSONObject.optDouble("captcha_ratio"));
        if (jSONObject.has("captcha_attempt")) {
            bundle.putInt("captcha_attempt", jSONObject.optInt("captcha_attempt", -1));
        }
        if (jSONObject.has("captcha_ts")) {
            bundle.putDouble("captcha_ts", jSONObject.optDouble("captcha_ts", -1.0d));
        }
        if (jSONObject.has("is_refresh_enabled")) {
            bundle.putBoolean("is_refresh_enabled", jSONObject.optBoolean("is_refresh_enabled", false));
        }
        return bundle;
    }

    public final boolean b(org.json.JSONObject response, int[] iArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
        if (!response.has("execute_errors")) {
            return false;
        }
        if (iArr == null) {
            return true;
        }
        java.util.Set a9 = a(response);
        for (int i9 : iArr) {
            a9.remove(java.lang.Integer.valueOf(i9));
        }
        return !a9.isEmpty();
    }

    public final boolean c(org.json.JSONObject response) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
        return response.has("error");
    }

    public final K6.f e(org.json.JSONObject response, java.lang.String method, int[] iArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        org.json.JSONArray jSONArray = response.getJSONArray("execute_errors");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONArray, "response.getJSONArray(VK…des.PARAM_EXECUTE_ERRORS)");
        return d(jSONArray, method, iArr);
    }

    public final K6.f f(org.json.JSONObject errorJson, java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(errorJson, "errorJson");
        try {
            int optInt = errorJson.optInt("error_code");
            android.os.Bundle bundle = null;
            if (optInt == 5) {
                org.json.JSONObject optJSONObject = errorJson.optJSONObject("ban_info");
                if (optJSONObject != null) {
                    bundle = new android.os.Bundle();
                    bundle.putString("user_ban_info", optJSONObject.toString());
                }
            } else if (optInt == 14) {
                bundle = h(new android.os.Bundle(), errorJson);
            } else if (optInt == 17) {
                bundle = new android.os.Bundle();
                bundle.putString("validation_url", errorJson.getString("redirect_uri"));
            } else if (optInt == 24) {
                bundle = new android.os.Bundle();
                bundle.putString("confirmation_text", errorJson.getString("confirmation_text"));
            } else if (optInt == 3609) {
                android.os.Bundle bundle2 = new android.os.Bundle();
                bundle2.putString("extend_hash", errorJson.optString("extend_hash", null));
                bundle = bundle2;
            }
            if (str2 != null) {
                if (bundle == null) {
                    bundle = new android.os.Bundle(1);
                }
                bundle.putString("access_token", str2);
            }
            return K6.g.f1984l.a(errorJson, str, bundle);
        } catch (java.lang.Exception e9) {
            java.lang.String jSONObject = errorJson.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject, "errorJson.toString()");
            return new K6.h(jSONObject, e9);
        }
    }
}
