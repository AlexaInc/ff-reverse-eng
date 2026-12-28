package androidx.concurrent.futures;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a implements Y4.d {

    /* renamed from: d, reason: collision with root package name */
    static final boolean f5439d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    private static final Logger f5440e = Logger.getLogger(a.class.getName());

    /* renamed from: f, reason: collision with root package name */
    static final b f5441f;

    /* renamed from: g, reason: collision with root package name */
    private static final Object f5442g;

    /* renamed from: a, reason: collision with root package name */
    volatile Object f5443a;

    /* renamed from: b, reason: collision with root package name */
    volatile e f5444b;

    /* renamed from: c, reason: collision with root package name */
    volatile h f5445c;

    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, h hVar, h hVar2);

        abstract void d(h hVar, h hVar2);

        abstract void e(h hVar, Thread thread);
    }

    private static final class c {

        /* renamed from: c, reason: collision with root package name */
        static final c f5446c;

        /* renamed from: d, reason: collision with root package name */
        static final c f5447d;

        /* renamed from: a, reason: collision with root package name */
        final boolean f5448a;

        /* renamed from: b, reason: collision with root package name */
        final Throwable f5449b;

        static {
            if (a.f5439d) {
                f5447d = null;
                f5446c = null;
            } else {
                f5447d = new c(false, null);
                f5446c = new c(true, null);
            }
        }

        c(boolean z5, Throwable th) {
            this.f5448a = z5;
            this.f5449b = th;
        }
    }

    private static final class d {

        /* renamed from: b, reason: collision with root package name */
        static final d f5450b = new d(new C0088a("Failure occurred while trying to finish a future."));

        /* renamed from: a, reason: collision with root package name */
        final Throwable f5451a;

        /* renamed from: androidx.concurrent.futures.a$d$a, reason: collision with other inner class name */
        class C0088a extends Throwable {
            C0088a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f5451a = (Throwable) a.f(th);
        }
    }

    private static final class e {

        /* renamed from: d, reason: collision with root package name */
        static final e f5452d = new e(null, null);

        /* renamed from: a, reason: collision with root package name */
        final Runnable f5453a;

        /* renamed from: b, reason: collision with root package name */
        final Executor f5454b;

        /* renamed from: c, reason: collision with root package name */
        e f5455c;

        e(Runnable runnable, Executor executor) {
            this.f5453a = runnable;
            this.f5454b = executor;
        }
    }

    private static final class f extends b {

        /* renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5456a;

        /* renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5457b;

        /* renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5458c;

        /* renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5459d;

        /* renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5460e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f5456a = atomicReferenceFieldUpdater;
            this.f5457b = atomicReferenceFieldUpdater2;
            this.f5458c = atomicReferenceFieldUpdater3;
            this.f5459d = atomicReferenceFieldUpdater4;
            this.f5460e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f5459d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f5460e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            return androidx.concurrent.futures.b.a(this.f5458c, aVar, hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            this.f5457b.lazySet(hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            this.f5456a.lazySet(hVar, thread);
        }
    }

    private static final class g extends b {
        g() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5444b != eVar) {
                        return false;
                    }
                    aVar.f5444b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5443a != obj) {
                        return false;
                    }
                    aVar.f5443a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5445c != hVar) {
                        return false;
                    }
                    aVar.f5445c = hVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            hVar.f5463b = hVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            hVar.f5462a = thread;
        }
    }

    private static final class h {

        /* renamed from: c, reason: collision with root package name */
        static final h f5461c = new h(false);

        /* renamed from: a, reason: collision with root package name */
        volatile Thread f5462a;

        /* renamed from: b, reason: collision with root package name */
        volatile h f5463b;

        h(boolean z5) {
        }

        void a(h hVar) {
            a.f5441f.d(this, hVar);
        }

        void b() {
            Thread thread = this.f5462a;
            if (thread != null) {
                this.f5462a = null;
                LockSupport.unpark(thread);
            }
        }

        h() {
            a.f5441f.e(this, Thread.currentThread());
        }
    }

    static {
        b gVar;
        try {
            gVar = new f(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g();
        }
        f5441f = gVar;
        if (th != null) {
            f5440e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f5442g = new Object();
    }

    protected a() {
    }

    private void c(StringBuilder sb) {
        try {
            Object l5 = l(this);
            sb.append("SUCCESS, result=[");
            sb.append(v(l5));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e5) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e5.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e6) {
            sb.append("FAILURE, cause=[");
            sb.append(e6.getCause());
            sb.append("]");
        }
    }

    private static CancellationException e(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object f(Object obj) {
        obj.getClass();
        return obj;
    }

    private e g(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f5444b;
        } while (!f5441f.a(this, eVar2, e.f5452d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f5455c;
            eVar4.f5455c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void h(a aVar) {
        aVar.r();
        aVar.d();
        e g5 = aVar.g(null);
        while (g5 != null) {
            e eVar = g5.f5455c;
            j(g5.f5453a, g5.f5454b);
            g5 = eVar;
        }
    }

    private static void j(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e5) {
            f5440e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e5);
        }
    }

    private Object k(Object obj) {
        if (obj instanceof c) {
            throw e("Task was cancelled.", ((c) obj).f5449b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f5451a);
        }
        if (obj == f5442g) {
            return null;
        }
        return obj;
    }

    static Object l(Future future) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void r() {
        h hVar;
        do {
            hVar = this.f5445c;
        } while (!f5441f.c(this, hVar, h.f5461c));
        while (hVar != null) {
            hVar.b();
            hVar = hVar.f5463b;
        }
    }

    private void s(h hVar) {
        hVar.f5462a = null;
        while (true) {
            h hVar2 = this.f5445c;
            if (hVar2 == h.f5461c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f5463b;
                if (hVar2.f5462a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f5463b = hVar4;
                    if (hVar3.f5462a == null) {
                        break;
                    }
                } else if (!f5441f.c(this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    private String v(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // Y4.d
    public final void a(Runnable runnable, Executor executor) {
        f(runnable);
        f(executor);
        e eVar = this.f5444b;
        if (eVar != e.f5452d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f5455c = eVar;
                if (f5441f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f5444b;
                }
            } while (eVar != e.f5452d);
        }
        j(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        Object obj = this.f5443a;
        if (obj == null) {
            if (f5441f.b(this, obj, f5439d ? new c(z5, new CancellationException("Future.cancel() was called.")) : z5 ? c.f5446c : c.f5447d)) {
                if (z5) {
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
    public final Object get(long j5, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j5);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f5443a;
        if (obj != null) {
            return k(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f5445c;
            if (hVar != h.f5461c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f5441f.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                s(hVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f5443a;
                            if (obj2 != null) {
                                return k(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        s(hVar2);
                    } else {
                        hVar = this.f5445c;
                    }
                } while (hVar != h.f5461c);
            }
            return k(this.f5443a);
        }
        while (nanos > 0) {
            Object obj3 = this.f5443a;
            if (obj3 != null) {
                return k(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String aVar = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j5 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j6 = -nanos;
            long convert = timeUnit.convert(j6, TimeUnit.NANOSECONDS);
            long nanos2 = j6 - timeUnit.toNanos(convert);
            boolean z5 = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str3 = str2 + convert + " " + lowerCase;
                if (z5) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z5) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + aVar);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5443a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f5443a != null;
    }

    protected void m() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String q() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean t(Object obj) {
        if (obj == null) {
            obj = f5442g;
        }
        if (!f5441f.b(this, null, obj)) {
            return false;
        }
        h(this);
        return true;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            try {
                str = q();
            } catch (RuntimeException e5) {
                str = "Exception thrown from implementation: " + e5.getClass();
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

    protected boolean u(Throwable th) {
        if (!f5441f.b(this, null, new d((Throwable) f(th)))) {
            return false;
        }
        h(this);
        return true;
    }

    protected final boolean w() {
        Object obj = this.f5443a;
        return (obj instanceof c) && ((c) obj).f5448a;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5443a;
            if (obj2 != null) {
                return k(obj2);
            }
            h hVar = this.f5445c;
            if (hVar != h.f5461c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f5441f.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5443a;
                            } else {
                                s(hVar2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return k(obj);
                    }
                    hVar = this.f5445c;
                } while (hVar != h.f5461c);
            }
            return k(this.f5443a);
        }
        throw new InterruptedException();
    }
}
