package Q0;

import P0.AbstractC0299u;
import P0.C0289j;
import Q0.X;
import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* renamed from: Q0.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0319t implements X0.a {

    /* renamed from: l, reason: collision with root package name */
    private static final String f2079l = AbstractC0299u.i("Processor");

    /* renamed from: b, reason: collision with root package name */
    private Context f2081b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.work.a f2082c;

    /* renamed from: d, reason: collision with root package name */
    private a1.c f2083d;

    /* renamed from: e, reason: collision with root package name */
    private WorkDatabase f2084e;

    /* renamed from: g, reason: collision with root package name */
    private Map f2086g = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private Map f2085f = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    private Set f2088i = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    private final List f2089j = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    private PowerManager.WakeLock f2080a = null;

    /* renamed from: k, reason: collision with root package name */
    private final Object f2090k = new Object();

    /* renamed from: h, reason: collision with root package name */
    private Map f2087h = new HashMap();

    public C0319t(Context context, androidx.work.a aVar, a1.c cVar, WorkDatabase workDatabase) {
        this.f2081b = context;
        this.f2082c = aVar;
        this.f2083d = cVar;
        this.f2084e = workDatabase;
    }

    public static /* synthetic */ Y0.w b(C0319t c0319t, ArrayList arrayList, String str) {
        arrayList.addAll(c0319t.f2084e.L().a(str));
        return c0319t.f2084e.K().r(str);
    }

    public static /* synthetic */ void c(C0319t c0319t, Y0.n nVar, boolean z5) {
        synchronized (c0319t.f2090k) {
            try {
                Iterator it = c0319t.f2089j.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0306f) it.next()).a(nVar, z5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void d(C0319t c0319t, Y4.d dVar, X x5) {
        boolean z5;
        c0319t.getClass();
        try {
            z5 = ((Boolean) dVar.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            z5 = true;
        }
        c0319t.l(x5, z5);
    }

    private X f(String str) {
        X x5 = (X) this.f2085f.remove(str);
        boolean z5 = x5 != null;
        if (!z5) {
            x5 = (X) this.f2086g.remove(str);
        }
        this.f2087h.remove(str);
        if (z5) {
            r();
        }
        return x5;
    }

    private X h(String str) {
        X x5 = (X) this.f2085f.get(str);
        return x5 == null ? (X) this.f2086g.get(str) : x5;
    }

    private static boolean i(String str, X x5, int i5) {
        if (x5 == null) {
            AbstractC0299u.e().a(f2079l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        x5.o(i5);
        AbstractC0299u.e().a(f2079l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    private void l(X x5, boolean z5) {
        synchronized (this.f2090k) {
            try {
                Y0.n l5 = x5.l();
                String b5 = l5.b();
                if (h(b5) == x5) {
                    f(b5);
                }
                AbstractC0299u.e().a(f2079l, getClass().getSimpleName() + " " + b5 + " executed; reschedule = " + z5);
                Iterator it = this.f2089j.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0306f) it.next()).a(l5, z5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n(final Y0.n nVar, final boolean z5) {
        this.f2083d.b().execute(new Runnable() { // from class: Q0.s
            @Override // java.lang.Runnable
            public final void run() {
                C0319t.c(C0319t.this, nVar, z5);
            }
        });
    }

    private void r() {
        synchronized (this.f2090k) {
            try {
                if (this.f2085f.isEmpty()) {
                    try {
                        this.f2081b.startService(androidx.work.impl.foreground.a.g(this.f2081b));
                    } catch (Throwable th) {
                        AbstractC0299u.e().d(f2079l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f2080a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f2080a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // X0.a
    public void a(String str, C0289j c0289j) {
        synchronized (this.f2090k) {
            try {
                AbstractC0299u.e().f(f2079l, "Moving WorkSpec (" + str + ") to the foreground");
                X x5 = (X) this.f2086g.remove(str);
                if (x5 != null) {
                    if (this.f2080a == null) {
                        PowerManager.WakeLock b5 = Z0.E.b(this.f2081b, "ProcessorForegroundLck");
                        this.f2080a = b5;
                        b5.acquire();
                    }
                    this.f2085f.put(str, x5);
                    androidx.core.content.b.r(this.f2081b, androidx.work.impl.foreground.a.f(this.f2081b, x5.l(), c0289j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(InterfaceC0306f interfaceC0306f) {
        synchronized (this.f2090k) {
            this.f2089j.add(interfaceC0306f);
        }
    }

    public Y0.w g(String str) {
        synchronized (this.f2090k) {
            try {
                X h5 = h(str);
                if (h5 == null) {
                    return null;
                }
                return h5.m();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean j(String str) {
        boolean contains;
        synchronized (this.f2090k) {
            contains = this.f2088i.contains(str);
        }
        return contains;
    }

    public boolean k(String str) {
        boolean z5;
        synchronized (this.f2090k) {
            z5 = h(str) != null;
        }
        return z5;
    }

    public void m(InterfaceC0306f interfaceC0306f) {
        synchronized (this.f2090k) {
            this.f2089j.remove(interfaceC0306f);
        }
    }

    public boolean o(C0324y c0324y) {
        return p(c0324y, null);
    }

    public boolean p(C0324y c0324y, WorkerParameters.a aVar) {
        Throwable th;
        Y0.n a5 = c0324y.a();
        final String b5 = a5.b();
        final ArrayList arrayList = new ArrayList();
        Y0.w wVar = (Y0.w) this.f2084e.B(new Callable() { // from class: Q0.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0319t.b(C0319t.this, arrayList, b5);
            }
        });
        if (wVar == null) {
            AbstractC0299u.e().k(f2079l, "Didn't find WorkSpec for id " + a5);
            n(a5, false);
            return false;
        }
        synchronized (this.f2090k) {
            try {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
            try {
                if (k(b5)) {
                    Set set = (Set) this.f2087h.get(b5);
                    if (((C0324y) set.iterator().next()).a().a() == a5.a()) {
                        set.add(c0324y);
                        AbstractC0299u.e().a(f2079l, "Work " + a5 + " is already enqueued for processing");
                    } else {
                        n(a5, false);
                    }
                    return false;
                }
                if (wVar.f() != a5.a()) {
                    n(a5, false);
                    return false;
                }
                final X a6 = new X.a(this.f2081b, this.f2082c, this.f2083d, this, this.f2084e, wVar, arrayList).k(aVar).a();
                final Y4.d q5 = a6.q();
                q5.a(new Runnable() { // from class: Q0.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0319t.d(C0319t.this, q5, a6);
                    }
                }, this.f2083d.b());
                this.f2086g.put(b5, a6);
                HashSet hashSet = new HashSet();
                hashSet.add(c0324y);
                this.f2087h.put(b5, hashSet);
                AbstractC0299u.e().a(f2079l, getClass().getSimpleName() + ": processing " + a5);
                return true;
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
    }

    public boolean q(String str, int i5) {
        X f5;
        synchronized (this.f2090k) {
            AbstractC0299u.e().a(f2079l, "Processor cancelling " + str);
            this.f2088i.add(str);
            f5 = f(str);
        }
        return i(str, f5, i5);
    }

    public boolean s(C0324y c0324y, int i5) {
        X f5;
        String b5 = c0324y.a().b();
        synchronized (this.f2090k) {
            f5 = f(b5);
        }
        return i(b5, f5, i5);
    }

    public boolean t(C0324y c0324y, int i5) {
        String b5 = c0324y.a().b();
        synchronized (this.f2090k) {
            try {
                if (this.f2085f.get(b5) == null) {
                    Set set = (Set) this.f2087h.get(b5);
                    if (set != null && set.contains(c0324y)) {
                        return i(b5, f(b5), i5);
                    }
                    return false;
                }
                AbstractC0299u.e().a(f2079l, "Ignored stopWork. WorkerWrapper " + b5 + " is in foreground");
                return false;
            } finally {
            }
        }
    }
}
