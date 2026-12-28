package com.beetalk.sdk.plugin.impl.vk;

import android.app.Activity;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.plugin.impl.vk.d;
import com.beetalk.sdk.vk.VkShareDialogParam;
import g2.o;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g extends b<com.beetalk.sdk.vk.e, com.beetalk.sdk.plugin.f> {

    class a implements g2.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f10580a;

        /* renamed from: com.beetalk.sdk.plugin.impl.vk.g$a$a, reason: collision with other inner class name */
        class C0162a implements d.a {
            C0162a() {
            }

            @Override // com.beetalk.sdk.plugin.impl.vk.e.a
            public void a() {
                C0713k.a("vk share canceled", new Object[0]);
                a aVar = a.this;
                g.this.q(aVar.f10580a, com.garena.pay.android.l.USER_CANCELLED);
            }

            @Override // com.beetalk.sdk.plugin.impl.vk.e.a
            public void b(com.garena.pay.android.l lVar) {
                C0713k.a("vk share failed: %s", lVar);
                com.garena.pay.android.l lVar2 = com.garena.pay.android.l.USER_CANCELLED;
                if (lVar == lVar2) {
                    a aVar = a.this;
                    g.this.q(aVar.f10580a, lVar2);
                } else {
                    a aVar2 = a.this;
                    g.this.q(aVar2.f10580a, com.garena.pay.android.l.NETWORK_EXCEPTION);
                }
            }

            @Override // com.beetalk.sdk.plugin.impl.vk.e.a
            public void c(int i5) {
                C0713k.a("vk share complete", new Object[0]);
                com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
                fVar.f10495c = g.this.d();
                fVar.f10493a = 0;
                fVar.f10496d = com.garena.pay.android.l.SUCCESS.b().intValue();
                fVar.f10494b = "Success";
                com.beetalk.sdk.plugin.c k5 = com.beetalk.sdk.plugin.c.k();
                a aVar = a.this;
                k5.o(fVar, aVar.f10580a, g.this.d());
            }
        }

        a(Activity activity) {
            this.f10580a = activity;
        }

        @Override // g2.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(o oVar) {
            if (oVar.u()) {
                g.this.q(this.f10580a, com.garena.pay.android.l.ERROR_IN_PARAMS);
                return null;
            }
            e eVar = new e();
            eVar.a((VkShareDialogParam) oVar.r());
            eVar.b(new C0162a());
            C0713k.a("launching vk share dialog", new Object[0]);
            eVar.c(this.f10580a.getFragmentManager(), "VK_SHARE_DIALOG");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(Activity activity, com.garena.pay.android.l lVar) {
        com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
        fVar.f10495c = d();
        fVar.f10493a = -1;
        fVar.f10496d = lVar.b().intValue();
        fVar.f10494b = lVar.d();
        com.beetalk.sdk.plugin.c.k().o(fVar, activity, d());
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "vk.share";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.impl.vk.b
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void l(Activity activity, com.beetalk.sdk.vk.e eVar) {
        VkShareDialogParam.f10879e.b(eVar).k(new a(activity), o.f18894m);
    }
}
