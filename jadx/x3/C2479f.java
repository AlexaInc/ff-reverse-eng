package x3;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0817c;
import com.google.android.gms.common.internal.AbstractC0818d;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import z3.AbstractC2546k;
import z3.C2547l;

/* renamed from: x3.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2479f implements Handler.Callback {

    /* renamed from: s, reason: collision with root package name */
    private static C2479f f23957s;

    /* renamed from: c, reason: collision with root package name */
    private TelemetryData f23961c;

    /* renamed from: d, reason: collision with root package name */
    private z3.o f23962d;

    /* renamed from: e, reason: collision with root package name */
    private final Context f23963e;

    /* renamed from: f, reason: collision with root package name */
    private final GoogleApiAvailability f23964f;

    /* renamed from: g, reason: collision with root package name */
    private final z3.u f23965g;

    /* renamed from: n, reason: collision with root package name */
    private final Handler f23972n;

    /* renamed from: o, reason: collision with root package name */
    private volatile boolean f23973o;

    /* renamed from: p, reason: collision with root package name */
    public static final Status f23954p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* renamed from: q, reason: collision with root package name */
    private static final Status f23955q = new Status(4, "The user must be signed in to make this API call.");

    /* renamed from: r, reason: collision with root package name */
    private static final Object f23956r = new Object();

    /* renamed from: t, reason: collision with root package name */
    private static volatile boolean f23958t = false;

    /* renamed from: a, reason: collision with root package name */
    private long f23959a = 10000;

    /* renamed from: b, reason: collision with root package name */
    private boolean f23960b = false;

    /* renamed from: h, reason: collision with root package name */
    private final AtomicInteger f23966h = new AtomicInteger(1);

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f23967i = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    private final Map f23968j = new ConcurrentHashMap(5, 0.75f, 1);

    /* renamed from: k, reason: collision with root package name */
    private C2495v f23969k = null;

    /* renamed from: l, reason: collision with root package name */
    private final Set f23970l = new y.b();

    /* renamed from: m, reason: collision with root package name */
    private final Set f23971m = new y.b();

    private C2479f(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.f23973o = true;
        this.f23963e = context;
        d4.g gVar = new d4.g(looper, this);
        this.f23972n = gVar;
        this.f23964f = googleApiAvailability;
        this.f23965g = new z3.u(googleApiAvailability);
        if (com.google.android.gms.common.util.i.a(context)) {
            this.f23973o = false;
        }
        gVar.sendMessage(gVar.obtainMessage(6));
    }

    public static void a() {
        synchronized (f23956r) {
            try {
                C2479f c2479f = f23957s;
                if (c2479f != null) {
                    c2479f.f23967i.incrementAndGet();
                    Handler handler = c2479f.f23972n;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status g(C2475b c2475b, ConnectionResult connectionResult) {
        return new Status(connectionResult, "API: " + c2475b.b() + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult));
    }

    private final C2457D h(GoogleApi googleApi) {
        Map map = this.f23968j;
        C2475b f5 = googleApi.f();
        C2457D c2457d = (C2457D) map.get(f5);
        if (c2457d == null) {
            c2457d = new C2457D(this, googleApi);
            this.f23968j.put(f5, c2457d);
        }
        if (c2457d.a()) {
            this.f23971m.add(f5);
        }
        c2457d.F();
        return c2457d;
    }

    private final z3.o i() {
        if (this.f23962d == null) {
            this.f23962d = z3.n.a(this.f23963e);
        }
        return this.f23962d;
    }

    private final void j() {
        TelemetryData telemetryData = this.f23961c;
        if (telemetryData != null) {
            if (telemetryData.I2() > 0 || e()) {
                i().b(telemetryData);
            }
            this.f23961c = null;
        }
    }

    private final void k(TaskCompletionSource taskCompletionSource, int i5, GoogleApi googleApi) {
        C2465L a5;
        if (i5 == 0 || (a5 = C2465L.a(this, i5, googleApi.f())) == null) {
            return;
        }
        Task a6 = taskCompletionSource.a();
        Handler handler = this.f23972n;
        Objects.requireNonNull(handler);
        a6.addOnCompleteListener(new ExecutorC2497x(handler), a5);
    }

    public static C2479f u() {
        C2479f c2479f;
        synchronized (f23956r) {
            AbstractC2546k.m(f23957s, "Must guarantee manager is non-null before using getInstance");
            c2479f = f23957s;
        }
        return c2479f;
    }

    public static C2479f v(Context context) {
        C2479f c2479f;
        synchronized (f23956r) {
            try {
                if (f23957s == null) {
                    f23957s = new C2479f(context.getApplicationContext(), AbstractC0818d.b().getLooper(), GoogleApiAvailability.getInstance());
                    if (f23958t) {
                        Handler handler = f23957s.f23972n;
                        Objects.requireNonNull(handler);
                        AbstractC0817c.n0(new ExecutorC2497x(handler));
                    }
                }
                c2479f = f23957s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2479f;
    }

    public final void C(GoogleApi googleApi, int i5, com.google.android.gms.common.api.internal.a aVar) {
        this.f23972n.sendMessage(this.f23972n.obtainMessage(4, new C2467N(new X(i5, aVar), this.f23967i.get(), googleApi)));
    }

    public final void D(GoogleApi googleApi, int i5, AbstractC2489p abstractC2489p, TaskCompletionSource taskCompletionSource, InterfaceC2487n interfaceC2487n) {
        k(taskCompletionSource, abstractC2489p.d(), googleApi);
        this.f23972n.sendMessage(this.f23972n.obtainMessage(4, new C2467N(new Y(i5, abstractC2489p, taskCompletionSource, interfaceC2487n), this.f23967i.get(), googleApi)));
    }

    final void E(MethodInvocation methodInvocation, int i5, long j5, int i6) {
        this.f23972n.sendMessage(this.f23972n.obtainMessage(18, new C2466M(methodInvocation, i5, j5, i6)));
    }

    public final void F(ConnectionResult connectionResult, int i5) {
        if (f(connectionResult, i5)) {
            return;
        }
        Handler handler = this.f23972n;
        handler.sendMessage(handler.obtainMessage(5, i5, 0, connectionResult));
    }

    public final void G() {
        Handler handler = this.f23972n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void H(GoogleApi googleApi) {
        Handler handler = this.f23972n;
        handler.sendMessage(handler.obtainMessage(7, googleApi));
    }

    public final void b(C2495v c2495v) {
        synchronized (f23956r) {
            try {
                if (this.f23969k != c2495v) {
                    this.f23969k = c2495v;
                    this.f23970l.clear();
                }
                this.f23970l.addAll(c2495v.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void c(C2495v c2495v) {
        synchronized (f23956r) {
            try {
                if (this.f23969k == c2495v) {
                    this.f23969k = null;
                    this.f23970l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean e() {
        if (this.f23960b) {
            return false;
        }
        RootTelemetryConfiguration a5 = C2547l.b().a();
        if (a5 != null && !a5.K2()) {
            return false;
        }
        int a6 = this.f23965g.a(this.f23963e, 203400000);
        return a6 == -1 || a6 == 0;
    }

    final boolean f(ConnectionResult connectionResult, int i5) {
        return this.f23964f.zah(this.f23963e, connectionResult, i5);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C2475b c2475b;
        C2475b c2475b2;
        C2475b c2475b3;
        C2475b c2475b4;
        C2475b c2475b5;
        int i5 = message.what;
        C2457D c2457d = null;
        switch (i5) {
            case 1:
                this.f23959a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f23972n.removeMessages(12);
                for (C2475b c2475b6 : this.f23968j.keySet()) {
                    Handler handler = this.f23972n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c2475b6), this.f23959a);
                }
                return true;
            case 2:
                b0 b0Var = (b0) message.obj;
                Iterator it = b0Var.b().iterator();
                while (true) {
                    if (it.hasNext()) {
                        C2475b c2475b7 = (C2475b) it.next();
                        C2457D c2457d2 = (C2457D) this.f23968j.get(c2475b7);
                        if (c2457d2 == null) {
                            b0Var.c(c2475b7, new ConnectionResult(13), null);
                        } else if (c2457d2.P()) {
                            b0Var.c(c2475b7, ConnectionResult.f12638f, c2457d2.w().e());
                        } else {
                            ConnectionResult u5 = c2457d2.u();
                            if (u5 != null) {
                                b0Var.c(c2475b7, u5, null);
                            } else {
                                c2457d2.K(b0Var);
                                c2457d2.F();
                            }
                        }
                    }
                }
                return true;
            case 3:
                for (C2457D c2457d3 : this.f23968j.values()) {
                    c2457d3.E();
                    c2457d3.F();
                }
                return true;
            case 4:
            case 8:
            case 13:
                C2467N c2467n = (C2467N) message.obj;
                C2457D c2457d4 = (C2457D) this.f23968j.get(c2467n.f23911c.f());
                if (c2457d4 == null) {
                    c2457d4 = h(c2467n.f23911c);
                }
                if (!c2457d4.a() || this.f23967i.get() == c2467n.f23910b) {
                    c2457d4.G(c2467n.f23909a);
                } else {
                    c2467n.f23909a.a(f23954p);
                    c2457d4.M();
                }
                return true;
            case 5:
                int i6 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it2 = this.f23968j.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        C2457D c2457d5 = (C2457D) it2.next();
                        if (c2457d5.s() == i6) {
                            c2457d = c2457d5;
                        }
                    }
                }
                if (c2457d == null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i6 + " while trying to fail enqueued calls.", new Exception());
                } else if (connectionResult.J2() == 13) {
                    c2457d.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f23964f.getErrorString(connectionResult.J2()) + ": " + connectionResult.K2()));
                } else {
                    c2475b = c2457d.f23877i;
                    c2457d.e(g(c2475b, connectionResult));
                }
                return true;
            case 6:
                if (this.f23963e.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C2476c.c((Application) this.f23963e.getApplicationContext());
                    ComponentCallbacks2C2476c.b().a(new C2498y(this));
                    if (!ComponentCallbacks2C2476c.b().e(true)) {
                        this.f23959a = 300000L;
                    }
                }
                return true;
            case 7:
                h((GoogleApi) message.obj);
                return true;
            case 9:
                if (this.f23968j.containsKey(message.obj)) {
                    ((C2457D) this.f23968j.get(message.obj)).L();
                }
                return true;
            case 10:
                Iterator it3 = this.f23971m.iterator();
                while (it3.hasNext()) {
                    C2457D c2457d6 = (C2457D) this.f23968j.remove((C2475b) it3.next());
                    if (c2457d6 != null) {
                        c2457d6.M();
                    }
                }
                this.f23971m.clear();
                return true;
            case 11:
                if (this.f23968j.containsKey(message.obj)) {
                    ((C2457D) this.f23968j.get(message.obj)).N();
                }
                return true;
            case 12:
                if (this.f23968j.containsKey(message.obj)) {
                    ((C2457D) this.f23968j.get(message.obj)).b();
                }
                return true;
            case 14:
                android.support.v4.media.session.b.a(message.obj);
                throw null;
            case 15:
                C2458E c2458e = (C2458E) message.obj;
                Map map = this.f23968j;
                c2475b2 = c2458e.f23888a;
                if (map.containsKey(c2475b2)) {
                    Map map2 = this.f23968j;
                    c2475b3 = c2458e.f23888a;
                    C2457D.C((C2457D) map2.get(c2475b3), c2458e);
                }
                return true;
            case 16:
                C2458E c2458e2 = (C2458E) message.obj;
                Map map3 = this.f23968j;
                c2475b4 = c2458e2.f23888a;
                if (map3.containsKey(c2475b4)) {
                    Map map4 = this.f23968j;
                    c2475b5 = c2458e2.f23888a;
                    C2457D.D((C2457D) map4.get(c2475b5), c2458e2);
                }
                return true;
            case 17:
                j();
                return true;
            case 18:
                C2466M c2466m = (C2466M) message.obj;
                if (c2466m.f23907c == 0) {
                    i().b(new TelemetryData(c2466m.f23906b, Arrays.asList(c2466m.f23905a)));
                } else {
                    TelemetryData telemetryData = this.f23961c;
                    if (telemetryData != null) {
                        List J22 = telemetryData.J2();
                        if (telemetryData.I2() != c2466m.f23906b || (J22 != null && J22.size() >= c2466m.f23908d)) {
                            this.f23972n.removeMessages(17);
                            j();
                        } else {
                            this.f23961c.K2(c2466m.f23905a);
                        }
                    }
                    if (this.f23961c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c2466m.f23905a);
                        this.f23961c = new TelemetryData(c2466m.f23906b, arrayList);
                        Handler handler2 = this.f23972n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), c2466m.f23907c);
                    }
                }
                return true;
            case 19:
                this.f23960b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i5);
                return false;
        }
    }

    public final int l() {
        return this.f23966h.getAndIncrement();
    }

    final C2457D t(C2475b c2475b) {
        return (C2457D) this.f23968j.get(c2475b);
    }

    public final Task x(Iterable iterable) {
        b0 b0Var = new b0(iterable);
        this.f23972n.sendMessage(this.f23972n.obtainMessage(2, b0Var));
        return b0Var.a();
    }
}
