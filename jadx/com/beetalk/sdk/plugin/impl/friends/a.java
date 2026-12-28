package com.beetalk.sdk.plugin.impl.friends;

import com.beetalk.sdk.helper.t;
import com.garena.pay.android.l;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a<S, T> extends com.beetalk.sdk.plugin.a<S, T> {
    @Override // com.beetalk.sdk.plugin.a
    public boolean a() {
        return false;
    }

    protected l k(JSONObject jSONObject) {
        if (jSONObject == null) {
            return l.NETWORK_RESPONSE_PARSE_FAIL;
        }
        l c5 = t.c(jSONObject);
        return c5 == null ? l.SUCCESS : c5;
    }
}
