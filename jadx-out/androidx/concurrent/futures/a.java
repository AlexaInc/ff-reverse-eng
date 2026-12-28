package androidx.concurrent.futures;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a implements Y4.d {

    /* renamed from: d, reason: collision with root package name */
    static final boolean f8382d = java.lang.Boolean.parseBoolean(java.lang.System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.logging.Logger f8383e = java.util.logging.Logger.getLogger(androidx.concurrent.futures.a.class.getName());

    /* renamed from: f, reason: collision with root package name */
    static final androidx.concurrent.futures.a.b f8384f;

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.Object f8385g;

    /* renamed from: a, reason: collision with root package name */
    volatile java.lang.Object f8386a;

    /* renamed from: b, reason: collision with root package name */
    volatile androidx.concurrent.futures.a.e f8387b;

    /* renamed from: c, reason: collision with root package name */
    volatile androidx.concurrent.futures.a.h f8388c;

    private static abstract class b {
        private b() {
        }

        abstract boolean a(androidx.concurrent.futures.a aVar, androidx.concurrent.futures.a.e eVar, androidx.concurrent.futures.a.e eVar2);

        abstract boolean b(androidx.concurrent.futures.a aVar, java.lang.Object obj, java.lang.Object obj2);

        abstract boolean c(androidx.concurrent.futures.a aVar, androidx.concurrent.futures.a.h hVar, androidx.concurrent.futures.a.h hVar2);

        abstract void d(androidx.concurrent.futures.a.h hVar, androidx.concurrent.futures.a.h hVar2);

        abstract void e(androidx.concurrent.futures.a.h hVar, java.lang.Thread thread);
    }

    private static final class c {

        /* renamed from: c, reason: collision with root package name */
        static final androidx.concurrent.futures.a.c f8389c;

        /* renamed from: d, reason: collision with root package name */
        static final androidx.concurrent.futures.a.c f8390d;

        /* renamed from: a, reason: collision with root package name */
        final boolean f8391a;

        /* renamed from: b, reason: collision with root package name */
        final java.lang.Throwable f8392b;

        static {
            if (androidx.concurrent.futures.a.f8382d) {
                f8390d = null;
                f8389c = null;
            } else {
                f8390d = new androidx.concurrent.futures.a.c(false, null);
                f8389c = new androidx.concurrent.futures.a.c(true, null);
            }
        }

        c(boolean z9, java.lang.Throwable th) {
            this.f8391a = z9;
            this.f8392b = th;
        }
    }

    private static final class d {

        /* renamed from: b, reason: collision with root package name */
        static final androidx.concurrent.futures.a.d f8393b = new androidx.concurrent.futures.a.d(new androidx.concurrent.futures.a.d.C0152a("Failure occurred while trying to finish a future."));

        /* renamed from: a, reason: collision with root package name */
        final java.lang.Throwable f8394a;

        /* renamed from: androidx.concurrent.futures.a$d$a, reason: collision with other inner class name */
        class C0152a extends java.lang.Throwable {
            C0152a(java.lang.String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized java.lang.Throwable fillInStackTrace() {
                return this;
            }
        }

        d(java.lang.Throwable th) {
            this.f8394a = (java.lang.Throwable) androidx.concurrent.futures.a.f(th);
        }
    }

    private static final class e {

        /* renamed from: d, reason: collision with root package name */
        static final androidx.concurrent.futures.a.e f8395d = new androidx.concurrent.futures.a.e(null, null);

        /* renamed from: a, reason: collision with root package name */
        final java.lang.Runnable f8396a;

        /* renamed from: b, reason: collision with root package name */
        final java.util.concurrent.Executor f8397b;

        /* renamed from: c, reason: collision with root package name */
        androidx.concurrent.futures.a.e f8398c;

        e(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
            this.f8396a = runnable;
            this.f8397b = executor;
        }
    }

    private static final class f extends androidx.concurrent.futures.a.b {

        /* renamed from: a, reason: collision with root package name */
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f8399a;

        /* renamed from: b, reason: collision with root package name */
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f8400b;

        /* renamed from: c, reason: collision with root package name */
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f8401c;

        /* renamed from: d, reason: collision with root package name */
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f8402d;

        /* renamed from: e, reason: collision with root package name */
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f8403e;

        f(java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f8399a = atomicReferenceFieldUpdater;
            this.f8400b = atomicReferenceFieldUpdater2;
            this.f8401c = atomicReferenceFieldUpdater3;
            this.f8402d = atomicReferenceFieldUpdater4;
            this.f8403e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(androidx.concurrent.futures.a aVar, androidx.concurrent.futures.a.e eVar, androidx.concurrent.futures.a.e eVar2) {
            return androidx.concurrent.futures.b.a(this.f8402d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(androidx.concurrent.futures.a aVar, java.lang.Object obj, java.lang.Object obj2) {
            return androidx.concurrent.futures.b.a(this.f8403e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(androidx.concurrent.futures.a aVar, androidx.concurrent.futures.a.h hVar, androidx.concurrent.futures.a.h hVar2) {
            return androidx.concurrent.futures.b.a(this.f8401c, aVar, hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(androidx.concurrent.futures.a.h hVar, androidx.concurrent.futures.a.h hVar2) {
            this.f8400b.lazySet(hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(androidx.concurrent.futures.a.h hVar, java.lang.Thread thread) {
            this.f8399a.lazySet(hVar, thread);
        }
    }

    private static final class g extends androidx.concurrent.futures.a.b {
        g() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(androidx.concurrent.futures.a aVar, androidx.concurrent.futures.a.e eVar, androidx.concurrent.futures.a.e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f8387b != eVar) {
                        return false;
                    }
                    aVar.f8387b = eVar2;
                    return true;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(androidx.concurrent.futures.a aVar, java.lang.Object obj, java.lang.Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f8386a != obj) {
                        return false;
                    }
                    aVar.f8386a = obj2;
                    return true;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(androidx.concurrent.futures.a aVar, androidx.concurrent.futures.a.h hVar, androidx.concurrent.futures.a.h hVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f8388c != hVar) {
                        return false;
                    }
                    aVar.f8388c = hVar2;
                    return true;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(androidx.concurrent.futures.a.h hVar, androidx.concurrent.futures.a.h hVar2) {
            hVar.f8406b = hVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(androidx.concurrent.futures.a.h hVar, java.lang.Thread thread) {
            hVar.f8405a = thread;
        }
    }

    private static final class h {

        /* renamed from: c, reason: collision with root package name */
        static final androidx.concurrent.futures.a.h f8404c = new androidx.concurrent.futures.a.h(false);

        /* renamed from: a, reason: collision with root package name */
        volatile java.lang.Thread f8405a;

        /* renamed from: b, reason: collision with root package name */
        volatile androidx.concurrent.futures.a.h f8406b;

        h(boolean z9) {
        }

        void a(androidx.concurrent.futures.a.h hVar) {
            androidx.concurrent.futures.a.f8384f.d(this, hVar);
        }

        void b() {
            java.lang.Thread thread = this.f8405a;
            if (thread != null) {
                this.f8405a = null;
                java.util.concurrent.locks.LockSupport.unpark(thread);
            }
        }

        h() {
            androidx.concurrent.futures.a.f8384f.e(this, java.lang.Thread.currentThread());
        }
    }

    static {
        androidx.concurrent.futures.a.b gVar;
        try {
            gVar = new androidx.concurrent.futures.a.f(java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(androidx.concurrent.futures.a.h.class, java.lang.Thread.class, "a"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(androidx.concurrent.futures.a.h.class, androidx.concurrent.futures.a.h.class, "b"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(androidx.concurrent.futures.a.class, androidx.concurrent.futures.a.h.class, "c"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(androidx.concurrent.futures.a.class, androidx.concurrent.futures.a.e.class, "b"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(androidx.concurrent.futures.a.class, java.lang.Object.class, "a"));
            th = null;
        } catch (java.lang.Throwable th) {
            th = th;
            gVar = new androidx.concurrent.futures.a.g();
        }
        f8384f = gVar;
        if (th != null) {
            f8383e.log(java.util.logging.Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f8385g = new java.lang.Object();
    }

    protected a() {
    }

    private void c(java.lang.StringBuilder sb) {
        try {
            java.lang.Object l9 = l(this);
            sb.append("SUCCESS, result=[");
            sb.append(v(l9));
            sb.append("]");
        } catch (java.util.concurrent.CancellationException unused) {
            sb.append("CANCELLED");
        } catch (java.lang.RuntimeException e9) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e9.getClass());
            sb.append(" thrown from get()]");
        } catch (java.util.concurrent.ExecutionException e10) {
            sb.append("FAILURE, cause=[");
            sb.append(e10.getCause());
            sb.append("]");
        }
    }

    private static java.util.concurrent.CancellationException e(java.lang.String str, java.lang.Throwable th) {
        java.util.concurrent.CancellationException cancellationException = new java.util.concurrent.CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static java.lang.Object f(java.lang.Object obj) {
        obj.getClass();
        return obj;
    }

    private androidx.concurrent.futures.a.e g(androidx.concurrent.futures.a.e eVar) {
        androidx.concurrent.futures.a.e eVar2;
        do {
            eVar2 = this.f8387b;
        } while (!f8384f.a(this, eVar2, androidx.concurrent.futures.a.e.f8395d));
        androidx.concurrent.futures.a.e eVar3 = eVar;
        androidx.concurrent.futures.a.e eVar4 = eVar2;
        while (eVar4 != null) {
            androidx.concurrent.futures.a.e eVar5 = eVar4.f8398c;
            eVar4.f8398c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void h(androidx.concurrent.futures.a aVar) {
        aVar.r();
        aVar.d();
        androidx.concurrent.futures.a.e g9 = aVar.g(null);
        while (g9 != null) {
            androidx.concurrent.futures.a.e eVar = g9.f8398c;
            j(g9.f8396a, g9.f8397b);
            g9 = eVar;
        }
    }

    private static void j(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        try {
            executor.execute(runnable);
        } catch (java.lang.RuntimeException e9) {
            f8383e.log(java.util.logging.Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (java.lang.Throwable) e9);
        }
    }

    private java.lang.Object k(java.lang.Object obj) {
        if (obj instanceof androidx.concurrent.futures.a.c) {
            throw e("Task was cancelled.", ((androidx.concurrent.futures.a.c) obj).f8392b);
        }
        if (obj instanceof androidx.concurrent.futures.a.d) {
            throw new java.util.concurrent.ExecutionException(((androidx.concurrent.futures.a.d) obj).f8394a);
        }
        if (obj == f8385g) {
            return null;
        }
        return obj;
    }

    static java.lang.Object l(java.util.concurrent.Future future) {
        java.lang.Object obj;
        boolean z9 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (java.lang.InterruptedException unused) {
                z9 = true;
            } catch (java.lang.Throwable th) {
                if (z9) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            java.lang.Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void r() {
        androidx.concurrent.futures.a.h hVar;
        do {
            hVar = this.f8388c;
        } while (!f8384f.c(this, hVar, androidx.concurrent.futures.a.h.f8404c));
        while (hVar != null) {
            hVar.b();
            hVar = hVar.f8406b;
        }
    }

    private void s(androidx.concurrent.futures.a.h hVar) {
        hVar.f8405a = null;
        while (true) {
            androidx.concurrent.futures.a.h hVar2 = this.f8388c;
            if (hVar2 == androidx.concurrent.futures.a.h.f8404c) {
                return;
            }
            androidx.concurrent.futures.a.h hVar3 = null;
            while (hVar2 != null) {
                androidx.concurrent.futures.a.h hVar4 = hVar2.f8406b;
                if (hVar2.f8405a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f8406b = hVar4;
                    if (hVar3.f8405a == null) {
                        break;
                    }
                } else if (!f8384f.c(this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    private java.lang.String v(java.lang.Object obj) {
        return obj == this ? "this future" : java.lang.String.valueOf(obj);
    }

    @Override // Y4.d
    public final void a(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        f(runnable);
        f(executor);
        androidx.concurrent.futures.a.e eVar = this.f8387b;
        if (eVar != androidx.concurrent.futures.a.e.f8395d) {
            androidx.concurrent.futures.a.e eVar2 = new androidx.concurrent.futures.a.e(runnable, executor);
            do {
                eVar2.f8398c = eVar;
                if (f8384f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f8387b;
                }
            } while (eVar != androidx.concurrent.futures.a.e.f8395d);
        }
        j(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        java.lang.Object obj = this.f8386a;
        if (obj == null) {
            if (f8384f.b(this, obj, f8382d ? new androidx.concurrent.futures.a.c(z9, new java.util.concurrent.CancellationException("Future.cancel() was called.")) : z9 ? androidx.concurrent.futures.a.c.f8389c : androidx.concurrent.futures.a.c.f8390d)) {
                if (z9) {
                    m();
                }
                h(this);
                return true;
            }
        }
        return false;
    }

    protected void d() {
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long j9, java.util.concurrent.TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j9);
        if (java.lang.Thread.interrupted()) {
            throw new java.lang.InterruptedException();
        }
        java.lang.Object obj = this.f8386a;
        if (obj != null) {
            return k(obj);
        }
        long nanoTime = nanos > 0 ? java.lang.System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            androidx.concurrent.futures.a.h hVar = this.f8388c;
            if (hVar != androidx.concurrent.futures.a.h.f8404c) {
                androidx.concurrent.futures.a.h hVar2 = new androidx.concurrent.futures.a.h();
                do {
                    hVar2.a(hVar);
                    if (f8384f.c(this, hVar, hVar2)) {
                        do {
                            java.util.concurrent.locks.LockSupport.parkNanos(this, nanos);
                            if (java.lang.Thread.interrupted()) {
                                s(hVar2);
                                throw new java.lang.InterruptedException();
                            }
                            java.lang.Object obj2 = this.f8386a;
                            if (obj2 != null) {
                                return k(obj2);
                            }
                            nanos = nanoTime - java.lang.System.nanoTime();
                        } while (nanos >= 1000);
                        s(hVar2);
                    } else {
                        hVar = this.f8388c;
                    }
                } while (hVar != androidx.concurrent.futures.a.h.f8404c);
            }
            return k(this.f8386a);
        }
        while (nanos > 0) {
            java.lang.Object obj3 = this.f8386a;
            if (obj3 != null) {
                return k(obj3);
            }
            if (java.lang.Thread.interrupted()) {
                throw new java.lang.InterruptedException();
            }
            nanos = nanoTime - java.lang.System.nanoTime();
        }
        java.lang.String aVar = toString();
        java.lang.String obj4 = timeUnit.toString();
        java.util.Locale locale = java.util.Locale.ROOT;
        java.lang.String lowerCase = obj4.toLowerCase(locale);
        java.lang.String str = "Waited " + j9 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            java.lang.String str2 = str + " (plus ";
            long j10 = -nanos;
            long convert = timeUnit.convert(j10, java.util.concurrent.TimeUnit.NANOSECONDS);
            long nanos2 = j10 - timeUnit.toNanos(convert);
            boolean z9 = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                java.lang.String str3 = str2 + convert + " " + lowerCase;
                if (z9) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z9) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new java.util.concurrent.TimeoutException(str + " but future completed as timeout expired");
        }
        throw new java.util.concurrent.TimeoutException(str + " for " + aVar);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f8386a instanceof androidx.concurrent.futures.a.c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f8386a != null;
    }

    protected void m() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected java.lang.String q() {
        if (!(this instanceof java.util.concurrent.ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((java.util.concurrent.ScheduledFuture) this).getDelay(java.util.concurrent.TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean t(java.lang.Object obj) {
        if (obj == null) {
            obj = f8385g;
        }
        if (!f8384f.b(this, null, obj)) {
            return false;
        }
        h(this);
        return true;
    }

    public java.lang.String toString() {
        java.lang.String str;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            try {
                str = q();
            } catch (java.lang.RuntimeException e9) {
                str = "Exception thrown from implementation: " + e9.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                c(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    protected boolean u(java.lang.Throwable th) {
        if (!f8384f.b(this, null, new androidx.concurrent.futures.a.d((java.lang.Throwable) f(th)))) {
            return false;
        }
        h(this);
        return true;
    }

    protected final boolean w() {
        java.lang.Object obj = this.f8386a;
        return (obj instanceof androidx.concurrent.futures.a.c) && ((androidx.concurrent.futures.a.c) obj).f8391a;
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() {
        java.lang.Object obj;
        if (!java.lang.Thread.interrupted()) {
            java.lang.Object obj2 = this.f8386a;
            if (obj2 != null) {
                return k(obj2);
            }
            androidx.concurrent.futures.a.h hVar = this.f8388c;
            if (hVar != androidx.concurrent.futures.a.h.f8404c) {
                androidx.concurrent.futures.a.h hVar2 = new androidx.concurrent.futures.a.h();
                do {
                    hVar2.a(hVar);
                    if (f8384f.c(this, hVar, hVar2)) {
                        do {
                            java.util.concurrent.locks.LockSupport.park(this);
                            if (!java.lang.Thread.interrupted()) {
                                obj = this.f8386a;
                            } else {
                                s(hVar2);
                                throw new java.lang.InterruptedException();
                            }
                        } while (!(obj != null));
                        return k(obj);
                    }
                    hVar = this.f8388c;
                } while (hVar != androidx.concurrent.futures.a.h.f8404c);
            }
            return k(this.f8386a);
        }
        throw new java.lang.InterruptedException();
    }
}
