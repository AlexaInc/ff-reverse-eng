package i3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import c3.g;
import e3.C1464a;
import e3.C1466c;
import f3.AbstractC1483a;
import j$.util.Objects;
import j3.AbstractC1626k;
import j3.InterfaceC1618c;
import j3.InterfaceC1619d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import k3.C1685a;
import k3.InterfaceC1686b;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private final Context f19334a;

    /* renamed from: b, reason: collision with root package name */
    private final c3.e f19335b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1619d f19336c;

    /* renamed from: d, reason: collision with root package name */
    private final x f19337d;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f19338e;

    /* renamed from: f, reason: collision with root package name */
    private final InterfaceC1686b f19339f;

    /* renamed from: g, reason: collision with root package name */
    private final InterfaceC1979a f19340g;

    /* renamed from: h, reason: collision with root package name */
    private final InterfaceC1979a f19341h;

    /* renamed from: i, reason: collision with root package name */
    private final InterfaceC1618c f19342i;

    public r(Context context, c3.e eVar, InterfaceC1619d interfaceC1619d, x xVar, Executor executor, InterfaceC1686b interfaceC1686b, InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2, InterfaceC1618c interfaceC1618c) {
        this.f19334a = context;
        this.f19335b = eVar;
        this.f19336c = interfaceC1619d;
        this.f19337d = xVar;
        this.f19338e = executor;
        this.f19339f = interfaceC1686b;
        this.f19340g = interfaceC1979a;
        this.f19341h = interfaceC1979a2;
        this.f19342i = interfaceC1618c;
    }

    public static /* synthetic */ Object b(r rVar, Iterable iterable, b3.p pVar, long j5) {
        rVar.f19336c.m2(iterable);
        rVar.f19336c.y0(pVar, rVar.f19340g.a() + j5);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.f19342i.a();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.f19336c.B(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, b3.p pVar, int i5) {
        rVar.f19337d.a(pVar, i5 + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, b3.p pVar, long j5) {
        rVar.f19336c.y0(pVar, rVar.f19340g.a() + j5);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            rVar.f19342i.b(((Integer) r0.getValue()).intValue(), C1466c.b.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final b3.p pVar, final int i5, Runnable runnable) {
        rVar.getClass();
        try {
            try {
                InterfaceC1686b interfaceC1686b = rVar.f19339f;
                final InterfaceC1619d interfaceC1619d = rVar.f19336c;
                Objects.requireNonNull(interfaceC1619d);
                interfaceC1686b.d(new InterfaceC1686b.a() { // from class: i3.i
                    @Override // k3.InterfaceC1686b.a
                    public final Object i() {
                        return Integer.valueOf(InterfaceC1619d.this.w());
                    }
                });
                if (rVar.k()) {
                    rVar.l(pVar, i5);
                } else {
                    rVar.f19339f.d(new InterfaceC1686b.a() { // from class: i3.j
                        @Override // k3.InterfaceC1686b.a
                        public final Object i() {
                            return r.f(r.this, pVar, i5);
                        }
                    });
                }
                runnable.run();
            } catch (C1685a unused) {
                rVar.f19337d.a(pVar, i5 + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    public b3.i j(c3.m mVar) {
        InterfaceC1686b interfaceC1686b = this.f19339f;
        final InterfaceC1618c interfaceC1618c = this.f19342i;
        Objects.requireNonNull(interfaceC1618c);
        return mVar.b(b3.i.a().i(this.f19340g.a()).o(this.f19341h.a()).n("GDT_CLIENT_METRICS").h(new b3.h(Z2.c.b("proto"), ((C1464a) interfaceC1686b.d(new InterfaceC1686b.a() { // from class: i3.h
            @Override // k3.InterfaceC1686b.a
            public final Object i() {
                return InterfaceC1618c.this.c();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f19334a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public c3.g l(final b3.p pVar, int i5) {
        c3.g a5;
        c3.m a6 = this.f19335b.a(pVar.b());
        c3.g e5 = c3.g.e(0L);
        final long j5 = 0;
        while (((Boolean) this.f19339f.d(new InterfaceC1686b.a() { // from class: i3.k
            @Override // k3.InterfaceC1686b.a
            public final Object i() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(r.this.f19336c.h2(pVar));
                return valueOf;
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f19339f.d(new InterfaceC1686b.a() { // from class: i3.l
                @Override // k3.InterfaceC1686b.a
                public final Object i() {
                    Iterable T12;
                    T12 = r.this.f19336c.T1(pVar);
                    return T12;
                }
            });
            if (!iterable.iterator().hasNext()) {
                return e5;
            }
            if (a6 == null) {
                AbstractC1483a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", pVar);
                a5 = c3.g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC1626k) it.next()).b());
                }
                if (pVar.e()) {
                    arrayList.add(j(a6));
                }
                a5 = a6.a(c3.f.a().b(arrayList).c(pVar.c()).a());
            }
            e5 = a5;
            if (e5.c() == g.a.TRANSIENT_ERROR) {
                final b3.p pVar2 = pVar;
                this.f19339f.d(new InterfaceC1686b.a() { // from class: i3.m
                    @Override // k3.InterfaceC1686b.a
                    public final Object i() {
                        return r.b(r.this, iterable, pVar2, j5);
                    }
                });
                this.f19337d.b(pVar2, i5 + 1, true);
                return e5;
            }
            b3.p pVar3 = pVar;
            this.f19339f.d(new InterfaceC1686b.a() { // from class: i3.n
                @Override // k3.InterfaceC1686b.a
                public final Object i() {
                    return r.e(r.this, iterable);
                }
            });
            if (e5.c() == g.a.OK) {
                long max = Math.max(j5, e5.b());
                if (pVar3.e()) {
                    this.f19339f.d(new InterfaceC1686b.a() { // from class: i3.o
                        @Override // k3.InterfaceC1686b.a
                        public final Object i() {
                            return r.c(r.this);
                        }
                    });
                }
                j5 = max;
            } else if (e5.c() == g.a.INVALID_PAYLOAD) {
                final HashMap hashMap = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String n5 = ((AbstractC1626k) it2.next()).b().n();
                    if (hashMap.containsKey(n5)) {
                        hashMap.put(n5, Integer.valueOf(((Integer) hashMap.get(n5)).intValue() + 1));
                    } else {
                        hashMap.put(n5, 1);
                    }
                }
                this.f19339f.d(new InterfaceC1686b.a() { // from class: i3.p
                    @Override // k3.InterfaceC1686b.a
                    public final Object i() {
                        return r.h(r.this, hashMap);
                    }
                });
            }
            pVar = pVar3;
        }
        final b3.p pVar4 = pVar;
        this.f19339f.d(new InterfaceC1686b.a() { // from class: i3.q
            @Override // k3.InterfaceC1686b.a
            public final Object i() {
                return r.g(r.this, pVar4, j5);
            }
        });
        return e5;
    }

    public void m(final b3.p pVar, final int i5, final Runnable runnable) {
        this.f19338e.execute(new Runnable() { // from class: i3.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(r.this, pVar, i5, runnable);
            }
        });
    }
}
