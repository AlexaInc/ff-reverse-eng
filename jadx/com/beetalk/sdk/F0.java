package com.beetalk.sdk;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.helper.C0713k;
import com.twitter.sdk.android.core.TwitterAuthToken;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class F0 extends AbstractC0699g {

    /* renamed from: e, reason: collision with root package name */
    public static final String f10054e = "F0";

    /* renamed from: b, reason: collision with root package name */
    private final Activity f10055b;

    /* renamed from: c, reason: collision with root package name */
    private volatile A6.e f10056c;

    /* renamed from: d, reason: collision with root package name */
    private final com.twitter.sdk.android.core.b f10057d;

    class a extends com.twitter.sdk.android.core.b {
        a() {
        }

        public void c(com.twitter.sdk.android.core.v vVar) {
            Log.d(F0.f10054e, vVar.toString());
            if (vVar.toString().contains("Authorize canceled.")) {
                F0.this.j(com.garena.pay.android.l.USER_CANCELLED);
            } else {
                F0.this.j(com.garena.pay.android.l.ERROR);
            }
        }

        public void d(com.twitter.sdk.android.core.i iVar) {
            TwitterAuthToken a5 = com.twitter.sdk.android.core.u.f().g().c().a();
            String str = a5.token;
            String str2 = a5.secret;
            Log.d(F0.f10054e, "Token: " + str + ", secret: " + str2);
            F0.this.l(str, str2);
        }
    }

    F0(C0693d c0693d) {
        super(c0693d);
        this.f10057d = new a();
        this.f10055b = c0693d.f().getContext();
    }

    public static /* synthetic */ Void e(F0 f02, c1.i iVar) {
        f02.getClass();
        if (iVar.z()) {
            f02.k(C0693d.e.a(com.garena.pay.android.l.GOP_ERROR_SERVER.b().intValue()));
            return null;
        }
        if (iVar.x()) {
            C0693d.e.a(com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue());
            return null;
        }
        f02.k((C0693d.e) iVar.v());
        return null;
    }

    private void h(final String str, final String str2, final C0693d.c cVar) {
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.D0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0693d.e q5;
                q5 = com.beetalk.sdk.networking.service.j.q(str, str2, r2.a(), C0755s.Y(r2), cVar.e());
                return q5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.E0
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return F0.e(F0.this, iVar);
            }
        }, c1.i.f9285k);
    }

    private A6.e i() {
        if (this.f10056c == null) {
            synchronized (F0.class) {
                try {
                    if (this.f10056c == null) {
                        this.f10056c = new A6.e();
                    }
                } finally {
                }
            }
        }
        return this.f10056c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.garena.pay.android.l lVar) {
        this.f10253a.l(C0693d.e.a(lVar.b().intValue()));
    }

    private void k(C0693d.e eVar) {
        if (eVar != null && eVar.f10203b != null) {
            C0755s Z4 = C0755s.Z(this.f10253a.j().f(), C0755s.w());
            if (Z4 != null) {
                Z4.t().l(eVar.f10203b);
            }
        }
        this.f10253a.l(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            h(str, str2, this.f10253a.j());
        } else {
            this.f10253a.l(C0693d.e.a(com.garena.pay.android.l.SESSION_NOT_INITIALIZED.b().intValue()));
        }
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean b(int i5, int i6, Intent intent, C0693d.c cVar) {
        if (i5 != i().d()) {
            return false;
        }
        i().f(i5, i6, intent);
        return true;
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean c(C0693d.c cVar) {
        C0713k.a("Start twitter auth", new Object[0]);
        if (cVar == null) {
            return false;
        }
        i().a(this.f10055b, this.f10057d);
        return true;
    }
}
