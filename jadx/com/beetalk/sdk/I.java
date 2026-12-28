package com.beetalk.sdk;

import com.beetalk.sdk.networking.h;
import java.util.concurrent.Callable;
import k1.C1678a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import s7.p;
import z1.EnumC2523a;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class I {
    private static final c1.i c() {
        String f5 = com.beetalk.sdk.cache.g.s(X.M()).f();
        String c5 = com.beetalk.sdk.cache.g.s(X.M()).c();
        if (f5 == null || f5.length() == 0 || c5 == null || c5.length() == 0) {
            c1.i s5 = c1.i.s(new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, "guest account refresh token is invalid and cannot find uid or password"));
            Intrinsics.checkNotNullExpressionValue(s5, "forError(...)");
            return s5;
        }
        final c1.j jVar = new c1.j();
        com.beetalk.sdk.networking.service.j.t(f5, c5, EnumC2523a.TOKEN, X.J(), new h.c() { // from class: com.beetalk.sdk.H
            @Override // com.beetalk.sdk.networking.h.c
            public final void onCompleted(JSONObject jSONObject) {
                I.d(c1.j.this, jSONObject);
            }
        });
        c1.i a5 = jVar.a();
        Intrinsics.checkNotNullExpressionValue(a5, "getTask(...)");
        return a5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(c1.j jVar, JSONObject jSONObject) {
        Object b5;
        Intrinsics.checkNotNullParameter(jVar, "$taskCompletion");
        if (jSONObject == null) {
            jVar.c(new W2.b(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL));
            return;
        }
        if (jSONObject.optInt("code") != 0) {
            if (jSONObject.has("error")) {
                jVar.c(new W2.b(com.beetalk.sdk.networking.r.e(jSONObject.optString("error"), null, 2, null)));
                return;
            } else {
                jVar.c(new W2.b(com.garena.pay.android.l.GOP_ERROR_SERVER));
                return;
            }
        }
        try {
            p.a aVar = s7.p.b;
            b5 = s7.p.b(C1678a.o(4, jSONObject.getJSONObject("data")));
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            b5 = s7.p.b(s7.q.a(th));
        }
        if (s7.p.g(b5)) {
            jVar.d((C1678a) b5);
        }
        if (s7.p.d(b5) != null) {
            jVar.c(new W2.b(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL));
        }
    }

    public static final c1.i e(final C0755s c0755s) {
        Intrinsics.checkNotNullParameter(c0755s, "session");
        final C1678a H5 = c0755s.H();
        if (H5 == null) {
            c1.i s5 = c1.i.s(new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, "tokenValue is null"));
            Intrinsics.checkNotNullExpressionValue(s5, "forError(...)");
            return s5;
        }
        if (c0755s.F().b() == 4) {
            String l5 = H5.l();
            Intrinsics.checkNotNullExpressionValue(l5, "getRefreshToken(...)");
            if (l5.length() == 0 || H5.k() == 0 || H5.n()) {
                return c();
            }
        }
        if (H5.n()) {
            c1.i s6 = c1.i.s(new W2.b(com.garena.pay.android.l.REFRESH_TOKEN_FAILED, "refresh token has been expired"));
            Intrinsics.checkNotNullExpressionValue(s6, "forError(...)");
            return s6;
        }
        c1.i f5 = c1.i.f(new Callable() { // from class: com.beetalk.sdk.G
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1678a f6;
                f6 = I.f(C0755s.this, H5);
                return f6;
            }
        });
        Intrinsics.checkNotNullExpressionValue(f5, "callInBackground(...)");
        return f5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1678a f(C0755s c0755s, C1678a c1678a) {
        Object b5;
        Intrinsics.checkNotNullParameter(c0755s, "$session");
        Intrinsics.checkNotNullParameter(c1678a, "$tokenValue");
        try {
            p.a aVar = s7.p.b;
            b5 = s7.p.b(com.beetalk.sdk.networking.service.j.y(c1678a.l()));
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            b5 = s7.p.b(s7.q.a(th));
        }
        if (s7.p.f(b5)) {
            b5 = null;
        }
        JSONObject jSONObject = (JSONObject) b5;
        if (jSONObject == null) {
            throw new W2.b(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL);
        }
        String optString = jSONObject.optString("error", "");
        Intrinsics.c(optString);
        if (optString.length() <= 0) {
            return C1678a.o(c0755s.F().b(), jSONObject);
        }
        com.garena.pay.android.l e5 = com.beetalk.sdk.networking.r.e(optString, null, 2, null);
        if (e5 == com.garena.pay.android.l.UNKNOWN_ERROR) {
            e5 = com.garena.pay.android.l.REFRESH_TOKEN_FAILED;
        }
        throw new W2.b(e5, optString);
    }
}
