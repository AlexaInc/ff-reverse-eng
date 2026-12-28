package com.beetalk.sdk;

import android.content.Intent;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.helper.C0713k;
import p1.C2264a;

/* renamed from: com.beetalk.sdk.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0721l extends AbstractC0699g {
    protected C0721l(C0693d c0693d) {
        super(c0693d);
    }

    private void d(C0693d.e eVar) {
        if (eVar == null) {
            this.f10253a.q();
            return;
        }
        if (eVar.f10203b != null) {
            C0755s Z4 = C0755s.Z(this.f10253a.j().f(), C0755s.w());
            if (Z4 != null) {
                Z4.t().l(eVar.f10203b);
            }
        }
        C0713k.a(eVar.toString(), new Object[0]);
        this.f10253a.l(eVar);
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean b(int i5, int i6, Intent intent, C0693d.c cVar) {
        if (i5 != cVar.f()) {
            return false;
        }
        if (this.f10253a.j().c().equals(cVar.c())) {
            d(i6 == 0 ? C0693d.e.a(com.garena.pay.android.l.USER_CANCELLED.b().intValue()) : i6 == -1 ? (C0693d.e) intent.getSerializableExtra("email_auth_result") : C0693d.e.a(com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue()));
            return true;
        }
        d(C0693d.e.a(com.garena.pay.android.l.REQUEST_ID_MISMATCH.b().intValue()));
        return true;
    }

    @Override // com.beetalk.sdk.AbstractC0699g
    boolean c(C0693d.c cVar) {
        if (cVar == null || !(cVar.d() instanceof C2264a)) {
            return false;
        }
        C0713k.a("start email auth", new Object[0]);
        this.f10253a.f().startActivityForResult(EmailAuthActivity.g(this.f10253a.f().getContext(), cVar), cVar.f());
        return true;
    }
}
