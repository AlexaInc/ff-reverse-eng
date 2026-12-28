package com.beetalk.sdk.networking.service;

import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import com.beetalk.sdk.networking.model.RecallTokenResponse;
import com.beetalk.sdk.networking.model.SaveTokenResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F {
    public static final RecallTokenResponse a(String str) {
        Intrinsics.checkNotNullParameter(str, "recallId");
        Map l5 = kotlin.collections.F.l(new Pair[]{s7.u.a("recall_id", str), s7.u.a("app_id", X.J())});
        String p5 = com.beetalk.sdk.networking.t.p(com.beetalk.sdk.networking.t.f10446a.a(), A0.R() + "/oauth/user/recall", null, l5, false, null, null, false, null, 128, null);
        if (p5 == null) {
            p5 = "";
        }
        if (p5.length() != 0) {
            return (RecallTokenResponse) com.beetalk.sdk.networking.h.f10358f.fromJson(p5, RecallTokenResponse.class);
        }
        throw new W2.b(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL);
    }

    public static final SaveTokenResponse b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(str2, "recallId");
        Map l5 = kotlin.collections.F.l(new Pair[]{s7.u.a("access_token", str), s7.u.a("recall_id", str2), s7.u.a("app_id", Integer.valueOf(X.K()))});
        String p5 = com.beetalk.sdk.networking.t.p(com.beetalk.sdk.networking.t.f10446a.a(), A0.R() + "/oauth/user/store", null, l5, false, null, null, false, null, 128, null);
        if (p5 == null) {
            p5 = "";
        }
        if (p5.length() != 0) {
            return (SaveTokenResponse) com.beetalk.sdk.networking.h.f10358f.fromJson(p5, SaveTokenResponse.class);
        }
        throw new W2.b(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL);
    }
}
