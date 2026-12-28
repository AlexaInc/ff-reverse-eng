package com.beetalk.sdk.networking.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class BaseResp implements java.io.Serializable {
    protected int errorCode;
    protected java.lang.String errorMessage;
    protected int resultCode;

    protected BaseResp() {
    }

    public static com.garena.pay.android.l i(final int i9) {
        com.garena.pay.android.l lVar = (com.garena.pay.android.l) kotlin.collections.CollectionsKt.Q(java.util.Arrays.asList(com.garena.pay.android.l.values()), new kotlin.jvm.functions.Function1() { // from class: com.beetalk.sdk.networking.model.a
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                java.lang.Boolean valueOf;
                int i10 = i9;
                valueOf = java.lang.Boolean.valueOf(r1.b().intValue() == r0);
                return valueOf;
            }
        });
        return lVar == null ? com.garena.pay.android.l.UNKNOWN_ERROR : lVar;
    }

    public int b() {
        return this.errorCode;
    }

    public java.lang.String c() {
        return this.errorMessage;
    }

    public int d() {
        return this.resultCode;
    }

    public boolean e() {
        return this.errorCode != com.garena.pay.android.l.SUCCESS.b().intValue();
    }

    int f(java.lang.String str) {
        this.errorMessage = android.text.TextUtils.isEmpty(str) ? "" : str;
        if (str == null) {
            return com.garena.pay.android.l.SUCCESS.b().intValue();
        }
        if (!str.contains("error")) {
            return com.garena.pay.android.l.SUCCESS.b().intValue();
        }
        if (str.contains("error_params")) {
            return com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue();
        }
        if (str.contains("error_scope")) {
            return com.garena.pay.android.l.GOP_ERROR_SCOPE.b().intValue();
        }
        if (str.contains("server_error")) {
            return com.garena.pay.android.l.GOP_ERROR_SERVER.b().intValue();
        }
        if (!str.contains("error_token")) {
            return str.contains("ssl_failure") ? com.garena.pay.android.l.NETWORK_CONNECTION_EXCEPTION.b().intValue() : str.contains("error_no_auth") ? com.garena.pay.android.l.NO_AUTH.b().intValue() : str.contains("error_invalid_signature") ? com.garena.pay.android.l.INVALID_SIGNATURE.b().intValue() : str.contains("error_too_many_requests") ? com.garena.pay.android.l.TOO_MANY_REQUESTS.b().intValue() : com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue();
        }
        com.beetalk.sdk.C1115s.W();
        return com.garena.pay.android.l.GOP_ERROR_TOKEN.b().intValue();
    }

    int g(org.json.JSONObject jSONObject) {
        return jSONObject.optInt("result", com.beetalk.sdk.networking.s.ERR_PARSE.b());
    }

    public void h(org.json.JSONObject jSONObject) {
        java.lang.String optString = jSONObject.optString("error");
        if (optString.isEmpty()) {
            optString = null;
        }
        this.errorCode = f(optString);
        this.resultCode = g(jSONObject);
    }

    public BaseResp(int i9, int i10, java.lang.String str) {
        this.resultCode = i9;
        this.errorCode = i10;
        this.errorMessage = str;
    }
}
