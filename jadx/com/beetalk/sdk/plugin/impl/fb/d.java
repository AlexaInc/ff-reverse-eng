package com.beetalk.sdk.plugin.impl.fb;

import android.app.Activity;
import com.facebook.share.model.GameRequestContent;
import com.garena.pay.android.l;
import j2.C1609a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d extends com.beetalk.sdk.plugin.impl.fb.a<c, com.beetalk.sdk.plugin.f> {

    class a extends com.beetalk.sdk.plugin.f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Exception f10507e;

        a(Exception exc) {
            this.f10507e = exc;
            this.f10495c = d.this.d();
            this.f10493a = -1;
            this.f10496d = l.UNKNOWN_ERROR.b().intValue();
            this.f10494b = exc.getMessage();
        }
    }

    class b implements R1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10509a;

        b(Activity activity) {
            this.f10509a = activity;
        }

        @Override // R1.g
        public void a() {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = d.this.d();
            fVar.f10493a = -1;
            fVar.f10496d = l.USER_CANCELLED.b().intValue();
            fVar.f10494b = "Share cancelled";
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10509a, d.this.d());
        }

        @Override // R1.g
        public void b(R1.j jVar) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = d.this.d();
            fVar.f10493a = -1;
            fVar.f10496d = l.UNKNOWN_ERROR.b().intValue();
            if (jVar != null) {
                fVar.f10494b = jVar.getMessage();
            } else {
                fVar.f10494b = "Share Failed";
            }
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10509a, d.this.d());
        }

        @Override // R1.g
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C1609a.f fVar) {
            com.beetalk.sdk.plugin.f fVar2 = new com.beetalk.sdk.plugin.f();
            fVar2.f10495c = d.this.d();
            fVar2.f10493a = 0;
            fVar2.f10496d = l.SUCCESS.b().intValue();
            fVar2.f10494b = "Successfully shared";
            com.beetalk.sdk.plugin.c.k().o(fVar2, this.f10509a, d.this.d());
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public String f10511a;

        /* renamed from: b, reason: collision with root package name */
        public String f10512b;
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "facebook.invite";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2883;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void k(Exception exc, Activity activity) {
        com.beetalk.sdk.plugin.c.k().o(new a(exc), activity, d());
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void m(Activity activity) {
        C1609a c1609a = new C1609a(activity);
        c1609a.j(this.f10498b, new b(activity));
        c1609a.l(new GameRequestContent.b().n(((c) this.f10497a).f10511a).l(((c) this.f10497a).f10512b).a());
    }
}
