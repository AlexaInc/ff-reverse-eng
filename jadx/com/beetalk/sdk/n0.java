package com.beetalk.sdk;

import android.text.TextUtils;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.h;
import com.beetalk.sdk.networking.model.RegisterGuestResponse;
import k1.C1678a;
import org.json.JSONException;
import org.json.JSONObject;
import z1.EnumC2523a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class n0 extends AbstractC0699g {

    class a implements h.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k1.c f10344a;

        a(k1.c cVar) {
            this.f10344a = cVar;
        }

        @Override // com.beetalk.sdk.networking.h.e
        public void a(String str) {
            RegisterGuestResponse registerGuestResponse = (RegisterGuestResponse) com.beetalk.sdk.networking.h.f10358f.fromJson(str, RegisterGuestResponse.class);
            if (!TextUtils.isEmpty(registerGuestResponse.a())) {
                n0.this.f10253a.l(C0693d.e.a(com.beetalk.sdk.networking.r.c(registerGuestResponse.a()).b().intValue()));
                return;
            }
            String b5 = registerGuestResponse.b();
            com.beetalk.sdk.cache.a.s().j(b5, this.f10344a.f19600a);
            try {
                com.beetalk.sdk.cache.g.s(X.M()).j(b5, this.f10344a.f19600a);
            } catch (Exception e5) {
                C0713k.b(e5);
            }
            n0.this.i(b5, this.f10344a.f19600a);
        }
    }

    public n0(C0693d c0693d) {
        super(c0693d);
    }

    public static /* synthetic */ void d(n0 n0Var, JSONObject jSONObject) {
        C0693d.e h5 = n0Var.h(jSONObject);
        if (h5.f10205d == com.garena.pay.android.l.ERROR_GUEST_LOGIN.b().intValue()) {
            com.garena.pay.android.helper.c.a().b(new Runnable() { // from class: com.beetalk.sdk.m0
                @Override // java.lang.Runnable
                public final void run() {
                    n0.e();
                }
            });
        }
        n0Var.f10253a.l(h5);
    }

    public static /* synthetic */ void e() {
        com.beetalk.sdk.cache.g.s(X.M()).p();
        com.beetalk.sdk.cache.a.s().q();
    }

    private String g(Exception exc) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stage", "guest_registration_info");
            jSONObject.put("exceptionClass", exc.getClass().getName());
            jSONObject.put("exceptionMessage", exc.getMessage());
            return jSONObject.toString();
        } catch (JSONException e5) {
            C0713k.b(e5);
            return exc.getClass().getName() + ": " + exc.getMessage();
        }
    }

    private C0693d.e h(JSONObject jSONObject) {
        com.garena.pay.android.l lVar = com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL;
        int intValue = lVar.b().intValue();
        C0693d.e eVar = null;
        try {
            String optString = jSONObject.optString("error", "");
            if (TextUtils.isEmpty(optString)) {
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                if (optJSONObject == null) {
                    intValue = lVar.b().intValue();
                } else if (optJSONObject.has("open_id")) {
                    eVar = C0693d.e.d(C1678a.o(4, optJSONObject));
                } else {
                    intValue = com.garena.pay.android.l.ACCESS_TOKEN_EXCHANGE_FAILED.b().intValue();
                }
            } else {
                intValue = com.beetalk.sdk.networking.r.c(optString).b().intValue();
                C0713k.i("grant token failed, msg:" + optString, new Object[0]);
            }
        } catch (JSONException e5) {
            C0713k.b(e5);
        }
        return eVar == null ? C0693d.e.a(intValue) : eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(String str, String str2) {
        com.beetalk.sdk.networking.service.j.t(str, str2, EnumC2523a.TOKEN, this.f10253a.j().a(), new h.c() { // from class: com.beetalk.sdk.l0
            @Override // com.beetalk.sdk.networking.h.c
            public final void onCompleted(JSONObject jSONObject) {
                n0.d(n0.this, jSONObject);
            }
        });
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean c(C0693d.c cVar) {
        String f5 = com.beetalk.sdk.cache.a.s().f();
        String c5 = com.beetalk.sdk.cache.a.s().c();
        if (TextUtils.isEmpty(f5) || TextUtils.isEmpty(c5)) {
            String f6 = com.beetalk.sdk.cache.g.s(X.M()).f();
            if (TextUtils.isEmpty(f6)) {
                try {
                    k1.c cVar2 = new k1.c();
                    com.beetalk.sdk.networking.service.j.z(cVar2, new a(cVar2));
                } catch (Exception e5) {
                    C0713k.b(e5);
                    this.f10253a.l(C0693d.e.b(com.garena.pay.android.l.ERROR_GUEST_LOGIN.b().intValue(), g(e5)));
                    return true;
                }
            } else {
                String c6 = com.beetalk.sdk.cache.g.s(X.M()).c();
                com.beetalk.sdk.cache.a.s().j(f6, c6);
                try {
                    com.beetalk.sdk.cache.g.s(X.M()).j(f6, c6);
                } catch (Exception e6) {
                    C0713k.b(e6);
                }
                i(f6, c6);
            }
        } else {
            i(f5, c5);
        }
        return true;
    }
}
