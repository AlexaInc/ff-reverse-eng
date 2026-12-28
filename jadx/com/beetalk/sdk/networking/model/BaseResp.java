package com.beetalk.sdk.networking.model;

import android.text.TextUtils;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.networking.s;
import com.garena.pay.android.l;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class BaseResp implements Serializable {
    protected int errorCode;
    protected String errorMessage;
    protected int resultCode;

    protected BaseResp() {
    }

    public static l i(final int i5) {
        l lVar = (l) CollectionsKt.Q(Arrays.asList(l.values()), new Function1() { // from class: com.beetalk.sdk.networking.model.a
            public final Object invoke(Object obj) {
                Boolean valueOf;
                int i6 = i5;
                valueOf = Boolean.valueOf(r1.b().intValue() == r0);
                return valueOf;
            }
        });
        return lVar == null ? l.UNKNOWN_ERROR : lVar;
    }

    public int b() {
        return this.errorCode;
    }

    public String c() {
        return this.errorMessage;
    }

    public int d() {
        return this.resultCode;
    }

    public boolean e() {
        return this.errorCode != l.SUCCESS.b().intValue();
    }

    int f(String str) {
        this.errorMessage = TextUtils.isEmpty(str) ? "" : str;
        if (str == null) {
            return l.SUCCESS.b().intValue();
        }
        if (!str.contains("error")) {
            return l.SUCCESS.b().intValue();
        }
        if (str.contains("error_params")) {
            return l.ERROR_IN_PARAMS.b().intValue();
        }
        if (str.contains("error_scope")) {
            return l.GOP_ERROR_SCOPE.b().intValue();
        }
        if (str.contains("server_error")) {
            return l.GOP_ERROR_SERVER.b().intValue();
        }
        if (!str.contains("error_token")) {
            return str.contains("ssl_failure") ? l.NETWORK_CONNECTION_EXCEPTION.b().intValue() : str.contains("error_no_auth") ? l.NO_AUTH.b().intValue() : str.contains("error_invalid_signature") ? l.INVALID_SIGNATURE.b().intValue() : str.contains("error_too_many_requests") ? l.TOO_MANY_REQUESTS.b().intValue() : l.UNKNOWN_ERROR.b().intValue();
        }
        C0755s.W();
        return l.GOP_ERROR_TOKEN.b().intValue();
    }

    int g(JSONObject jSONObject) {
        return jSONObject.optInt("result", s.ERR_PARSE.b());
    }

    public void h(JSONObject jSONObject) {
        String optString = jSONObject.optString("error");
        if (optString.isEmpty()) {
            optString = null;
        }
        this.errorCode = f(optString);
        this.resultCode = g(jSONObject);
    }

    public BaseResp(int i5, int i6, String str) {
        this.resultCode = i5;
        this.errorCode = i6;
        this.errorMessage = str;
    }
}
