package com.beetalk.sdk.plugin.impl.misc;

import android.app.Activity;
import android.content.Intent;
import c1.g;
import c1.i;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.plugin.f;
import com.garena.pay.android.l;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c extends com.beetalk.sdk.plugin.a<d, f> {

    class a extends f {
        a() {
            this.f10495c = c.this.d();
            this.f10494b = "Required params missing. Have you logged in?";
            this.f10496d = l.ERROR_IN_PARAMS.b().intValue();
            this.f10493a = -1;
        }
    }

    class b extends f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f10544e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f10545f;

        b(d dVar, int i5) {
            this.f10544e = dVar;
            this.f10545f = i5;
            this.f10495c = "app.feedback";
            this.f10494b = "feedback: " + dVar.f10550c;
            this.f10493a = i5;
            this.f10496d = i5;
        }
    }

    /* renamed from: com.beetalk.sdk.plugin.impl.misc.c$c, reason: collision with other inner class name */
    class C0160c extends f {
        C0160c() {
            this.f10495c = "app.feedback";
            this.f10494b = "Request Failed. Network Error or Server Error";
            this.f10496d = l.NETWORK_RESPONSE_PARSE_FAIL.b().intValue();
            this.f10493a = -1;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public String f10548a;

        /* renamed from: b, reason: collision with root package name */
        public String f10549b;

        /* renamed from: c, reason: collision with root package name */
        public String f10550c;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ com.beetalk.sdk.plugin.f k(com.beetalk.sdk.plugin.impl.misc.c r5, com.beetalk.sdk.plugin.impl.misc.c.d r6) {
        /*
            r5.getClass()
            java.lang.String r0 = r6.f10548a
            java.lang.String r1 = r6.f10549b
            java.lang.String r2 = r6.f10550c
            org.json.JSONObject r0 = com.beetalk.sdk.networking.service.C0724a.a(r0, r1, r2)
            r1 = -1
            java.lang.String r2 = "Response From Server: Feedback %s"
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: org.json.JSONException -> L22
            r4 = 0
            r3[r4] = r0     // Catch: org.json.JSONException -> L22
            com.beetalk.sdk.helper.C0713k.i(r2, r3)     // Catch: org.json.JSONException -> L22
            if (r0 == 0) goto L26
            java.lang.String r2 = "result"
            int r0 = r0.getInt(r2)     // Catch: org.json.JSONException -> L22
            goto L27
        L22:
            r0 = move-exception
            r0.printStackTrace()
        L26:
            r0 = -1
        L27:
            if (r0 == r1) goto L2f
            com.beetalk.sdk.plugin.impl.misc.c$b r1 = new com.beetalk.sdk.plugin.impl.misc.c$b
            r1.<init>(r6, r0)
            goto L34
        L2f:
            com.beetalk.sdk.plugin.impl.misc.c$c r1 = new com.beetalk.sdk.plugin.impl.misc.c$c
            r1.<init>()
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.plugin.impl.misc.c.k(com.beetalk.sdk.plugin.impl.misc.c, com.beetalk.sdk.plugin.impl.misc.c$d):com.beetalk.sdk.plugin.f");
    }

    public static /* synthetic */ Object l(i iVar) {
        com.beetalk.sdk.plugin.c.k().o((f) iVar.v(), null, "app.feedback");
        return null;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean a() {
        return false;
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "app.feedback";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2891;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void b(Activity activity, final d dVar) {
        if (t.t(dVar.f10549b) || t.t(dVar.f10550c) || t.t(dVar.f10548a)) {
            com.beetalk.sdk.plugin.c.k().o(new a(), activity, d());
        } else {
            i.f(new Callable() { // from class: com.beetalk.sdk.plugin.impl.misc.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return c.k(c.this, dVar);
                }
            }).l(new g() { // from class: com.beetalk.sdk.plugin.impl.misc.b
                @Override // c1.g
                public final Object a(i iVar) {
                    return c.l(iVar);
                }
            }, i.f9285k);
        }
    }
}
