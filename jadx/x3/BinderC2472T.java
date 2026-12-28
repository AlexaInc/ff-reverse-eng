package x3;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;
import t4.AbstractBinderC2398a;
import z3.AbstractC2546k;
import z3.C2539d;

/* renamed from: x3.T, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class BinderC2472T extends AbstractBinderC2398a implements c.a, c.b {

    /* renamed from: n, reason: collision with root package name */
    private static final a.AbstractC0184a f23918n = s4.d.f23048c;

    /* renamed from: g, reason: collision with root package name */
    private final Context f23919g;

    /* renamed from: h, reason: collision with root package name */
    private final Handler f23920h;

    /* renamed from: i, reason: collision with root package name */
    private final a.AbstractC0184a f23921i;

    /* renamed from: j, reason: collision with root package name */
    private final Set f23922j;

    /* renamed from: k, reason: collision with root package name */
    private final C2539d f23923k;

    /* renamed from: l, reason: collision with root package name */
    private s4.e f23924l;

    /* renamed from: m, reason: collision with root package name */
    private InterfaceC2471S f23925m;

    public BinderC2472T(Context context, Handler handler, C2539d c2539d) {
        a.AbstractC0184a abstractC0184a = f23918n;
        this.f23919g = context;
        this.f23920h = handler;
        this.f23923k = (C2539d) AbstractC2546k.m(c2539d, "ClientSettings must not be null");
        this.f23922j = c2539d.h();
        this.f23921i = abstractC0184a;
    }

    static /* bridge */ /* synthetic */ void O1(BinderC2472T binderC2472T, zak zakVar) {
        ConnectionResult I22 = zakVar.I2();
        if (I22.N2()) {
            zav zavVar = (zav) AbstractC2546k.l(zakVar.J2());
            ConnectionResult I23 = zavVar.I2();
            if (!I23.N2()) {
                String valueOf = String.valueOf(I23);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                binderC2472T.f23925m.b(I23);
                binderC2472T.f23924l.g();
                return;
            }
            binderC2472T.f23925m.c(zavVar.J2(), binderC2472T.f23922j);
        } else {
            binderC2472T.f23925m.b(I22);
        }
        binderC2472T.f23924l.g();
    }

    @Override // t4.InterfaceC2400c
    public final void M(zak zakVar) {
        this.f23920h.post(new RunnableC2470Q(this, zakVar));
    }

    public final void P1(InterfaceC2471S interfaceC2471S) {
        s4.e eVar = this.f23924l;
        if (eVar != null) {
            eVar.g();
        }
        this.f23923k.m(Integer.valueOf(System.identityHashCode(this)));
        a.AbstractC0184a abstractC0184a = this.f23921i;
        Context context = this.f23919g;
        Handler handler = this.f23920h;
        C2539d c2539d = this.f23923k;
        this.f23924l = (s4.e) abstractC0184a.a(context, handler.getLooper(), c2539d, c2539d.j(), this, this);
        this.f23925m = interfaceC2471S;
        Set set = this.f23922j;
        if (set == null || set.isEmpty()) {
            this.f23920h.post(new RunnableC2469P(this));
        } else {
            this.f23924l.p();
        }
    }

    public final void Q1() {
        s4.e eVar = this.f23924l;
        if (eVar != null) {
            eVar.g();
        }
    }

    @Override // x3.InterfaceC2478e
    public final void f(int i5) {
        this.f23925m.d(i5);
    }

    @Override // x3.InterfaceC2483j
    public final void g(ConnectionResult connectionResult) {
        this.f23925m.b(connectionResult);
    }

    @Override // x3.InterfaceC2478e
    public final void k(Bundle bundle) {
        this.f23924l.o(this);
    }
}
