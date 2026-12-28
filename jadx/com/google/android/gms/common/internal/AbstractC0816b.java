package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import z3.AbstractC2546k;
import z3.C2547l;
import z3.H;
import z3.InterfaceC2542g;

/* renamed from: com.google.android.gms.common.internal.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0816b {

    /* renamed from: A, reason: collision with root package name */
    private ConnectionResult f12859A;

    /* renamed from: B, reason: collision with root package name */
    private boolean f12860B;

    /* renamed from: C, reason: collision with root package name */
    private volatile zzj f12861C;

    /* renamed from: D, reason: collision with root package name */
    protected AtomicInteger f12862D;

    /* renamed from: a, reason: collision with root package name */
    private int f12863a;

    /* renamed from: b, reason: collision with root package name */
    private long f12864b;

    /* renamed from: c, reason: collision with root package name */
    private long f12865c;

    /* renamed from: d, reason: collision with root package name */
    private int f12866d;

    /* renamed from: e, reason: collision with root package name */
    private long f12867e;

    /* renamed from: f, reason: collision with root package name */
    private volatile String f12868f;

    /* renamed from: g, reason: collision with root package name */
    D f12869g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f12870h;

    /* renamed from: i, reason: collision with root package name */
    private final Looper f12871i;

    /* renamed from: j, reason: collision with root package name */
    private final AbstractC0818d f12872j;

    /* renamed from: k, reason: collision with root package name */
    private final GoogleApiAvailabilityLight f12873k;

    /* renamed from: l, reason: collision with root package name */
    final Handler f12874l;

    /* renamed from: m, reason: collision with root package name */
    private final Object f12875m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f12876n;

    /* renamed from: o, reason: collision with root package name */
    private InterfaceC2542g f12877o;

    /* renamed from: p, reason: collision with root package name */
    protected c f12878p;

    /* renamed from: q, reason: collision with root package name */
    private IInterface f12879q;

    /* renamed from: r, reason: collision with root package name */
    private final ArrayList f12880r;

    /* renamed from: s, reason: collision with root package name */
    private u f12881s;

    /* renamed from: t, reason: collision with root package name */
    private int f12882t;

    /* renamed from: u, reason: collision with root package name */
    private final a f12883u;

    /* renamed from: v, reason: collision with root package name */
    private final InterfaceC0186b f12884v;

    /* renamed from: w, reason: collision with root package name */
    private final int f12885w;

    /* renamed from: x, reason: collision with root package name */
    private final String f12886x;

    /* renamed from: y, reason: collision with root package name */
    private volatile String f12887y;

    /* renamed from: z, reason: collision with root package name */
    private volatile I3.a f12888z;

    /* renamed from: F, reason: collision with root package name */
    private static final Feature[] f12858F = new Feature[0];

    /* renamed from: E, reason: collision with root package name */
    public static final String[] f12857E = {"service_esmobile", "service_googleme"};

    /* renamed from: com.google.android.gms.common.internal.b$a */
    public interface a {
        void f(int i5);

        void k(Bundle bundle);
    }

    /* renamed from: com.google.android.gms.common.internal.b$b, reason: collision with other inner class name */
    public interface InterfaceC0186b {
        void g(ConnectionResult connectionResult);
    }

    /* renamed from: com.google.android.gms.common.internal.b$c */
    public interface c {
        void a(ConnectionResult connectionResult);
    }

    /* renamed from: com.google.android.gms.common.internal.b$d */
    protected class d implements c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0816b f12889a;

        public d(AbstractC0816b abstractC0816b) {
            Objects.requireNonNull(abstractC0816b);
            this.f12889a = abstractC0816b;
        }

        @Override // com.google.android.gms.common.internal.AbstractC0816b.c
        public final void a(ConnectionResult connectionResult) {
            if (connectionResult.N2()) {
                AbstractC0816b abstractC0816b = this.f12889a;
                abstractC0816b.b(null, abstractC0816b.C());
            } else {
                AbstractC0816b abstractC0816b2 = this.f12889a;
                if (abstractC0816b2.f0() != null) {
                    abstractC0816b2.f0().g(connectionResult);
                }
            }
        }
    }

    /* renamed from: com.google.android.gms.common.internal.b$e */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected AbstractC0816b(android.content.Context r10, android.os.Looper r11, int r12, com.google.android.gms.common.internal.AbstractC0816b.a r13, com.google.android.gms.common.internal.AbstractC0816b.InterfaceC0186b r14, java.lang.String r15) {
        /*
            r9 = this;
            com.google.android.gms.common.internal.d r3 = com.google.android.gms.common.internal.AbstractC0818d.a(r10)
            com.google.android.gms.common.GoogleApiAvailabilityLight r4 = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance()
            z3.AbstractC2546k.l(r13)
            z3.AbstractC2546k.l(r14)
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.AbstractC0816b.<init>(android.content.Context, android.os.Looper, int, com.google.android.gms.common.internal.b$a, com.google.android.gms.common.internal.b$b, java.lang.String):void");
    }

    private final void j0(int i5, IInterface iInterface) {
        D d5;
        AbstractC2546k.a((i5 == 4) == (iInterface != null));
        synchronized (this.f12875m) {
            try {
                this.f12882t = i5;
                this.f12879q = iInterface;
                Bundle bundle = null;
                if (i5 == 1) {
                    u uVar = this.f12881s;
                    if (uVar != null) {
                        AbstractC0818d abstractC0818d = this.f12872j;
                        String a5 = this.f12869g.a();
                        AbstractC2546k.l(a5);
                        abstractC0818d.d(a5, this.f12869g.b(), 4225, uVar, U(), this.f12869g.c());
                        this.f12881s = null;
                    }
                } else if (i5 == 2 || i5 == 3) {
                    u uVar2 = this.f12881s;
                    if (uVar2 != null && (d5 = this.f12869g) != null) {
                        String a6 = d5.a();
                        String b5 = d5.b();
                        StringBuilder sb = new StringBuilder(String.valueOf(a6).length() + 70 + String.valueOf(b5).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(a6);
                        sb.append(" on ");
                        sb.append(b5);
                        Log.e("GmsClient", sb.toString());
                        AbstractC0818d abstractC0818d2 = this.f12872j;
                        String a7 = this.f12869g.a();
                        AbstractC2546k.l(a7);
                        abstractC0818d2.d(a7, this.f12869g.b(), 4225, uVar2, U(), this.f12869g.c());
                        this.f12862D.incrementAndGet();
                    }
                    u uVar3 = new u(this, this.f12862D.get());
                    this.f12881s = uVar3;
                    D d6 = (this.f12882t != 3 || B() == null) ? new D(G(), F(), false, 4225, I()) : new D(y().getPackageName(), B(), true, 4225, false);
                    this.f12869g = d6;
                    if (d6.c() && k() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f12869g.a())));
                    }
                    AbstractC0818d abstractC0818d3 = this.f12872j;
                    String a8 = this.f12869g.a();
                    AbstractC2546k.l(a8);
                    ConnectionResult c5 = abstractC0818d3.c(new H(a8, this.f12869g.b(), 4225, this.f12869g.c()), uVar3, U(), w());
                    if (!c5.N2()) {
                        String a9 = this.f12869g.a();
                        String b6 = this.f12869g.b();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(a9).length() + 34 + String.valueOf(b6).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(a9);
                        sb2.append(" on ");
                        sb2.append(b6);
                        Log.w("GmsClient", sb2.toString());
                        int J22 = c5.J2() == -1 ? 16 : c5.J2();
                        if (c5.L2() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c5.L2());
                        }
                        V(J22, bundle, this.f12862D.get());
                    }
                } else if (i5 == 4) {
                    AbstractC2546k.l(iInterface);
                    K(iInterface);
                }
            } finally {
            }
        }
    }

    protected Bundle A() {
        return new Bundle();
    }

    protected String B() {
        return null;
    }

    protected Set C() {
        return Collections.EMPTY_SET;
    }

    public final IInterface D() {
        IInterface iInterface;
        synchronized (this.f12875m) {
            try {
                if (this.f12882t == 5) {
                    throw new DeadObjectException();
                }
                r();
                IInterface iInterface2 = this.f12879q;
                AbstractC2546k.m(iInterface2, "Client is connected but service is null");
                iInterface = iInterface2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    protected abstract String E();

    protected abstract String F();

    protected String G() {
        return "com.google.android.gms";
    }

    public ConnectionTelemetryConfiguration H() {
        zzj zzjVar = this.f12861C;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f12943d;
    }

    protected boolean I() {
        return k() >= 211700000;
    }

    public boolean J() {
        return this.f12861C != null;
    }

    protected void K(IInterface iInterface) {
        this.f12865c = System.currentTimeMillis();
    }

    protected void L(ConnectionResult connectionResult) {
        this.f12866d = connectionResult.J2();
        this.f12867e = System.currentTimeMillis();
    }

    protected void M(int i5) {
        this.f12863a = i5;
        this.f12864b = System.currentTimeMillis();
    }

    protected void N(int i5, IBinder iBinder, Bundle bundle, int i6) {
        v vVar = new v(this, i5, iBinder, bundle);
        Handler handler = this.f12874l;
        handler.sendMessage(handler.obtainMessage(1, i6, -1, vVar));
    }

    public boolean O() {
        return false;
    }

    public void P(I3.a aVar) {
        this.f12888z = aVar;
    }

    public void Q(String str) {
        this.f12887y = str;
    }

    public void R(int i5) {
        int i6 = this.f12862D.get();
        Handler handler = this.f12874l;
        handler.sendMessage(handler.obtainMessage(6, i6, i5));
    }

    protected void S(c cVar, int i5, PendingIntent pendingIntent) {
        AbstractC2546k.m(cVar, "Connection progress callbacks cannot be null.");
        this.f12878p = cVar;
        int i6 = this.f12862D.get();
        Handler handler = this.f12874l;
        handler.sendMessage(handler.obtainMessage(3, i6, i5, pendingIntent));
    }

    public boolean T() {
        return false;
    }

    protected final String U() {
        String str = this.f12886x;
        return str == null ? this.f12870h.getClass().getName() : str;
    }

    protected final void V(int i5, Bundle bundle, int i6) {
        w wVar = new w(this, i5, bundle);
        Handler handler = this.f12874l;
        handler.sendMessage(handler.obtainMessage(7, i6, -1, wVar));
    }

    final /* synthetic */ void W(zzj zzjVar) {
        this.f12861C = zzjVar;
        if (T()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.f12943d;
            C2547l.b().c(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.N2());
        }
    }

    final /* synthetic */ void X(int i5, IInterface iInterface) {
        j0(i5, null);
    }

    final /* synthetic */ boolean Y(int i5, int i6, IInterface iInterface) {
        synchronized (this.f12875m) {
            try {
                if (this.f12882t != i5) {
                    return false;
                }
                j0(i6, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void Z(int i5) {
        int i6;
        int i7;
        synchronized (this.f12875m) {
            i6 = this.f12882t;
        }
        if (i6 == 3) {
            this.f12860B = true;
            i7 = 5;
        } else {
            i7 = 4;
        }
        Handler handler = this.f12874l;
        handler.sendMessage(handler.obtainMessage(i7, this.f12862D.get(), 16));
    }

    final /* synthetic */ boolean a0() {
        if (this.f12860B || TextUtils.isEmpty(E()) || TextUtils.isEmpty(B())) {
            return false;
        }
        try {
            Class.forName(E());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void b(InterfaceC0819e interfaceC0819e, Set set) {
        String attributionTag;
        String attributionTag2;
        Bundle A5 = A();
        if (Build.VERSION.SDK_INT < 31) {
            attributionTag2 = this.f12887y;
        } else if (this.f12888z == null) {
            attributionTag2 = this.f12887y;
        } else {
            AttributionSource a5 = this.f12888z.a();
            if (a5 == null) {
                attributionTag2 = this.f12887y;
            } else {
                attributionTag = a5.getAttributionTag();
                attributionTag2 = attributionTag == null ? this.f12887y : a5.getAttributionTag();
            }
        }
        String str = attributionTag2;
        int i5 = this.f12885w;
        int i6 = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        Scope[] scopeArr = GetServiceRequest.f12825x;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f12826y;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i5, i6, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.f12830d = this.f12870h.getPackageName();
        getServiceRequest.f12833g = A5;
        if (set != null) {
            getServiceRequest.f12832f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (n()) {
            Account u5 = u();
            if (u5 == null) {
                u5 = new Account("<<default account>>", "com.google");
            }
            getServiceRequest.f12834h = u5;
            if (interfaceC0819e != null) {
                getServiceRequest.f12831e = interfaceC0819e.asBinder();
            }
        } else if (O()) {
            getServiceRequest.f12834h = u();
        }
        getServiceRequest.f12835i = f12858F;
        getServiceRequest.f12836j = v();
        if (T()) {
            getServiceRequest.f12839v = true;
        }
        try {
            synchronized (this.f12876n) {
                try {
                    InterfaceC2542g interfaceC2542g = this.f12877o;
                    if (interfaceC2542g != null) {
                        interfaceC2542g.o1(new t(this, this.f12862D.get()), getServiceRequest);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e5) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e5);
            R(3);
        } catch (RemoteException e6) {
            e = e6;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f12862D.get());
        } catch (SecurityException e7) {
            throw e7;
        } catch (RuntimeException e8) {
            e = e8;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f12862D.get());
        }
    }

    final /* synthetic */ Object b0() {
        return this.f12876n;
    }

    public void c(String str) {
        this.f12868f = str;
        g();
    }

    final /* synthetic */ void c0(InterfaceC2542g interfaceC2542g) {
        this.f12877o = interfaceC2542g;
    }

    public boolean d() {
        boolean z5;
        synchronized (this.f12875m) {
            int i5 = this.f12882t;
            z5 = true;
            if (i5 != 2 && i5 != 3) {
                z5 = false;
            }
        }
        return z5;
    }

    final /* synthetic */ ArrayList d0() {
        return this.f12880r;
    }

    public String e() {
        D d5;
        if (!i() || (d5 = this.f12869g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return d5.b();
    }

    final /* synthetic */ a e0() {
        return this.f12883u;
    }

    public void f(c cVar) {
        AbstractC2546k.m(cVar, "Connection progress callbacks cannot be null.");
        this.f12878p = cVar;
        j0(2, null);
    }

    final /* synthetic */ InterfaceC0186b f0() {
        return this.f12884v;
    }

    public void g() {
        this.f12862D.incrementAndGet();
        ArrayList arrayList = this.f12880r;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((s) arrayList.get(i5)).d();
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f12876n) {
            this.f12877o = null;
        }
        j0(1, null);
    }

    final /* synthetic */ ConnectionResult g0() {
        return this.f12859A;
    }

    public void h(e eVar) {
        eVar.a();
    }

    final /* synthetic */ void h0(ConnectionResult connectionResult) {
        this.f12859A = connectionResult;
    }

    public boolean i() {
        boolean z5;
        synchronized (this.f12875m) {
            z5 = this.f12882t == 4;
        }
        return z5;
    }

    final /* synthetic */ boolean i0() {
        return this.f12860B;
    }

    public boolean j() {
        return true;
    }

    public int k() {
        return GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    public final Feature[] l() {
        zzj zzjVar = this.f12861C;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f12941b;
    }

    public String m() {
        return this.f12868f;
    }

    public boolean n() {
        return false;
    }

    public void q() {
        int isGooglePlayServicesAvailable = this.f12873k.isGooglePlayServicesAvailable(this.f12870h, k());
        if (isGooglePlayServicesAvailable == 0) {
            f(new d(this));
        } else {
            j0(1, null);
            S(new d(this), isGooglePlayServicesAvailable, null);
        }
    }

    protected final void r() {
        if (!i()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract IInterface s(IBinder iBinder);

    protected boolean t() {
        return false;
    }

    public Account u() {
        return null;
    }

    public Feature[] v() {
        return f12858F;
    }

    protected Executor w() {
        return null;
    }

    public Bundle x() {
        return null;
    }

    public final Context y() {
        return this.f12870h;
    }

    public int z() {
        return this.f12885w;
    }

    protected AbstractC0816b(Context context, Looper looper, AbstractC0818d abstractC0818d, GoogleApiAvailabilityLight googleApiAvailabilityLight, int i5, a aVar, InterfaceC0186b interfaceC0186b, String str) {
        this.f12868f = null;
        this.f12875m = new Object();
        this.f12876n = new Object();
        this.f12880r = new ArrayList();
        this.f12882t = 1;
        this.f12859A = null;
        this.f12860B = false;
        this.f12861C = null;
        this.f12862D = new AtomicInteger(0);
        AbstractC2546k.m(context, "Context must not be null");
        this.f12870h = context;
        AbstractC2546k.m(looper, "Looper must not be null");
        this.f12871i = looper;
        AbstractC2546k.m(abstractC0818d, "Supervisor must not be null");
        this.f12872j = abstractC0818d;
        AbstractC2546k.m(googleApiAvailabilityLight, "API availability must not be null");
        this.f12873k = googleApiAvailabilityLight;
        this.f12874l = new r(this, looper);
        this.f12885w = i5;
        this.f12883u = aVar;
        this.f12884v = interfaceC0186b;
        this.f12886x = str;
    }
}
