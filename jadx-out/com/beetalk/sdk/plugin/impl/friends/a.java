package com.beetalk.sdk.plugin.impl.friends;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a<S, T> extends com.beetalk.sdk.plugin.a<S, T> {
    @Override // com.beetalk.sdk.plugin.a
    public boolean a() {
        return false;
    }

    protected com.garena.pay.android.l k(org.json.JSONObject jSONObject) {
        if (jSONObject == null) {
            return com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL;
        }
        com.garena.pay.android.l c9 = com.beetalk.sdk.helper.t.c(jSONObject);
        return c9 == null ? com.garena.pay.android.l.SUCCESS : c9;
    }
}
