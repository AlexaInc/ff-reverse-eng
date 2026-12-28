package com.beetalk.sdk.networking.service;

import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import com.beetalk.sdk.networking.model.BoundMobileNumberResponse;
import com.beetalk.sdk.networking.model.GetOTPResponse;
import com.beetalk.sdk.networking.model.UnBindMobileNumberResponse;
import com.beetalk.sdk.networking.model.UpdateMobileNumberResponse;
import com.beetalk.sdk.networking.model.VerifyOTPResponse;
import com.beetalk.sdk.networking.t;
import java.util.HashMap;
import java.util.Map;
import k1.C1678a;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class G {
    private static JSONObject a(String str, Map map, boolean z5) {
        return b(com.beetalk.sdk.networking.t.b().n(str, null, map, false, null, null, z5, t.c.f10449a));
    }

    private static JSONObject b(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception unused) {
            throw new W2.b(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL);
        }
    }

    public static GetOTPResponse c(C1678a c1678a, String str, String str2) {
        String k5 = A0.k();
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", c1678a.c());
        hashMap.put("mobile_no", str);
        hashMap.put("region", str2);
        hashMap.put("app_id", Integer.valueOf(X.K()));
        return GetOTPResponse.j(a(k5, hashMap, true));
    }

    public static BoundMobileNumberResponse d(C1678a c1678a) {
        String Q5 = A0.Q();
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", c1678a.c());
        hashMap.put("app_id", X.J());
        return new BoundMobileNumberResponse(b(com.beetalk.sdk.networking.t.b().h(Q5, hashMap, false, null, false)));
    }

    public static UnBindMobileNumberResponse e(C1678a c1678a, String str, String str2) {
        String V5 = A0.V();
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", c1678a.c());
        hashMap.put("mobile_no", str);
        hashMap.put("sms_otp", str2);
        hashMap.put("app_id", Integer.valueOf(X.K()));
        return UnBindMobileNumberResponse.j(a(V5, hashMap, false));
    }

    public static UpdateMobileNumberResponse f(C1678a c1678a, String str, String str2) {
        String W5 = A0.W();
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", c1678a.c());
        hashMap.put("mobile_no", str);
        hashMap.put("sms_otp", str2);
        hashMap.put("app_id", Integer.valueOf(X.K()));
        return UpdateMobileNumberResponse.j(a(W5, hashMap, false));
    }

    public static VerifyOTPResponse g(C1678a c1678a, String str, String str2) {
        String l5 = A0.l();
        HashMap hashMap = new HashMap();
        hashMap.put("access_token", c1678a.c());
        hashMap.put("mobile_no", str);
        hashMap.put("sms_otp", str2);
        hashMap.put("app_id", Integer.valueOf(X.K()));
        return VerifyOTPResponse.j(a(l5, hashMap, false));
    }
}
