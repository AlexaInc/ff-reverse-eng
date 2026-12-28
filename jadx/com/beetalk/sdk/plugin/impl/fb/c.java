package com.beetalk.sdk.plugin.impl.fb;

import android.app.Activity;
import com.facebook.share.model.GameRequestContent;
import com.garena.pay.android.l;
import j2.C1609a;
import java.util.Collections;
import t1.C2369a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c extends com.beetalk.sdk.plugin.impl.fb.a<C2369a, com.beetalk.sdk.plugin.f> {

    class a extends com.beetalk.sdk.plugin.f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Exception f10503e;

        a(Exception exc) {
            this.f10503e = exc;
            this.f10495c = c.this.d();
            this.f10493a = -1;
            this.f10496d = l.LOGIN_FAILED.b().intValue();
            this.f10494b = exc.getMessage();
        }
    }

    class b implements R1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10505a;

        b(Activity activity) {
            this.f10505a = activity;
        }

        @Override // R1.g
        public void a() {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = c.this.d();
            fVar.f10493a = -1;
            l lVar = l.USER_CANCELLED;
            fVar.f10496d = lVar.b().intValue();
            fVar.f10494b = lVar.d();
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10505a, c.this.d());
        }

        @Override // R1.g
        public void b(R1.j jVar) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = c.this.d();
            fVar.f10493a = -1;
            fVar.f10496d = l.ERROR.b().intValue();
            if (jVar != null) {
                fVar.f10494b = jVar.getMessage();
            } else {
                fVar.f10494b = "Failed to send message";
            }
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10505a, c.this.d());
        }

        @Override // R1.g
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C1609a.f fVar) {
            com.beetalk.sdk.plugin.f fVar2 = new com.beetalk.sdk.plugin.f();
            fVar2.f10495c = c.this.d();
            fVar2.f10493a = 0;
            fVar2.f10496d = l.SUCCESS.b().intValue();
            fVar2.f10494b = "Successfully sent";
            com.beetalk.sdk.plugin.c.k().o(fVar2, this.f10505a, c.this.d());
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "facebook.game.message";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2900;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void k(Exception exc, Activity activity) {
        com.beetalk.sdk.plugin.c.k().o(new a(exc), activity, d());
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void m(Activity activity) {
        Object obj = this.f10497a;
        if (obj == null || ((C2369a) obj).f23070a.isEmpty()) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = d();
            fVar.f10493a = -1;
            fVar.f10496d = l.ERROR_IN_PARAMS.b().intValue();
            fVar.f10494b = "User id is invalid";
            com.beetalk.sdk.plugin.c.k().o(fVar, activity, d());
            return;
        }
        C1609a c1609a = new C1609a(activity);
        c1609a.j(this.f10498b, new b(activity));
        GameRequestContent a5 = new GameRequestContent.b().n(((C2369a) this.f10497a).f23071b).l(((C2369a) this.f10497a).f23072c).k(((C2369a) this.f10497a).f23075f).m(Collections.singletonList(String.valueOf(((C2369a) this.f10497a).f23070a))).a();
        if (c1609a.b(a5)) {
            c1609a.l(a5);
            return;
        }
        com.beetalk.sdk.plugin.f fVar2 = new com.beetalk.sdk.plugin.f();
        fVar2.f10495c = d();
        fVar2.f10493a = -1;
        fVar2.f10496d = l.UNSUPPORTED_API.b().intValue();
        fVar2.f10494b = "Cannot show game request dialog";
        com.beetalk.sdk.plugin.c.k().o(fVar2, activity, d());
    }
}
