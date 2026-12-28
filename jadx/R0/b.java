package R0;

import O7.r0;
import P0.AbstractC0299u;
import P0.C0283d;
import P0.G;
import P0.L;
import Q0.A;
import Q0.AbstractC0325z;
import Q0.C0319t;
import Q0.C0324y;
import Q0.InterfaceC0306f;
import Q0.InterfaceC0321v;
import Q0.M;
import U0.b;
import U0.f;
import U0.k;
import U0.l;
import W0.o;
import Y0.n;
import Y0.w;
import Y0.z;
import Z0.B;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b implements InterfaceC0306f, InterfaceC0321v, f {

    /* renamed from: x, reason: collision with root package name */
    private static final String f2177x = AbstractC0299u.i("GreedyScheduler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f2178a;

    /* renamed from: c, reason: collision with root package name */
    private R0.a f2180c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2181d;

    /* renamed from: g, reason: collision with root package name */
    private final C0319t f2184g;

    /* renamed from: h, reason: collision with root package name */
    private final M f2185h;

    /* renamed from: i, reason: collision with root package name */
    private final androidx.work.a f2186i;

    /* renamed from: k, reason: collision with root package name */
    Boolean f2188k;

    /* renamed from: l, reason: collision with root package name */
    private final k f2189l;

    /* renamed from: v, reason: collision with root package name */
    private final a1.c f2190v;

    /* renamed from: w, reason: collision with root package name */
    private final d f2191w;

    /* renamed from: b, reason: collision with root package name */
    private final Map f2179b = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final Object f2182e = new Object();

    /* renamed from: f, reason: collision with root package name */
    private final A f2183f = AbstractC0325z.b();

    /* renamed from: j, reason: collision with root package name */
    private final Map f2187j = new HashMap();

    /* renamed from: R0.b$b, reason: collision with other inner class name */
    private static class C0043b {

        /* renamed from: a, reason: collision with root package name */
        final int f2192a;

        /* renamed from: b, reason: collision with root package name */
        final long f2193b;

        private C0043b(int i5, long j5) {
            this.f2192a = i5;
            this.f2193b = j5;
        }
    }

    public b(Context context, androidx.work.a aVar, o oVar, C0319t c0319t, M m5, a1.c cVar) {
        this.f2178a = context;
        G k5 = aVar.k();
        this.f2180c = new R0.a(this, k5, aVar.a());
        this.f2191w = new d(k5, m5);
        this.f2190v = cVar;
        this.f2189l = new k(oVar);
        this.f2186i = aVar;
        this.f2184g = c0319t;
        this.f2185h = m5;
    }

    private void f() {
        this.f2188k = Boolean.valueOf(B.b(this.f2178a, this.f2186i));
    }

    private void g() {
        if (this.f2181d) {
            return;
        }
        this.f2184g.e(this);
        this.f2181d = true;
    }

    private void h(n nVar) {
        r0 r0Var;
        synchronized (this.f2182e) {
            r0Var = (r0) this.f2179b.remove(nVar);
        }
        if (r0Var != null) {
            AbstractC0299u.e().a(f2177x, "Stopping tracking for " + nVar);
            r0Var.c((CancellationException) null);
        }
    }

    private long i(w wVar) {
        long max;
        synchronized (this.f2182e) {
            try {
                n a5 = z.a(wVar);
                C0043b c0043b = (C0043b) this.f2187j.get(a5);
                if (c0043b == null) {
                    c0043b = new C0043b(wVar.f3468k, this.f2186i.a().a());
                    this.f2187j.put(a5, c0043b);
                }
                max = c0043b.f2193b + (Math.max((wVar.f3468k - c0043b.f2192a) - 5, 0) * 30000);
            } catch (Throwable th) {
                throw th;
            }
        }
        return max;
    }

    @Override // Q0.InterfaceC0306f
    public void a(n nVar, boolean z5) {
        C0324y d5 = this.f2183f.d(nVar);
        if (d5 != null) {
            this.f2191w.b(d5);
        }
        h(nVar);
        if (z5) {
            return;
        }
        synchronized (this.f2182e) {
            this.f2187j.remove(nVar);
        }
    }

    @Override // Q0.InterfaceC0321v
    public boolean b() {
        return false;
    }

    @Override // Q0.InterfaceC0321v
    public void c(String str) {
        if (this.f2188k == null) {
            f();
        }
        if (!this.f2188k.booleanValue()) {
            AbstractC0299u.e().f(f2177x, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        AbstractC0299u.e().a(f2177x, "Cancelling work ID " + str);
        R0.a aVar = this.f2180c;
        if (aVar != null) {
            aVar.b(str);
        }
        for (C0324y c0324y : this.f2183f.remove(str)) {
            this.f2191w.b(c0324y);
            this.f2185h.b(c0324y);
        }
    }

    @Override // Q0.InterfaceC0321v
    public void d(w... wVarArr) {
        if (this.f2188k == null) {
            f();
        }
        if (!this.f2188k.booleanValue()) {
            AbstractC0299u.e().f(f2177x, "Ignoring schedule request in a secondary process");
            return;
        }
        g();
        HashSet<w> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (w wVar : wVarArr) {
            if (!this.f2183f.b(z.a(wVar))) {
                long max = Math.max(wVar.c(), i(wVar));
                long a5 = this.f2186i.a().a();
                if (wVar.f3459b == L.ENQUEUED) {
                    if (a5 < max) {
                        R0.a aVar = this.f2180c;
                        if (aVar != null) {
                            aVar.a(wVar, max);
                        }
                    } else if (wVar.l()) {
                        C0283d c0283d = wVar.f3467j;
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 >= 23 && c0283d.j()) {
                            AbstractC0299u.e().a(f2177x, "Ignoring " + wVar + ". Requires device idle.");
                        } else if (i5 < 24 || !c0283d.g()) {
                            hashSet.add(wVar);
                            hashSet2.add(wVar.f3458a);
                        } else {
                            AbstractC0299u.e().a(f2177x, "Ignoring " + wVar + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.f2183f.b(z.a(wVar))) {
                        AbstractC0299u.e().a(f2177x, "Starting work for " + wVar.f3458a);
                        C0324y c5 = this.f2183f.c(wVar);
                        this.f2191w.c(c5);
                        this.f2185h.a(c5);
                    }
                }
            }
        }
        synchronized (this.f2182e) {
            try {
                if (!hashSet.isEmpty()) {
                    AbstractC0299u.e().a(f2177x, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (w wVar2 : hashSet) {
                        n a6 = z.a(wVar2);
                        if (!this.f2179b.containsKey(a6)) {
                            this.f2179b.put(a6, l.c(this.f2189l, wVar2, this.f2190v.a(), this));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // U0.f
    public void e(w wVar, U0.b bVar) {
        n a5 = z.a(wVar);
        if (bVar instanceof b.a) {
            if (this.f2183f.b(a5)) {
                return;
            }
            AbstractC0299u.e().a(f2177x, "Constraints met: Scheduling work ID " + a5);
            C0324y a6 = this.f2183f.a(a5);
            this.f2191w.c(a6);
            this.f2185h.a(a6);
            return;
        }
        AbstractC0299u.e().a(f2177x, "Constraints not met: Cancelling work ID " + a5);
        C0324y d5 = this.f2183f.d(a5);
        if (d5 != null) {
            this.f2191w.b(d5);
            this.f2185h.e(d5, ((b.C0053b) bVar).a());
        }
    }
}
