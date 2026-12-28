package S6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    public static final boolean a(org.json.JSONObject jSONObject, int[] iArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        return M6.d.f2636a.b(jSONObject, iArr);
    }

    public static final boolean b(org.json.JSONObject jSONObject) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        return M6.d.f2636a.c(jSONObject);
    }

    public static final K6.f c(org.json.JSONObject jSONObject, java.lang.String method, int[] iArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        return M6.d.f2636a.e(jSONObject, method, iArr);
    }

    public static final K6.f d(org.json.JSONObject jSONObject, java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        M6.d dVar = M6.d.f2636a;
        org.json.JSONObject optJSONObject = jSONObject.optJSONObject("error");
        if (optJSONObject != null) {
            jSONObject = optJSONObject;
        }
        return dVar.f(jSONObject, str, str2);
    }

    public static /* synthetic */ K6.f e(org.json.JSONObject jSONObject, java.lang.String str, java.lang.String str2, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            str = null;
        }
        if ((i9 & 2) != 0) {
            str2 = null;
        }
        return d(jSONObject, str, str2);
    }
}
