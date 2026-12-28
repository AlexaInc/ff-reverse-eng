package com.beetalk.sdk.plugin.impl.fb;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.share.model.ShareLinkContent;
import com.garena.pay.android.l;
import t1.C2369a;
import y2.C2511a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e extends com.beetalk.sdk.plugin.impl.fb.a<C2369a, com.beetalk.sdk.plugin.f> {

    class a extends com.beetalk.sdk.plugin.f {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Exception f10513e;

        a(Exception exc) {
            this.f10513e = exc;
            this.f10495c = e.this.d();
            this.f10493a = -1;
            this.f10496d = l.UNKNOWN_ERROR.b().intValue();
            this.f10494b = exc.getMessage();
        }
    }

    class b implements R1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10515a;

        b(Activity activity) {
            this.f10515a = activity;
        }

        @Override // R1.g
        public void a() {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = e.this.d();
            fVar.f10496d = l.USER_CANCELLED.b().intValue();
            fVar.f10493a = -1;
            fVar.f10494b = "Send msg cancelled";
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10515a, e.this.d());
        }

        @Override // R1.g
        public void b(R1.j jVar) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = e.this.d();
            fVar.f10496d = l.UNKNOWN_ERROR.b().intValue();
            fVar.f10493a = -1;
            fVar.f10494b = jVar.getMessage();
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10515a, e.this.d());
        }

        @Override // R1.g
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C2511a c2511a) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = e.this.d();
            fVar.f10493a = 0;
            fVar.f10496d = l.SUCCESS.b().intValue();
            fVar.f10494b = "Successfully send msg";
            com.beetalk.sdk.plugin.c.k().o(fVar, this.f10515a, e.this.d());
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "facebook.message";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2884;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void k(Exception exc, Activity activity) {
        com.beetalk.sdk.plugin.c.k().o(new a(exc), activity, d());
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void m(Activity activity) {
        Object obj = this.f10497a;
        if (obj == null || TextUtils.isEmpty(((C2369a) obj).f23073d)) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = d();
            fVar.f10496d = l.ERROR_IN_PARAMS.b().intValue();
            fVar.f10493a = -1;
            fVar.f10494b = "The content url is empty";
            com.beetalk.sdk.plugin.c.k().o(fVar, activity, d());
            return;
        }
        A2.a aVar = new A2.a(activity);
        aVar.j(this.f10498b, new b(activity));
        ShareLinkContent.a aVar2 = (ShareLinkContent.a) new ShareLinkContent.a().h(Uri.parse(((C2369a) this.f10497a).f23073d));
        if (A2.a.p(ShareLinkContent.class)) {
            aVar.l(aVar2.n());
        } else {
            com.beetalk.sdk.plugin.c.k().o(c(l.UNSUPPORTED_API.b().intValue(), "Cannot show Messenger dialog"), activity, d());
        }
    }
}
