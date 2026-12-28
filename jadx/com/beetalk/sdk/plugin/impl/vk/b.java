package com.beetalk.sdk.plugin.impl.vk;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AbstractActivityC0442c;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b<S, T> extends com.beetalk.sdk.plugin.a<S, T> {

    /* renamed from: a, reason: collision with root package name */
    private Object f10564a;

    /* renamed from: b, reason: collision with root package name */
    private com.beetalk.sdk.vk.b f10565b;

    public static /* synthetic */ void k(b bVar, Activity activity, F2.a aVar) {
        bVar.getClass();
        if (aVar.h()) {
            bVar.n(activity);
        } else {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = bVar.d();
            fVar.f10493a = -1;
            com.garena.pay.android.l d5 = aVar.d();
            if (d5 != com.garena.pay.android.l.USER_CANCELLED) {
                d5 = com.garena.pay.android.l.NETWORK_EXCEPTION;
            }
            fVar.f10496d = d5.b().intValue();
            fVar.f10494b = d5.d();
            com.beetalk.sdk.plugin.c.k().o(fVar, activity, bVar.d());
        }
        bVar.f10565b = null;
    }

    private com.beetalk.sdk.vk.b m(final Activity activity) {
        com.beetalk.sdk.vk.b bVar = new com.beetalk.sdk.vk.b((AbstractActivityC0442c) activity);
        bVar.g(new X.e() { // from class: com.beetalk.sdk.plugin.impl.vk.a
            @Override // com.beetalk.sdk.plugin.b
            public final void onPluginResult(Object obj) {
                b.k(b.this, activity, (F2.a) obj);
            }
        });
        return bVar;
    }

    private void n(Activity activity) {
        Object obj = this.f10564a;
        if (obj == null) {
            g(activity, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
        } else {
            l(activity, obj);
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    protected void b(Activity activity, Object obj) {
        if (obj == null) {
            g(activity, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
            return;
        }
        C0713k.a("checking vk session", new Object[0]);
        this.f10564a = obj;
        if (!(activity instanceof AbstractActivityC0442c)) {
            com.beetalk.sdk.plugin.f fVar = new com.beetalk.sdk.plugin.f();
            fVar.f10495c = d();
            fVar.f10493a = -1;
            fVar.f10496d = com.garena.pay.android.l.UNSUPPORTED_API.b().intValue();
            com.beetalk.sdk.plugin.c.k().o(fVar, activity, d());
            return;
        }
        com.beetalk.sdk.vk.b bVar = this.f10565b;
        if (bVar != null) {
            if (H6.i.r()) {
                n(activity);
                return;
            } else {
                bVar.d();
                return;
            }
        }
        com.beetalk.sdk.plugin.f fVar2 = new com.beetalk.sdk.plugin.f();
        fVar2.f10495c = d();
        fVar2.f10493a = -1;
        fVar2.f10496d = com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue();
        com.beetalk.sdk.plugin.c.k().o(fVar2, activity, d());
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 0;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        return false;
    }

    @Override // com.beetalk.sdk.plugin.a
    public void j(AbstractActivityC0442c abstractActivityC0442c) {
        this.f10565b = m(abstractActivityC0442c);
    }

    protected abstract void l(Activity activity, Object obj);
}
