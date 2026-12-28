package c1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class i {

    /* renamed from: i, reason: collision with root package name */
    public static final ExecutorService f9283i = c1.c.a();

    /* renamed from: j, reason: collision with root package name */
    private static final Executor f9284j = c1.c.b();

    /* renamed from: k, reason: collision with root package name */
    public static final Executor f9285k = c1.b.c();

    /* renamed from: l, reason: collision with root package name */
    private static i f9286l = new i((Object) null);

    /* renamed from: m, reason: collision with root package name */
    private static i f9287m = new i(Boolean.TRUE);

    /* renamed from: n, reason: collision with root package name */
    private static i f9288n = new i(Boolean.FALSE);

    /* renamed from: o, reason: collision with root package name */
    private static i f9289o = new i(true);

    /* renamed from: b, reason: collision with root package name */
    private boolean f9291b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9292c;

    /* renamed from: d, reason: collision with root package name */
    private Object f9293d;

    /* renamed from: e, reason: collision with root package name */
    private Exception f9294e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f9295f;

    /* renamed from: g, reason: collision with root package name */
    private c1.k f9296g;

    /* renamed from: a, reason: collision with root package name */
    private final Object f9290a = new Object();

    /* renamed from: h, reason: collision with root package name */
    private List f9297h = new ArrayList();

    class a implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f9298a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.g f9299b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Executor f9300c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ c1.d f9301d;

        a(c1.j jVar, c1.g gVar, Executor executor, c1.d dVar) {
            this.f9298a = jVar;
            this.f9299b = gVar;
            this.f9300c = executor;
            this.f9301d = dVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i iVar) {
            i.j(this.f9298a, this.f9299b, iVar, this.f9300c, this.f9301d);
            return null;
        }
    }

    class b implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f9303a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.g f9304b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Executor f9305c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ c1.d f9306d;

        b(c1.j jVar, c1.g gVar, Executor executor, c1.d dVar) {
            this.f9303a = jVar;
            this.f9304b = gVar;
            this.f9305c = executor;
            this.f9306d = dVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i iVar) {
            i.i(this.f9303a, this.f9304b, iVar, this.f9305c, this.f9306d);
            return null;
        }
    }

    class c implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f9308a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.g f9309b;

        c(c1.d dVar, c1.g gVar) {
            this.f9308a = dVar;
            this.f9309b = gVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public i a(i iVar) {
            c1.d dVar = this.f9308a;
            return (dVar == null || !dVar.a()) ? iVar.z() ? i.s(iVar.u()) : iVar.x() ? i.h() : iVar.k(this.f9309b) : i.h();
        }
    }

    class d implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f9311a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.g f9312b;

        d(c1.d dVar, c1.g gVar) {
            this.f9311a = dVar;
            this.f9312b = gVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public i a(i iVar) {
            c1.d dVar = this.f9311a;
            return (dVar == null || !dVar.a()) ? iVar.z() ? i.s(iVar.u()) : iVar.x() ? i.h() : iVar.n(this.f9312b) : i.h();
        }
    }

    static class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f9314a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f9315b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1.g f9316c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f9317d;

        e(c1.d dVar, c1.j jVar, c1.g gVar, i iVar) {
            this.f9314a = dVar;
            this.f9315b = jVar;
            this.f9316c = gVar;
            this.f9317d = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c1.d dVar = this.f9314a;
            if (dVar != null && dVar.a()) {
                this.f9315b.b();
                return;
            }
            try {
                this.f9315b.d(this.f9316c.a(this.f9317d));
            } catch (CancellationException unused) {
                this.f9315b.b();
            } catch (Exception e5) {
                this.f9315b.c(e5);
            }
        }
    }

    static class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f9318a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f9319b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1.g f9320c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f9321d;

        class a implements c1.g {
            a() {
            }

            @Override // c1.g
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(i iVar) {
                c1.d dVar = f.this.f9318a;
                if (dVar != null && dVar.a()) {
                    f.this.f9319b.b();
                    return null;
                }
                if (iVar.x()) {
                    f.this.f9319b.b();
                } else if (iVar.z()) {
                    f.this.f9319b.c(iVar.u());
                } else {
                    f.this.f9319b.d(iVar.v());
                }
                return null;
            }
        }

        f(c1.d dVar, c1.j jVar, c1.g gVar, i iVar) {
            this.f9318a = dVar;
            this.f9319b = jVar;
            this.f9320c = gVar;
            this.f9321d = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c1.d dVar = this.f9318a;
            if (dVar != null && dVar.a()) {
                this.f9319b.b();
                return;
            }
            try {
                i iVar = (i) this.f9320c.a(this.f9321d);
                if (iVar == null) {
                    this.f9319b.d(null);
                } else {
                    iVar.k(new a());
                }
            } catch (CancellationException unused) {
                this.f9319b.b();
            } catch (Exception e5) {
                this.f9319b.c(e5);
            }
        }
    }

    static class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f9323a;

        g(c1.j jVar) {
            this.f9323a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9323a.g(null);
        }
    }

    static class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduledFuture f9324a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f9325b;

        h(ScheduledFuture scheduledFuture, c1.j jVar) {
            this.f9324a = scheduledFuture;
            this.f9325b = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9324a.cancel(true);
            this.f9325b.e();
        }
    }

    /* renamed from: c1.i$i, reason: collision with other inner class name */
    static class RunnableC0148i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.d f9326a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f9327b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Callable f9328c;

        RunnableC0148i(c1.d dVar, c1.j jVar, Callable callable) {
            this.f9326a = dVar;
            this.f9327b = jVar;
            this.f9328c = callable;
        }

        @Override // java.lang.Runnable
        public void run() {
            c1.d dVar = this.f9326a;
            if (dVar != null && dVar.a()) {
                this.f9327b.b();
                return;
            }
            try {
                this.f9327b.d(this.f9328c.call());
            } catch (CancellationException unused) {
                this.f9327b.b();
            } catch (Exception e5) {
                this.f9327b.c(e5);
            }
        }
    }

    static class j implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f9329a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1.j f9330b;

        j(AtomicBoolean atomicBoolean, c1.j jVar) {
            this.f9329a = atomicBoolean;
            this.f9330b = jVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i iVar) {
            if (this.f9329a.compareAndSet(false, true)) {
                this.f9330b.d(iVar);
                return null;
            }
            iVar.u();
            return null;
        }
    }

    static class k implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Collection f9331a;

        k(Collection collection) {
            this.f9331a = collection;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public List a(i iVar) {
            if (this.f9331a.size() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f9331a.iterator();
            while (it.hasNext()) {
                arrayList.add(((i) it.next()).v());
            }
            return arrayList;
        }
    }

    static class l implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f9332a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f9333b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f9334c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ AtomicInteger f9335d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ c1.j f9336e;

        l(Object obj, ArrayList arrayList, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, c1.j jVar) {
            this.f9332a = obj;
            this.f9333b = arrayList;
            this.f9334c = atomicBoolean;
            this.f9335d = atomicInteger;
            this.f9336e = jVar;
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(i iVar) {
            if (iVar.z()) {
                synchronized (this.f9332a) {
                    this.f9333b.add(iVar.u());
                }
            }
            if (iVar.x()) {
                this.f9334c.set(true);
            }
            if (this.f9335d.decrementAndGet() == 0) {
                if (this.f9333b.size() != 0) {
                    if (this.f9333b.size() == 1) {
                        this.f9336e.c((Exception) this.f9333b.get(0));
                    } else {
                        this.f9336e.c(new C0628a(String.format("There were %d exceptions.", Integer.valueOf(this.f9333b.size())), this.f9333b));
                    }
                } else if (this.f9334c.get()) {
                    this.f9336e.b();
                } else {
                    this.f9336e.d(null);
                }
            }
            return null;
        }
    }

    public interface m {
    }

    i() {
    }

    private void G() {
        synchronized (this.f9290a) {
            Iterator it = this.f9297h.iterator();
            while (it.hasNext()) {
                try {
                    ((c1.g) it.next()).a(this);
                } catch (RuntimeException e5) {
                    throw e5;
                } catch (Exception e6) {
                    throw new RuntimeException(e6);
                }
            }
            this.f9297h = null;
        }
    }

    public static i L(Collection collection) {
        if (collection.size() == 0) {
            return t(null);
        }
        c1.j jVar = new c1.j();
        ArrayList arrayList = new ArrayList();
        Object obj = new Object();
        AtomicInteger atomicInteger = new AtomicInteger(collection.size());
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((i) it.next()).k(new l(obj, arrayList, atomicBoolean, atomicInteger, jVar));
        }
        return jVar.a();
    }

    public static i M(Collection collection) {
        return L(collection).A(new k(collection));
    }

    public static i N(Collection collection) {
        if (collection.size() == 0) {
            return t(null);
        }
        c1.j jVar = new c1.j();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ((i) it.next()).k(new j(atomicBoolean, jVar));
        }
        return jVar.a();
    }

    public static i c(Callable callable, c1.d dVar) {
        return e(callable, f9284j, dVar);
    }

    public static i d(Callable callable, Executor executor) {
        return e(callable, executor, null);
    }

    public static i e(Callable callable, Executor executor, c1.d dVar) {
        c1.j jVar = new c1.j();
        try {
            executor.execute(new RunnableC0148i(dVar, jVar, callable));
        } catch (Exception e5) {
            jVar.c(new c1.h(e5));
        }
        return jVar.a();
    }

    public static i f(Callable callable) {
        return e(callable, f9283i, null);
    }

    public static i g(Callable callable, c1.d dVar) {
        return e(callable, f9283i, dVar);
    }

    public static i h() {
        return f9289o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(c1.j jVar, c1.g gVar, i iVar, Executor executor, c1.d dVar) {
        try {
            executor.execute(new f(dVar, jVar, gVar, iVar));
        } catch (Exception e5) {
            jVar.c(new c1.h(e5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(c1.j jVar, c1.g gVar, i iVar, Executor executor, c1.d dVar) {
        try {
            executor.execute(new e(dVar, jVar, gVar, iVar));
        } catch (Exception e5) {
            jVar.c(new c1.h(e5));
        }
    }

    public static i q(long j5, c1.d dVar) {
        return r(j5, c1.c.d(), dVar);
    }

    static i r(long j5, ScheduledExecutorService scheduledExecutorService, c1.d dVar) {
        if (dVar != null && dVar.a()) {
            return h();
        }
        if (j5 <= 0) {
            return t(null);
        }
        c1.j jVar = new c1.j();
        ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new g(jVar), j5, TimeUnit.MILLISECONDS);
        if (dVar != null) {
            dVar.b(new h(schedule, jVar));
        }
        return jVar.a();
    }

    public static i s(Exception exc) {
        c1.j jVar = new c1.j();
        jVar.c(exc);
        return jVar.a();
    }

    public static i t(Object obj) {
        if (obj == null) {
            return f9286l;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? f9287m : f9288n;
        }
        c1.j jVar = new c1.j();
        jVar.d(obj);
        return jVar.a();
    }

    public static m w() {
        return null;
    }

    public i A(c1.g gVar) {
        return B(gVar, f9284j, null);
    }

    public i B(c1.g gVar, Executor executor, c1.d dVar) {
        return o(new c(dVar, gVar), executor);
    }

    public i C(c1.g gVar) {
        return E(gVar, f9284j);
    }

    public i D(c1.g gVar, c1.d dVar) {
        return F(gVar, f9284j, dVar);
    }

    public i E(c1.g gVar, Executor executor) {
        return F(gVar, executor, null);
    }

    public i F(c1.g gVar, Executor executor, c1.d dVar) {
        return o(new d(dVar, gVar), executor);
    }

    boolean H() {
        synchronized (this.f9290a) {
            try {
                if (this.f9291b) {
                    return false;
                }
                this.f9291b = true;
                this.f9292c = true;
                this.f9290a.notifyAll();
                G();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean I(Exception exc) {
        synchronized (this.f9290a) {
            try {
                if (this.f9291b) {
                    return false;
                }
                this.f9291b = true;
                this.f9294e = exc;
                this.f9295f = false;
                this.f9290a.notifyAll();
                G();
                if (!this.f9295f) {
                    w();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean J(Object obj) {
        synchronized (this.f9290a) {
            try {
                if (this.f9291b) {
                    return false;
                }
                this.f9291b = true;
                this.f9293d = obj;
                this.f9290a.notifyAll();
                G();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void K() {
        synchronized (this.f9290a) {
            try {
                if (!y()) {
                    this.f9290a.wait();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public i k(c1.g gVar) {
        return m(gVar, f9284j, null);
    }

    public i l(c1.g gVar, Executor executor) {
        return m(gVar, executor, null);
    }

    public i m(c1.g gVar, Executor executor, c1.d dVar) {
        c1.g gVar2;
        Executor executor2;
        c1.d dVar2;
        c1.j jVar = new c1.j();
        synchronized (this.f9290a) {
            try {
                try {
                    boolean y5 = y();
                    if (y5) {
                        gVar2 = gVar;
                        executor2 = executor;
                        dVar2 = dVar;
                    } else {
                        gVar2 = gVar;
                        executor2 = executor;
                        dVar2 = dVar;
                        this.f9297h.add(new a(jVar, gVar2, executor2, dVar2));
                    }
                    if (y5) {
                        j(jVar, gVar2, this, executor2, dVar2);
                    }
                    return jVar.a();
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public i n(c1.g gVar) {
        return p(gVar, f9284j, null);
    }

    public i o(c1.g gVar, Executor executor) {
        return p(gVar, executor, null);
    }

    public i p(c1.g gVar, Executor executor, c1.d dVar) {
        c1.g gVar2;
        Executor executor2;
        c1.d dVar2;
        c1.j jVar = new c1.j();
        synchronized (this.f9290a) {
            try {
                try {
                    boolean y5 = y();
                    if (y5) {
                        gVar2 = gVar;
                        executor2 = executor;
                        dVar2 = dVar;
                    } else {
                        gVar2 = gVar;
                        executor2 = executor;
                        dVar2 = dVar;
                        this.f9297h.add(new b(jVar, gVar2, executor2, dVar2));
                    }
                    if (y5) {
                        i(jVar, gVar2, this, executor2, dVar2);
                    }
                    return jVar.a();
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public Exception u() {
        Exception exc;
        synchronized (this.f9290a) {
            try {
                if (this.f9294e != null) {
                    this.f9295f = true;
                }
                exc = this.f9294e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public Object v() {
        Object obj;
        synchronized (this.f9290a) {
            obj = this.f9293d;
        }
        return obj;
    }

    public boolean x() {
        boolean z5;
        synchronized (this.f9290a) {
            z5 = this.f9292c;
        }
        return z5;
    }

    public boolean y() {
        boolean z5;
        synchronized (this.f9290a) {
            z5 = this.f9291b;
        }
        return z5;
    }

    public boolean z() {
        boolean z5;
        synchronized (this.f9290a) {
            z5 = u() != null;
        }
        return z5;
    }

    private i(Object obj) {
        J(obj);
    }

    private i(boolean z5) {
        if (z5) {
            H();
        } else {
            J(null);
        }
    }
}
