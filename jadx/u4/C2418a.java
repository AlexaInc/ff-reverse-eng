package u4;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.h;
import com.google.android.gms.common.util.r;
import com.google.android.gms.common.util.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import n4.C2241b;
import n4.i;
import z3.AbstractC2546k;

/* renamed from: u4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2418a {

    /* renamed from: r, reason: collision with root package name */
    private static final long f23149r = TimeUnit.DAYS.toMillis(366);

    /* renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f23150s = null;

    /* renamed from: t, reason: collision with root package name */
    private static final Object f23151t = new Object();

    /* renamed from: u, reason: collision with root package name */
    private static volatile e f23152u = new c();

    /* renamed from: a, reason: collision with root package name */
    private final Object f23153a;

    /* renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f23154b;

    /* renamed from: c, reason: collision with root package name */
    private int f23155c;

    /* renamed from: d, reason: collision with root package name */
    private Future f23156d;

    /* renamed from: e, reason: collision with root package name */
    private long f23157e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f23158f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f23159g;

    /* renamed from: h, reason: collision with root package name */
    private int f23160h;

    /* renamed from: i, reason: collision with root package name */
    C2241b f23161i;

    /* renamed from: j, reason: collision with root package name */
    private com.google.android.gms.common.util.e f23162j;

    /* renamed from: k, reason: collision with root package name */
    private WorkSource f23163k;

    /* renamed from: l, reason: collision with root package name */
    private final String f23164l;

    /* renamed from: m, reason: collision with root package name */
    private final String f23165m;

    /* renamed from: n, reason: collision with root package name */
    private final Context f23166n;

    /* renamed from: o, reason: collision with root package name */
    private final Map f23167o;

    /* renamed from: p, reason: collision with root package name */
    private AtomicInteger f23168p;

    /* renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f23169q;

    public C2418a(Context context, int i5, String str) {
        String packageName = context.getPackageName();
        this.f23153a = new Object();
        this.f23155c = 0;
        this.f23158f = new HashSet();
        this.f23159g = true;
        this.f23162j = h.d();
        this.f23167o = new HashMap();
        this.f23168p = new AtomicInteger(0);
        AbstractC2546k.m(context, "WakeLock: context must not be null");
        AbstractC2546k.g(str, "WakeLock: wakeLockName must not be empty");
        this.f23166n = context.getApplicationContext();
        this.f23165m = str;
        this.f23161i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f23164l = str;
        } else {
            String valueOf = String.valueOf(str);
            this.f23164l = valueOf.length() != 0 ? "*gcore*:".concat(valueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new i(sb.toString());
        }
        PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(i5, str);
        this.f23154b = newWakeLock;
        if (t.c(context)) {
            WorkSource b5 = t.b(context, r.a(packageName) ? context.getPackageName() : packageName);
            this.f23163k = b5;
            if (b5 != null) {
                i(newWakeLock, b5);
            }
        }
        ScheduledExecutorService scheduledExecutorService = f23150s;
        if (scheduledExecutorService == null) {
            synchronized (f23151t) {
                try {
                    scheduledExecutorService = f23150s;
                    if (scheduledExecutorService == null) {
                        n4.h.a();
                        scheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f23150s = scheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.f23169q = scheduledExecutorService;
    }

    public static /* synthetic */ void e(C2418a c2418a) {
        synchronized (c2418a.f23153a) {
            try {
                if (c2418a.b()) {
                    Log.e("WakeLock", String.valueOf(c2418a.f23164l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    c2418a.g();
                    if (c2418a.b()) {
                        c2418a.f23155c = 1;
                        c2418a.h(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String f(String str) {
        if (this.f23159g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f23158f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f23158f);
        this.f23158f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(arrayList.get(0));
        throw null;
    }

    private final void h(int i5) {
        synchronized (this.f23153a) {
            try {
                if (b()) {
                    if (this.f23159g) {
                        int i6 = this.f23155c - 1;
                        this.f23155c = i6;
                        if (i6 > 0) {
                            return;
                        }
                    } else {
                        this.f23155c = 0;
                    }
                    g();
                    Iterator it = this.f23167o.values().iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).f23171a = 0;
                    }
                    this.f23167o.clear();
                    Future future = this.f23156d;
                    if (future != null) {
                        future.cancel(false);
                        this.f23156d = null;
                        this.f23157e = 0L;
                    }
                    this.f23160h = 0;
                    if (this.f23154b.isHeld()) {
                        try {
                            try {
                                this.f23154b.release();
                                if (this.f23161i != null) {
                                    this.f23161i = null;
                                }
                            } catch (RuntimeException e5) {
                                if (!e5.getClass().equals(RuntimeException.class)) {
                                    throw e5;
                                }
                                Log.e("WakeLock", String.valueOf(this.f23164l).concat(" failed to release!"), e5);
                                if (this.f23161i != null) {
                                    this.f23161i = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f23161i != null) {
                                this.f23161i = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f23164l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e5) {
            Log.wtf("WakeLock", e5.toString());
        }
    }

    public void a(long j5) {
        this.f23168p.incrementAndGet();
        long max = Math.max(Math.min(Long.MAX_VALUE, f23149r), 1L);
        if (j5 > 0) {
            max = Math.min(j5, max);
        }
        synchronized (this.f23153a) {
            try {
                if (!b()) {
                    this.f23161i = C2241b.a(false, null);
                    this.f23154b.acquire();
                    this.f23162j.c();
                }
                this.f23155c++;
                this.f23160h++;
                f(null);
                d dVar = (d) this.f23167o.get(null);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f23167o.put(null, dVar);
                }
                dVar.f23171a++;
                long c5 = this.f23162j.c();
                long j6 = Long.MAX_VALUE - c5 > max ? c5 + max : Long.MAX_VALUE;
                if (j6 > this.f23157e) {
                    this.f23157e = j6;
                    Future future = this.f23156d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f23156d = this.f23169q.schedule(new Runnable() { // from class: u4.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2418a.e(C2418a.this);
                        }
                    }, max, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z5;
        synchronized (this.f23153a) {
            z5 = this.f23155c > 0;
        }
        return z5;
    }

    public void c() {
        if (this.f23168p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f23164l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f23153a) {
            try {
                f(null);
                if (this.f23167o.containsKey(null)) {
                    d dVar = (d) this.f23167o.get(null);
                    if (dVar != null) {
                        int i5 = dVar.f23171a - 1;
                        dVar.f23171a = i5;
                        if (i5 == 0) {
                            this.f23167o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f23164l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z5) {
        synchronized (this.f23153a) {
            this.f23159g = z5;
        }
    }
}
