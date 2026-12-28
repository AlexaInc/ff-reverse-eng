package u4;

/* renamed from: u4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3324a {

    /* renamed from: r, reason: collision with root package name */
    private static final long f30960r = java.util.concurrent.TimeUnit.DAYS.toMillis(366);

    /* renamed from: s, reason: collision with root package name */
    private static volatile java.util.concurrent.ScheduledExecutorService f30961s = null;

    /* renamed from: t, reason: collision with root package name */
    private static final java.lang.Object f30962t = new java.lang.Object();

    /* renamed from: u, reason: collision with root package name */
    private static volatile u4.e f30963u = new u4.c();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f30964a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.PowerManager.WakeLock f30965b;

    /* renamed from: c, reason: collision with root package name */
    private int f30966c;

    /* renamed from: d, reason: collision with root package name */
    private java.util.concurrent.Future f30967d;

    /* renamed from: e, reason: collision with root package name */
    private long f30968e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.Set f30969f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f30970g;

    /* renamed from: h, reason: collision with root package name */
    private int f30971h;

    /* renamed from: i, reason: collision with root package name */
    n4.C3015b f30972i;

    /* renamed from: j, reason: collision with root package name */
    private com.google.android.gms.common.util.e f30973j;

    /* renamed from: k, reason: collision with root package name */
    private android.os.WorkSource f30974k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.String f30975l;

    /* renamed from: m, reason: collision with root package name */
    private final java.lang.String f30976m;

    /* renamed from: n, reason: collision with root package name */
    private final android.content.Context f30977n;

    /* renamed from: o, reason: collision with root package name */
    private final java.util.Map f30978o;

    /* renamed from: p, reason: collision with root package name */
    private java.util.concurrent.atomic.AtomicInteger f30979p;

    /* renamed from: q, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f30980q;

    public C3324a(android.content.Context context, int i9, java.lang.String str) {
        java.lang.String packageName = context.getPackageName();
        this.f30964a = new java.lang.Object();
        this.f30966c = 0;
        this.f30969f = new java.util.HashSet();
        this.f30970g = true;
        this.f30973j = com.google.android.gms.common.util.h.d();
        this.f30978o = new java.util.HashMap();
        this.f30979p = new java.util.concurrent.atomic.AtomicInteger(0);
        z3.AbstractC3519k.m(context, "WakeLock: context must not be null");
        z3.AbstractC3519k.g(str, "WakeLock: wakeLockName must not be empty");
        this.f30977n = context.getApplicationContext();
        this.f30976m = str;
        this.f30972i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f30975l = str;
        } else {
            java.lang.String valueOf = java.lang.String.valueOf(str);
            this.f30975l = valueOf.length() != 0 ? "*gcore*:".concat(valueOf) : new java.lang.String("*gcore*:");
        }
        android.os.PowerManager powerManager = (android.os.PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(29);
            sb.append((java.lang.CharSequence) "expected a non-null reference", 0, 29);
            throw new n4.i(sb.toString());
        }
        android.os.PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(i9, str);
        this.f30965b = newWakeLock;
        if (com.google.android.gms.common.util.t.c(context)) {
            android.os.WorkSource b9 = com.google.android.gms.common.util.t.b(context, com.google.android.gms.common.util.r.a(packageName) ? context.getPackageName() : packageName);
            this.f30974k = b9;
            if (b9 != null) {
                i(newWakeLock, b9);
            }
        }
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService = f30961s;
        if (scheduledExecutorService == null) {
            synchronized (f30962t) {
                try {
                    scheduledExecutorService = f30961s;
                    if (scheduledExecutorService == null) {
                        n4.h.a();
                        scheduledExecutorService = java.util.concurrent.Executors.unconfigurableScheduledExecutorService(java.util.concurrent.Executors.newScheduledThreadPool(1));
                        f30961s = scheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.f30980q = scheduledExecutorService;
    }

    public static /* synthetic */ void e(u4.C3324a c3324a) {
        synchronized (c3324a.f30964a) {
            try {
                if (c3324a.b()) {
                    android.util.Log.e("WakeLock", java.lang.String.valueOf(c3324a.f30975l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    c3324a.g();
                    if (c3324a.b()) {
                        c3324a.f30966c = 1;
                        c3324a.h(0);
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private final java.lang.String f(java.lang.String str) {
        if (this.f30970g) {
            android.text.TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f30969f.isEmpty()) {
            return;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(this.f30969f);
        this.f30969f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(arrayList.get(0));
        throw null;
    }

    private final void h(int i9) {
        synchronized (this.f30964a) {
            try {
                if (b()) {
                    if (this.f30970g) {
                        int i10 = this.f30966c - 1;
                        this.f30966c = i10;
                        if (i10 > 0) {
                            return;
                        }
                    } else {
                        this.f30966c = 0;
                    }
                    g();
                    java.util.Iterator it = this.f30978o.values().iterator();
                    while (it.hasNext()) {
                        ((u4.d) it.next()).f30982a = 0;
                    }
                    this.f30978o.clear();
                    java.util.concurrent.Future future = this.f30967d;
                    if (future != null) {
                        future.cancel(false);
                        this.f30967d = null;
                        this.f30968e = 0L;
                    }
                    this.f30971h = 0;
                    if (this.f30965b.isHeld()) {
                        try {
                            try {
                                this.f30965b.release();
                                if (this.f30972i != null) {
                                    this.f30972i = null;
                                }
                            } catch (java.lang.RuntimeException e9) {
                                if (!e9.getClass().equals(java.lang.RuntimeException.class)) {
                                    throw e9;
                                }
                                android.util.Log.e("WakeLock", java.lang.String.valueOf(this.f30975l).concat(" failed to release!"), e9);
                                if (this.f30972i != null) {
                                    this.f30972i = null;
                                }
                            }
                        } catch (java.lang.Throwable th) {
                            if (this.f30972i != null) {
                                this.f30972i = null;
                            }
                            throw th;
                        }
                    } else {
                        android.util.Log.e("WakeLock", java.lang.String.valueOf(this.f30975l).concat(" should be held!"));
                    }
                }
            } catch (java.lang.Throwable th2) {
                throw th2;
            }
        }
    }

    private static void i(android.os.PowerManager.WakeLock wakeLock, android.os.WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (java.lang.ArrayIndexOutOfBoundsException | java.lang.IllegalArgumentException e9) {
            android.util.Log.wtf("WakeLock", e9.toString());
        }
    }

    public void a(long j9) {
        this.f30979p.incrementAndGet();
        long max = java.lang.Math.max(java.lang.Math.min(Long.MAX_VALUE, f30960r), 1L);
        if (j9 > 0) {
            max = java.lang.Math.min(j9, max);
        }
        synchronized (this.f30964a) {
            try {
                if (!b()) {
                    this.f30972i = n4.C3015b.a(false, null);
                    this.f30965b.acquire();
                    this.f30973j.c();
                }
                this.f30966c++;
                this.f30971h++;
                f(null);
                u4.d dVar = (u4.d) this.f30978o.get(null);
                if (dVar == null) {
                    dVar = new u4.d(null);
                    this.f30978o.put(null, dVar);
                }
                dVar.f30982a++;
                long c9 = this.f30973j.c();
                long j10 = Long.MAX_VALUE - c9 > max ? c9 + max : Long.MAX_VALUE;
                if (j10 > this.f30968e) {
                    this.f30968e = j10;
                    java.util.concurrent.Future future = this.f30967d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f30967d = this.f30980q.schedule(new java.lang.Runnable() { // from class: u4.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            u4.C3324a.e(u4.C3324a.this);
                        }
                    }, max, java.util.concurrent.TimeUnit.MILLISECONDS);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z9;
        synchronized (this.f30964a) {
            z9 = this.f30966c > 0;
        }
        return z9;
    }

    public void c() {
        if (this.f30979p.decrementAndGet() < 0) {
            android.util.Log.e("WakeLock", java.lang.String.valueOf(this.f30975l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f30964a) {
            try {
                f(null);
                if (this.f30978o.containsKey(null)) {
                    u4.d dVar = (u4.d) this.f30978o.get(null);
                    if (dVar != null) {
                        int i9 = dVar.f30982a - 1;
                        dVar.f30982a = i9;
                        if (i9 == 0) {
                            this.f30978o.remove(null);
                        }
                    }
                } else {
                    android.util.Log.w("WakeLock", java.lang.String.valueOf(this.f30975l).concat(" counter does not exist"));
                }
                h(0);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z9) {
        synchronized (this.f30964a) {
            this.f30970g = z9;
        }
    }
}
