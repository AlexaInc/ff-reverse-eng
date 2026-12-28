package com.google.android.gms.common.internal;

/* renamed from: com.google.android.gms.common.internal.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1176b {

    /* renamed from: A, reason: collision with root package name */
    private com.google.android.gms.common.ConnectionResult f15942A;

    /* renamed from: B, reason: collision with root package name */
    private boolean f15943B;

    /* renamed from: C, reason: collision with root package name */
    private volatile com.google.android.gms.common.internal.zzj f15944C;

    /* renamed from: D, reason: collision with root package name */
    protected java.util.concurrent.atomic.AtomicInteger f15945D;

    /* renamed from: a, reason: collision with root package name */
    private int f15946a;

    /* renamed from: b, reason: collision with root package name */
    private long f15947b;

    /* renamed from: c, reason: collision with root package name */
    private long f15948c;

    /* renamed from: d, reason: collision with root package name */
    private int f15949d;

    /* renamed from: e, reason: collision with root package name */
    private long f15950e;

    /* renamed from: f, reason: collision with root package name */
    private volatile java.lang.String f15951f;

    /* renamed from: g, reason: collision with root package name */
    com.google.android.gms.common.internal.D f15952g;

    /* renamed from: h, reason: collision with root package name */
    private final android.content.Context f15953h;

    /* renamed from: i, reason: collision with root package name */
    private final android.os.Looper f15954i;

    /* renamed from: j, reason: collision with root package name */
    private final com.google.android.gms.common.internal.AbstractC1178d f15955j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.common.GoogleApiAvailabilityLight f15956k;

    /* renamed from: l, reason: collision with root package name */
    final android.os.Handler f15957l;

    /* renamed from: m, reason: collision with root package name */
    private final java.lang.Object f15958m;

    /* renamed from: n, reason: collision with root package name */
    private final java.lang.Object f15959n;

    /* renamed from: o, reason: collision with root package name */
    private z3.InterfaceC3515g f15960o;

    /* renamed from: p, reason: collision with root package name */
    protected com.google.android.gms.common.internal.AbstractC1176b.c f15961p;

    /* renamed from: q, reason: collision with root package name */
    private android.os.IInterface f15962q;

    /* renamed from: r, reason: collision with root package name */
    private final java.util.ArrayList f15963r;

    /* renamed from: s, reason: collision with root package name */
    private com.google.android.gms.common.internal.u f15964s;

    /* renamed from: t, reason: collision with root package name */
    private int f15965t;

    /* renamed from: u, reason: collision with root package name */
    private final com.google.android.gms.common.internal.AbstractC1176b.a f15966u;

    /* renamed from: v, reason: collision with root package name */
    private final com.google.android.gms.common.internal.AbstractC1176b.InterfaceC0254b f15967v;

    /* renamed from: w, reason: collision with root package name */
    private final int f15968w;

    /* renamed from: x, reason: collision with root package name */
    private final java.lang.String f15969x;

    /* renamed from: y, reason: collision with root package name */
    private volatile java.lang.String f15970y;

    /* renamed from: z, reason: collision with root package name */
    private volatile I3.a f15971z;

    /* renamed from: F, reason: collision with root package name */
    private static final com.google.android.gms.common.Feature[] f15941F = new com.google.android.gms.common.Feature[0];

    /* renamed from: E, reason: collision with root package name */
    public static final java.lang.String[] f15940E = {"service_esmobile", "service_googleme"};

    /* renamed from: com.google.android.gms.common.internal.b$a */
    public interface a {
        void f(int i9);

        void k(android.os.Bundle bundle);
    }

    /* renamed from: com.google.android.gms.common.internal.b$b, reason: collision with other inner class name */
    public interface InterfaceC0254b {
        void g(com.google.android.gms.common.ConnectionResult connectionResult);
    }

    /* renamed from: com.google.android.gms.common.internal.b$c */
    public interface c {
        void a(com.google.android.gms.common.ConnectionResult connectionResult);
    }

    /* renamed from: com.google.android.gms.common.internal.b$d */
    protected class d implements com.google.android.gms.common.internal.AbstractC1176b.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.gms.common.internal.AbstractC1176b f15972a;

        public d(com.google.android.gms.common.internal.AbstractC1176b abstractC1176b) {
            j$.util.Objects.requireNonNull(abstractC1176b);
            this.f15972a = abstractC1176b;
        }

        @Override // com.google.android.gms.common.internal.AbstractC1176b.c
        public final void a(com.google.android.gms.common.ConnectionResult connectionResult) {
            if (connectionResult.N2()) {
                com.google.android.gms.common.internal.AbstractC1176b abstractC1176b = this.f15972a;
                abstractC1176b.b(null, abstractC1176b.C());
            } else {
                com.google.android.gms.common.internal.AbstractC1176b abstractC1176b2 = this.f15972a;
                if (abstractC1176b2.f0() != null) {
                    abstractC1176b2.f0().g(connectionResult);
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
    protected AbstractC1176b(android.content.Context r10, android.os.Looper r11, int r12, com.google.android.gms.common.internal.AbstractC1176b.a r13, com.google.android.gms.common.internal.AbstractC1176b.InterfaceC0254b r14, java.lang.String r15) {
        /*
            r9 = this;
            com.google.android.gms.common.internal.d r3 = com.google.android.gms.common.internal.AbstractC1178d.a(r10)
            com.google.android.gms.common.GoogleApiAvailabilityLight r4 = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance()
            z3.AbstractC3519k.l(r13)
            z3.AbstractC3519k.l(r14)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.AbstractC1176b.<init>(android.content.Context, android.os.Looper, int, com.google.android.gms.common.internal.b$a, com.google.android.gms.common.internal.b$b, java.lang.String):void");
    }

    private final void j0(int i9, android.os.IInterface iInterface) {
        com.google.android.gms.common.internal.D d9;
        z3.AbstractC3519k.a((i9 == 4) == (iInterface != null));
        synchronized (this.f15958m) {
            try {
                this.f15965t = i9;
                this.f15962q = iInterface;
                android.os.Bundle bundle = null;
                if (i9 == 1) {
                    com.google.android.gms.common.internal.u uVar = this.f15964s;
                    if (uVar != null) {
                        com.google.android.gms.common.internal.AbstractC1178d abstractC1178d = this.f15955j;
                        java.lang.String a9 = this.f15952g.a();
                        z3.AbstractC3519k.l(a9);
                        abstractC1178d.d(a9, this.f15952g.b(), 4225, uVar, U(), this.f15952g.c());
                        this.f15964s = null;
                    }
                } else if (i9 == 2 || i9 == 3) {
                    com.google.android.gms.common.internal.u uVar2 = this.f15964s;
                    if (uVar2 != null && (d9 = this.f15952g) != null) {
                        java.lang.String a10 = d9.a();
                        java.lang.String b9 = d9.b();
                        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(a10).length() + 70 + java.lang.String.valueOf(b9).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(a10);
                        sb.append(" on ");
                        sb.append(b9);
                        android.util.Log.e("GmsClient", sb.toString());
                        com.google.android.gms.common.internal.AbstractC1178d abstractC1178d2 = this.f15955j;
                        java.lang.String a11 = this.f15952g.a();
                        z3.AbstractC3519k.l(a11);
                        abstractC1178d2.d(a11, this.f15952g.b(), 4225, uVar2, U(), this.f15952g.c());
                        this.f15945D.incrementAndGet();
                    }
                    com.google.android.gms.common.internal.u uVar3 = new com.google.android.gms.common.internal.u(this, this.f15945D.get());
                    this.f15964s = uVar3;
                    com.google.android.gms.common.internal.D d10 = (this.f15965t != 3 || B() == null) ? new com.google.android.gms.common.internal.D(G(), F(), false, 4225, I()) : new com.google.android.gms.common.internal.D(y().getPackageName(), B(), true, 4225, false);
                    this.f15952g = d10;
                    if (d10.c() && k() < 17895000) {
                        throw new java.lang.IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(java.lang.String.valueOf(this.f15952g.a())));
                    }
                    com.google.android.gms.common.internal.AbstractC1178d abstractC1178d3 = this.f15955j;
                    java.lang.String a12 = this.f15952g.a();
                    z3.AbstractC3519k.l(a12);
                    com.google.android.gms.common.ConnectionResult c9 = abstractC1178d3.c(new z3.H(a12, this.f15952g.b(), 4225, this.f15952g.c()), uVar3, U(), w());
                    if (!c9.N2()) {
                        java.lang.String a13 = this.f15952g.a();
                        java.lang.String b10 = this.f15952g.b();
                        java.lang.StringBuilder sb2 = new java.lang.StringBuilder(java.lang.String.valueOf(a13).length() + 34 + java.lang.String.valueOf(b10).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(a13);
                        sb2.append(" on ");
                        sb2.append(b10);
                        android.util.Log.w("GmsClient", sb2.toString());
                        int J22 = c9.J2() == -1 ? 16 : c9.J2();
                        if (c9.L2() != null) {
                            bundle = new android.os.Bundle();
                            bundle.putParcelable("pendingIntent", c9.L2());
                        }
                        V(J22, bundle, this.f15945D.get());
                    }
                } else if (i9 == 4) {
                    z3.AbstractC3519k.l(iInterface);
                    K(iInterface);
                }
            } finally {
            }
        }
    }

    protected android.os.Bundle A() {
        return new android.os.Bundle();
    }

    protected java.lang.String B() {
        return null;
    }

    protected java.util.Set C() {
        return java.util.Collections.EMPTY_SET;
    }

    public final android.os.IInterface D() {
        android.os.IInterface iInterface;
        synchronized (this.f15958m) {
            try {
                if (this.f15965t == 5) {
                    throw new android.os.DeadObjectException();
                }
                r();
                android.os.IInterface iInterface2 = this.f15962q;
                z3.AbstractC3519k.m(iInterface2, "Client is connected but service is null");
                iInterface = iInterface2;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    protected abstract java.lang.String E();

    protected abstract java.lang.String F();

    protected java.lang.String G() {
        return "com.google.android.gms";
    }

    public com.google.android.gms.common.internal.ConnectionTelemetryConfiguration H() {
        com.google.android.gms.common.internal.zzj zzjVar = this.f15944C;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f16026d;
    }

    protected boolean I() {
        return k() >= 211700000;
    }

    public boolean J() {
        return this.f15944C != null;
    }

    protected void K(android.os.IInterface iInterface) {
        this.f15948c = java.lang.System.currentTimeMillis();
    }

    protected void L(com.google.android.gms.common.ConnectionResult connectionResult) {
        this.f15949d = connectionResult.J2();
        this.f15950e = java.lang.System.currentTimeMillis();
    }

    protected void M(int i9) {
        this.f15946a = i9;
        this.f15947b = java.lang.System.currentTimeMillis();
    }

    protected void N(int i9, android.os.IBinder iBinder, android.os.Bundle bundle, int i10) {
        com.google.android.gms.common.internal.v vVar = new com.google.android.gms.common.internal.v(this, i9, iBinder, bundle);
        android.os.Handler handler = this.f15957l;
        handler.sendMessage(handler.obtainMessage(1, i10, -1, vVar));
    }

    public boolean O() {
        return false;
    }

    public void P(I3.a aVar) {
        this.f15971z = aVar;
    }

    public void Q(java.lang.String str) {
        this.f15970y = str;
    }

    public void R(int i9) {
        int i10 = this.f15945D.get();
        android.os.Handler handler = this.f15957l;
        handler.sendMessage(handler.obtainMessage(6, i10, i9));
    }

    protected void S(com.google.android.gms.common.internal.AbstractC1176b.c cVar, int i9, android.app.PendingIntent pendingIntent) {
        z3.AbstractC3519k.m(cVar, "Connection progress callbacks cannot be null.");
        this.f15961p = cVar;
        int i10 = this.f15945D.get();
        android.os.Handler handler = this.f15957l;
        handler.sendMessage(handler.obtainMessage(3, i10, i9, pendingIntent));
    }

    public boolean T() {
        return false;
    }

    protected final java.lang.String U() {
        java.lang.String str = this.f15969x;
        return str == null ? this.f15953h.getClass().getName() : str;
    }

    protected final void V(int i9, android.os.Bundle bundle, int i10) {
        com.google.android.gms.common.internal.w wVar = new com.google.android.gms.common.internal.w(this, i9, bundle);
        android.os.Handler handler = this.f15957l;
        handler.sendMessage(handler.obtainMessage(7, i10, -1, wVar));
    }

    final /* synthetic */ void W(com.google.android.gms.common.internal.zzj zzjVar) {
        this.f15944C = zzjVar;
        if (T()) {
            com.google.android.gms.common.internal.ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.f16026d;
            z3.C3520l.b().c(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.N2());
        }
    }

    final /* synthetic */ void X(int i9, android.os.IInterface iInterface) {
        j0(i9, null);
    }

    final /* synthetic */ boolean Y(int i9, int i10, android.os.IInterface iInterface) {
        synchronized (this.f15958m) {
            try {
                if (this.f15965t != i9) {
                    return false;
                }
                j0(i10, iInterface);
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void Z(int i9) {
        int i10;
        int i11;
        synchronized (this.f15958m) {
            i10 = this.f15965t;
        }
        if (i10 == 3) {
            this.f15943B = true;
            i11 = 5;
        } else {
            i11 = 4;
        }
        android.os.Handler handler = this.f15957l;
        handler.sendMessage(handler.obtainMessage(i11, this.f15945D.get(), 16));
    }

    final /* synthetic */ boolean a0() {
        if (this.f15943B || android.text.TextUtils.isEmpty(E()) || android.text.TextUtils.isEmpty(B())) {
            return false;
        }
        try {
            java.lang.Class.forName(E());
            return true;
        } catch (java.lang.ClassNotFoundException unused) {
            return false;
        }
    }

    public void b(com.google.android.gms.common.internal.InterfaceC1179e interfaceC1179e, java.util.Set set) {
        java.lang.String attributionTag;
        java.lang.String attributionTag2;
        android.os.Bundle A9 = A();
        if (android.os.Build.VERSION.SDK_INT < 31) {
            attributionTag2 = this.f15970y;
        } else if (this.f15971z == null) {
            attributionTag2 = this.f15970y;
        } else {
            android.content.AttributionSource a9 = this.f15971z.a();
            if (a9 == null) {
                attributionTag2 = this.f15970y;
            } else {
                attributionTag = a9.getAttributionTag();
                attributionTag2 = attributionTag == null ? this.f15970y : a9.getAttributionTag();
            }
        }
        java.lang.String str = attributionTag2;
        int i9 = this.f15968w;
        int i10 = com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        com.google.android.gms.common.api.Scope[] scopeArr = com.google.android.gms.common.internal.GetServiceRequest.f15908x;
        android.os.Bundle bundle = new android.os.Bundle();
        com.google.android.gms.common.Feature[] featureArr = com.google.android.gms.common.internal.GetServiceRequest.f15909y;
        com.google.android.gms.common.internal.GetServiceRequest getServiceRequest = new com.google.android.gms.common.internal.GetServiceRequest(6, i9, i10, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.f15913d = this.f15953h.getPackageName();
        getServiceRequest.f15916g = A9;
        if (set != null) {
            getServiceRequest.f15915f = (com.google.android.gms.common.api.Scope[]) set.toArray(new com.google.android.gms.common.api.Scope[0]);
        }
        if (n()) {
            android.accounts.Account u9 = u();
            if (u9 == null) {
                u9 = new android.accounts.Account("<<default account>>", "com.google");
            }
            getServiceRequest.f15917h = u9;
            if (interfaceC1179e != null) {
                getServiceRequest.f15914e = interfaceC1179e.asBinder();
            }
        } else if (O()) {
            getServiceRequest.f15917h = u();
        }
        getServiceRequest.f15918i = f15941F;
        getServiceRequest.f15919j = v();
        if (T()) {
            getServiceRequest.f15922v = true;
        }
        try {
            synchronized (this.f15959n) {
                try {
                    z3.InterfaceC3515g interfaceC3515g = this.f15960o;
                    if (interfaceC3515g != null) {
                        interfaceC3515g.o1(new com.google.android.gms.common.internal.t(this, this.f15945D.get()), getServiceRequest);
                    } else {
                        android.util.Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (android.os.DeadObjectException e9) {
            android.util.Log.w("GmsClient", "IGmsServiceBroker.getService failed", e9);
            R(3);
        } catch (android.os.RemoteException e10) {
            e = e10;
            android.util.Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f15945D.get());
        } catch (java.lang.SecurityException e11) {
            throw e11;
        } catch (java.lang.RuntimeException e12) {
            e = e12;
            android.util.Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f15945D.get());
        }
    }

    final /* synthetic */ java.lang.Object b0() {
        return this.f15959n;
    }

    public void c(java.lang.String str) {
        this.f15951f = str;
        g();
    }

    final /* synthetic */ void c0(z3.InterfaceC3515g interfaceC3515g) {
        this.f15960o = interfaceC3515g;
    }

    public boolean d() {
        boolean z9;
        synchronized (this.f15958m) {
            int i9 = this.f15965t;
            z9 = true;
            if (i9 != 2 && i9 != 3) {
                z9 = false;
            }
        }
        return z9;
    }

    final /* synthetic */ java.util.ArrayList d0() {
        return this.f15963r;
    }

    public java.lang.String e() {
        com.google.android.gms.common.internal.D d9;
        if (!i() || (d9 = this.f15952g) == null) {
            throw new java.lang.RuntimeException("Failed to connect when checking package");
        }
        return d9.b();
    }

    final /* synthetic */ com.google.android.gms.common.internal.AbstractC1176b.a e0() {
        return this.f15966u;
    }

    public void f(com.google.android.gms.common.internal.AbstractC1176b.c cVar) {
        z3.AbstractC3519k.m(cVar, "Connection progress callbacks cannot be null.");
        this.f15961p = cVar;
        j0(2, null);
    }

    final /* synthetic */ com.google.android.gms.common.internal.AbstractC1176b.InterfaceC0254b f0() {
        return this.f15967v;
    }

    public void g() {
        this.f15945D.incrementAndGet();
        java.util.ArrayList arrayList = this.f15963r;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((com.google.android.gms.common.internal.s) arrayList.get(i9)).d();
                }
                arrayList.clear();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        synchronized (this.f15959n) {
            this.f15960o = null;
        }
        j0(1, null);
    }

    final /* synthetic */ com.google.android.gms.common.ConnectionResult g0() {
        return this.f15942A;
    }

    public void h(com.google.android.gms.common.internal.AbstractC1176b.e eVar) {
        eVar.a();
    }

    final /* synthetic */ void h0(com.google.android.gms.common.ConnectionResult connectionResult) {
        this.f15942A = connectionResult;
    }

    public boolean i() {
        boolean z9;
        synchronized (this.f15958m) {
            z9 = this.f15965t == 4;
        }
        return z9;
    }

    final /* synthetic */ boolean i0() {
        return this.f15943B;
    }

    public boolean j() {
        return true;
    }

    public int k() {
        return com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    public final com.google.android.gms.common.Feature[] l() {
        com.google.android.gms.common.internal.zzj zzjVar = this.f15944C;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f16024b;
    }

    public java.lang.String m() {
        return this.f15951f;
    }

    public boolean n() {
        return false;
    }

    public void q() {
        int isGooglePlayServicesAvailable = this.f15956k.isGooglePlayServicesAvailable(this.f15953h, k());
        if (isGooglePlayServicesAvailable == 0) {
            f(new com.google.android.gms.common.internal.AbstractC1176b.d(this));
        } else {
            j0(1, null);
            S(new com.google.android.gms.common.internal.AbstractC1176b.d(this), isGooglePlayServicesAvailable, null);
        }
    }

    protected final void r() {
        if (!i()) {
            throw new java.lang.IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract android.os.IInterface s(android.os.IBinder iBinder);

    protected boolean t() {
        return false;
    }

    public android.accounts.Account u() {
        return null;
    }

    public com.google.android.gms.common.Feature[] v() {
        return f15941F;
    }

    protected java.util.concurrent.Executor w() {
        return null;
    }

    public android.os.Bundle x() {
        return null;
    }

    public final android.content.Context y() {
        return this.f15953h;
    }

    public int z() {
        return this.f15968w;
    }

    protected AbstractC1176b(android.content.Context context, android.os.Looper looper, com.google.android.gms.common.internal.AbstractC1178d abstractC1178d, com.google.android.gms.common.GoogleApiAvailabilityLight googleApiAvailabilityLight, int i9, com.google.android.gms.common.internal.AbstractC1176b.a aVar, com.google.android.gms.common.internal.AbstractC1176b.InterfaceC0254b interfaceC0254b, java.lang.String str) {
        this.f15951f = null;
        this.f15958m = new java.lang.Object();
        this.f15959n = new java.lang.Object();
        this.f15963r = new java.util.ArrayList();
        this.f15965t = 1;
        this.f15942A = null;
        this.f15943B = false;
        this.f15944C = null;
        this.f15945D = new java.util.concurrent.atomic.AtomicInteger(0);
        z3.AbstractC3519k.m(context, "Context must not be null");
        this.f15953h = context;
        z3.AbstractC3519k.m(looper, "Looper must not be null");
        this.f15954i = looper;
        z3.AbstractC3519k.m(abstractC1178d, "Supervisor must not be null");
        this.f15955j = abstractC1178d;
        z3.AbstractC3519k.m(googleApiAvailabilityLight, "API availability must not be null");
        this.f15956k = googleApiAvailabilityLight;
        this.f15957l = new com.google.android.gms.common.internal.r(this, looper);
        this.f15968w = i9;
        this.f15966u = aVar;
        this.f15967v = interfaceC0254b;
        this.f15969x = str;
    }
}
