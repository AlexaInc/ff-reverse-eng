package x3;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import y.C2504a;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* renamed from: x3.D, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2457D implements c.a, c.b {

    /* renamed from: h, reason: collision with root package name */
    private final a.f f23876h;

    /* renamed from: i, reason: collision with root package name */
    private final C2475b f23877i;

    /* renamed from: j, reason: collision with root package name */
    private final C2494u f23878j;

    /* renamed from: m, reason: collision with root package name */
    private final int f23881m;

    /* renamed from: n, reason: collision with root package name */
    private final BinderC2472T f23882n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f23883o;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ C2479f f23887s;

    /* renamed from: g, reason: collision with root package name */
    private final Queue f23875g = new LinkedList();

    /* renamed from: k, reason: collision with root package name */
    private final Set f23879k = new HashSet();

    /* renamed from: l, reason: collision with root package name */
    private final Map f23880l = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    private final List f23884p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    private ConnectionResult f23885q = null;

    /* renamed from: r, reason: collision with root package name */
    private int f23886r = 0;

    public C2457D(C2479f c2479f, GoogleApi googleApi) {
        this.f23887s = c2479f;
        a.f s5 = googleApi.s(c2479f.f23972n.getLooper(), this);
        this.f23876h = s5;
        this.f23877i = googleApi.f();
        this.f23878j = new C2494u();
        this.f23881m = googleApi.r();
        if (s5.n()) {
            this.f23882n = googleApi.t(c2479f.f23963e, c2479f.f23972n);
        } else {
            this.f23882n = null;
        }
    }

    static /* bridge */ /* synthetic */ void C(C2457D c2457d, C2458E c2458e) {
        if (c2457d.f23884p.contains(c2458e) && !c2457d.f23883o) {
            if (c2457d.f23876h.i()) {
                c2457d.i();
            } else {
                c2457d.F();
            }
        }
    }

    static /* bridge */ /* synthetic */ void D(C2457D c2457d, C2458E c2458e) {
        Feature feature;
        Feature[] g5;
        if (c2457d.f23884p.remove(c2458e)) {
            c2457d.f23887s.f23972n.removeMessages(15, c2458e);
            c2457d.f23887s.f23972n.removeMessages(16, c2458e);
            feature = c2458e.f23889b;
            ArrayList arrayList = new ArrayList(c2457d.f23875g.size());
            for (a0 a0Var : c2457d.f23875g) {
                if ((a0Var instanceof AbstractC2463J) && (g5 = ((AbstractC2463J) a0Var).g(c2457d)) != null && com.google.android.gms.common.util.b.b(g5, feature)) {
                    arrayList.add(a0Var);
                }
            }
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                a0 a0Var2 = (a0) arrayList.get(i5);
                c2457d.f23875g.remove(a0Var2);
                a0Var2.b(new w3.j(feature));
            }
        }
    }

    private final Feature c(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] l5 = this.f23876h.l();
            if (l5 == null) {
                l5 = new Feature[0];
            }
            C2504a c2504a = new C2504a(l5.length);
            for (Feature feature : l5) {
                c2504a.put(feature.getName(), Long.valueOf(feature.J2()));
            }
            for (Feature feature2 : featureArr) {
                Long l6 = (Long) c2504a.get(feature2.getName());
                if (l6 == null || l6.longValue() < feature2.J2()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    private final void d(ConnectionResult connectionResult) {
        Iterator it = this.f23879k.iterator();
        while (it.hasNext()) {
            ((b0) it.next()).c(this.f23877i, connectionResult, AbstractC2544i.a(connectionResult, ConnectionResult.f12638f) ? this.f23876h.e() : null);
        }
        this.f23879k.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Status status) {
        AbstractC2546k.d(this.f23887s.f23972n);
        h(status, null, false);
    }

    private final void h(Status status, Exception exc, boolean z5) {
        AbstractC2546k.d(this.f23887s.f23972n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f23875g.iterator();
        while (it.hasNext()) {
            a0 a0Var = (a0) it.next();
            if (!z5 || a0Var.f23933a == 2) {
                if (status != null) {
                    a0Var.a(status);
                } else {
                    a0Var.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void i() {
        ArrayList arrayList = new ArrayList(this.f23875g);
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            a0 a0Var = (a0) arrayList.get(i5);
            if (!this.f23876h.i()) {
                return;
            }
            if (p(a0Var)) {
                this.f23875g.remove(a0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        E();
        d(ConnectionResult.f12638f);
        o();
        Iterator it = this.f23880l.values().iterator();
        while (it.hasNext()) {
            AbstractC2468O abstractC2468O = (AbstractC2468O) it.next();
            if (c(abstractC2468O.f23912a.b()) != null) {
                it.remove();
            } else {
                try {
                    abstractC2468O.f23912a.c(this.f23876h, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    f(3);
                    this.f23876h.c("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e5) {
                    e = e5;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e6) {
                    e = e6;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        i();
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(int i5) {
        E();
        this.f23883o = true;
        this.f23878j.e(i5, this.f23876h.m());
        C2475b c2475b = this.f23877i;
        C2479f c2479f = this.f23887s;
        c2479f.f23972n.sendMessageDelayed(Message.obtain(c2479f.f23972n, 9, c2475b), 5000L);
        C2475b c2475b2 = this.f23877i;
        C2479f c2479f2 = this.f23887s;
        c2479f2.f23972n.sendMessageDelayed(Message.obtain(c2479f2.f23972n, 11, c2475b2), 120000L);
        this.f23887s.f23965g.c();
        Iterator it = this.f23880l.values().iterator();
        while (it.hasNext()) {
            ((AbstractC2468O) it.next()).f23914c.run();
        }
    }

    private final void m() {
        this.f23887s.f23972n.removeMessages(12, this.f23877i);
        C2475b c2475b = this.f23877i;
        C2479f c2479f = this.f23887s;
        c2479f.f23972n.sendMessageDelayed(c2479f.f23972n.obtainMessage(12, c2475b), this.f23887s.f23959a);
    }

    private final void n(a0 a0Var) {
        a0Var.d(this.f23878j, a());
        try {
            a0Var.c(this);
        } catch (DeadObjectException unused) {
            f(1);
            this.f23876h.c("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void o() {
        if (this.f23883o) {
            C2479f c2479f = this.f23887s;
            c2479f.f23972n.removeMessages(11, this.f23877i);
            C2479f c2479f2 = this.f23887s;
            c2479f2.f23972n.removeMessages(9, this.f23877i);
            this.f23883o = false;
        }
    }

    private final boolean p(a0 a0Var) {
        if (!(a0Var instanceof AbstractC2463J)) {
            n(a0Var);
            return true;
        }
        AbstractC2463J abstractC2463J = (AbstractC2463J) a0Var;
        Feature c5 = c(abstractC2463J.g(this));
        if (c5 == null) {
            n(a0Var);
            return true;
        }
        Log.w("GoogleApiManager", this.f23876h.getClass().getName() + " could not execute call because it requires feature (" + c5.getName() + ", " + c5.J2() + ").");
        if (!this.f23887s.f23973o || !abstractC2463J.f(this)) {
            abstractC2463J.b(new w3.j(c5));
            return true;
        }
        C2458E c2458e = new C2458E(this.f23877i, c5, null);
        int indexOf = this.f23884p.indexOf(c2458e);
        if (indexOf >= 0) {
            C2458E c2458e2 = (C2458E) this.f23884p.get(indexOf);
            this.f23887s.f23972n.removeMessages(15, c2458e2);
            C2479f c2479f = this.f23887s;
            c2479f.f23972n.sendMessageDelayed(Message.obtain(c2479f.f23972n, 15, c2458e2), 5000L);
            return false;
        }
        this.f23884p.add(c2458e);
        C2479f c2479f2 = this.f23887s;
        c2479f2.f23972n.sendMessageDelayed(Message.obtain(c2479f2.f23972n, 15, c2458e), 5000L);
        C2479f c2479f3 = this.f23887s;
        c2479f3.f23972n.sendMessageDelayed(Message.obtain(c2479f3.f23972n, 16, c2458e), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (q(connectionResult)) {
            return false;
        }
        this.f23887s.f(connectionResult, this.f23881m);
        return false;
    }

    private final boolean q(ConnectionResult connectionResult) {
        synchronized (C2479f.f23956r) {
            try {
                C2479f c2479f = this.f23887s;
                if (c2479f.f23969k == null || !c2479f.f23970l.contains(this.f23877i)) {
                    return false;
                }
                this.f23887s.f23969k.s(connectionResult, this.f23881m);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean r(boolean z5) {
        AbstractC2546k.d(this.f23887s.f23972n);
        if (!this.f23876h.i() || !this.f23880l.isEmpty()) {
            return false;
        }
        if (!this.f23878j.g()) {
            this.f23876h.c("Timing out service connection.");
            return true;
        }
        if (!z5) {
            return false;
        }
        m();
        return false;
    }

    public final void E() {
        AbstractC2546k.d(this.f23887s.f23972n);
        this.f23885q = null;
    }

    public final void F() {
        AbstractC2546k.d(this.f23887s.f23972n);
        if (this.f23876h.i() || this.f23876h.d()) {
            return;
        }
        try {
            C2479f c2479f = this.f23887s;
            int b5 = c2479f.f23965g.b(c2479f.f23963e, this.f23876h);
            if (b5 == 0) {
                C2479f c2479f2 = this.f23887s;
                a.f fVar = this.f23876h;
                C2460G c2460g = new C2460G(c2479f2, fVar, this.f23877i);
                if (fVar.n()) {
                    ((BinderC2472T) AbstractC2546k.l(this.f23882n)).P1(c2460g);
                }
                try {
                    this.f23876h.f(c2460g);
                    return;
                } catch (SecurityException e5) {
                    I(new ConnectionResult(10), e5);
                    return;
                }
            }
            ConnectionResult connectionResult = new ConnectionResult(b5, null);
            Log.w("GoogleApiManager", "The service for " + this.f23876h.getClass().getName() + " is not available: " + connectionResult.toString());
            I(connectionResult, null);
        } catch (IllegalStateException e6) {
            I(new ConnectionResult(10), e6);
        }
    }

    public final void G(a0 a0Var) {
        AbstractC2546k.d(this.f23887s.f23972n);
        if (this.f23876h.i()) {
            if (p(a0Var)) {
                m();
                return;
            } else {
                this.f23875g.add(a0Var);
                return;
            }
        }
        this.f23875g.add(a0Var);
        ConnectionResult connectionResult = this.f23885q;
        if (connectionResult == null || !connectionResult.M2()) {
            F();
        } else {
            I(this.f23885q, null);
        }
    }

    final void H() {
        this.f23886r++;
    }

    public final void I(ConnectionResult connectionResult, Exception exc) {
        AbstractC2546k.d(this.f23887s.f23972n);
        BinderC2472T binderC2472T = this.f23882n;
        if (binderC2472T != null) {
            binderC2472T.Q1();
        }
        E();
        this.f23887s.f23965g.c();
        d(connectionResult);
        if ((this.f23876h instanceof B3.e) && connectionResult.J2() != 24) {
            this.f23887s.f23960b = true;
            C2479f c2479f = this.f23887s;
            c2479f.f23972n.sendMessageDelayed(c2479f.f23972n.obtainMessage(19), 300000L);
        }
        if (connectionResult.J2() == 4) {
            e(C2479f.f23955q);
            return;
        }
        if (connectionResult.J2() == 25) {
            e(C2479f.g(this.f23877i, connectionResult));
            return;
        }
        if (this.f23875g.isEmpty()) {
            this.f23885q = connectionResult;
            return;
        }
        if (exc != null) {
            AbstractC2546k.d(this.f23887s.f23972n);
            h(null, exc, false);
            return;
        }
        if (!this.f23887s.f23973o) {
            e(C2479f.g(this.f23877i, connectionResult));
            return;
        }
        h(C2479f.g(this.f23877i, connectionResult), null, true);
        if (this.f23875g.isEmpty() || q(connectionResult) || this.f23887s.f(connectionResult, this.f23881m)) {
            return;
        }
        if (connectionResult.J2() == 18) {
            this.f23883o = true;
        }
        if (!this.f23883o) {
            e(C2479f.g(this.f23877i, connectionResult));
            return;
        }
        C2479f c2479f2 = this.f23887s;
        c2479f2.f23972n.sendMessageDelayed(Message.obtain(c2479f2.f23972n, 9, this.f23877i), 5000L);
    }

    public final void J(ConnectionResult connectionResult) {
        AbstractC2546k.d(this.f23887s.f23972n);
        a.f fVar = this.f23876h;
        fVar.c("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(connectionResult));
        I(connectionResult, null);
    }

    public final void K(b0 b0Var) {
        AbstractC2546k.d(this.f23887s.f23972n);
        this.f23879k.add(b0Var);
    }

    public final void L() {
        AbstractC2546k.d(this.f23887s.f23972n);
        if (this.f23883o) {
            F();
        }
    }

    public final void M() {
        AbstractC2546k.d(this.f23887s.f23972n);
        e(C2479f.f23954p);
        this.f23878j.f();
        for (AbstractC2482i abstractC2482i : (AbstractC2482i[]) this.f23880l.keySet().toArray(new AbstractC2482i[0])) {
            G(new Z(abstractC2482i, new TaskCompletionSource()));
        }
        d(new ConnectionResult(4));
        if (this.f23876h.i()) {
            this.f23876h.h(new C2456C(this));
        }
    }

    public final void N() {
        AbstractC2546k.d(this.f23887s.f23972n);
        if (this.f23883o) {
            o();
            C2479f c2479f = this.f23887s;
            e(c2479f.f23964f.isGooglePlayServicesAvailable(c2479f.f23963e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f23876h.c("Timing out connection while resuming.");
        }
    }

    final boolean P() {
        return this.f23876h.i();
    }

    public final boolean a() {
        return this.f23876h.n();
    }

    public final boolean b() {
        return r(true);
    }

    @Override // x3.InterfaceC2478e
    public final void f(int i5) {
        if (Looper.myLooper() == this.f23887s.f23972n.getLooper()) {
            l(i5);
        } else {
            this.f23887s.f23972n.post(new RunnableC2454A(this, i5));
        }
    }

    @Override // x3.InterfaceC2483j
    public final void g(ConnectionResult connectionResult) {
        I(connectionResult, null);
    }

    @Override // x3.InterfaceC2478e
    public final void k(Bundle bundle) {
        if (Looper.myLooper() == this.f23887s.f23972n.getLooper()) {
            j();
        } else {
            this.f23887s.f23972n.post(new RunnableC2499z(this));
        }
    }

    public final int s() {
        return this.f23881m;
    }

    final int t() {
        return this.f23886r;
    }

    public final ConnectionResult u() {
        AbstractC2546k.d(this.f23887s.f23972n);
        return this.f23885q;
    }

    public final a.f w() {
        return this.f23876h;
    }

    public final Map y() {
        return this.f23880l;
    }
}
