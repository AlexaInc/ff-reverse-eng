package g2;

import G7.G;
import g2.c;
import g2.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {

    /* renamed from: j, reason: collision with root package name */
    public static final a f18891j = new a(null);

    /* renamed from: k, reason: collision with root package name */
    public static final ExecutorService f18892k;

    /* renamed from: l, reason: collision with root package name */
    private static final Executor f18893l;

    /* renamed from: m, reason: collision with root package name */
    public static final Executor f18894m;

    /* renamed from: n, reason: collision with root package name */
    private static final o f18895n;

    /* renamed from: o, reason: collision with root package name */
    private static final o f18896o;

    /* renamed from: p, reason: collision with root package name */
    private static final o f18897p;

    /* renamed from: q, reason: collision with root package name */
    private static final o f18898q;

    /* renamed from: a, reason: collision with root package name */
    private final ReentrantLock f18899a;

    /* renamed from: b, reason: collision with root package name */
    private final Condition f18900b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f18901c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f18902d;

    /* renamed from: e, reason: collision with root package name */
    private Object f18903e;

    /* renamed from: f, reason: collision with root package name */
    private Exception f18904f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f18905g;

    /* renamed from: h, reason: collision with root package name */
    private q f18906h;

    /* renamed from: i, reason: collision with root package name */
    private List f18907i;

    public static final class a {

        /* renamed from: g2.o$a$a, reason: collision with other inner class name */
        static final class C0217a implements f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ ReentrantLock f18908a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AtomicBoolean f18909b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ AtomicInteger f18910c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ ArrayList f18911d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ p f18912e;

            C0217a(ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ArrayList arrayList, p pVar) {
                this.f18908a = reentrantLock;
                this.f18909b = atomicBoolean;
                this.f18910c = atomicInteger;
                this.f18911d = arrayList;
                this.f18912e = pVar;
            }

            @Override // g2.f
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void a(o oVar) {
                Intrinsics.checkNotNullParameter(oVar, "it");
                if (oVar.u()) {
                    ReentrantLock reentrantLock = this.f18908a;
                    ArrayList arrayList = this.f18911d;
                    reentrantLock.lock();
                    try {
                        arrayList.add(oVar.q());
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                if (oVar.s()) {
                    this.f18909b.set(true);
                }
                if (this.f18910c.decrementAndGet() == 0) {
                    if (this.f18911d.size() != 0) {
                        if (this.f18911d.size() == 1) {
                            this.f18912e.c((Exception) this.f18911d.get(0));
                        } else {
                            G g5 = G.a;
                            String format = String.format("There were %d exceptions.", Arrays.copyOf(new Object[]{Integer.valueOf(this.f18911d.size())}, 1));
                            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
                            this.f18912e.c(new C1505a(format, this.f18911d));
                        }
                    } else if (this.f18909b.get()) {
                        this.f18912e.b();
                    } else {
                        this.f18912e.d(null);
                    }
                }
                return null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(d dVar, p pVar, Callable callable) {
            Intrinsics.checkNotNullParameter(pVar, "$tcs");
            Intrinsics.checkNotNullParameter(callable, "$callable");
            if (dVar != null && dVar.a()) {
                pVar.b();
                return;
            }
            try {
                pVar.d(callable.call());
            } catch (CancellationException unused) {
                pVar.b();
            } catch (Exception e5) {
                pVar.c(e5);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void m(final p pVar, final f fVar, final o oVar, Executor executor, final d dVar) {
            try {
                executor.execute(new Runnable() { // from class: g2.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.n(d.this, pVar, fVar, oVar);
                    }
                });
            } catch (Exception e5) {
                pVar.c(new g(e5));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void n(final d dVar, final p pVar, f fVar, o oVar) {
            Intrinsics.checkNotNullParameter(pVar, "$tcs");
            Intrinsics.checkNotNullParameter(fVar, "$continuation");
            Intrinsics.checkNotNullParameter(oVar, "$task");
            if (dVar != null && dVar.a()) {
                pVar.b();
                return;
            }
            try {
                o oVar2 = (o) fVar.a(oVar);
                if (oVar2 == null) {
                    pVar.d(null);
                } else {
                    oVar2.i(new f() { // from class: g2.n
                        @Override // g2.f
                        public final Object a(o oVar3) {
                            Void o5;
                            o5 = o.a.o(d.this, pVar, oVar3);
                            return o5;
                        }
                    });
                }
            } catch (CancellationException unused) {
                pVar.b();
            } catch (Exception e5) {
                pVar.c(e5);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Void o(d dVar, p pVar, o oVar) {
            Intrinsics.checkNotNullParameter(pVar, "$tcs");
            Intrinsics.checkNotNullParameter(oVar, "task");
            if (dVar != null && dVar.a()) {
                pVar.b();
                return null;
            }
            if (oVar.s()) {
                pVar.b();
            } else if (oVar.u()) {
                pVar.c(oVar.q());
            } else {
                pVar.d(oVar.r());
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void p(final p pVar, final f fVar, final o oVar, Executor executor, final d dVar) {
            try {
                executor.execute(new Runnable() { // from class: g2.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.q(d.this, pVar, fVar, oVar);
                    }
                });
            } catch (Exception e5) {
                pVar.c(new g(e5));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(d dVar, p pVar, f fVar, o oVar) {
            Intrinsics.checkNotNullParameter(pVar, "$tcs");
            Intrinsics.checkNotNullParameter(fVar, "$continuation");
            Intrinsics.checkNotNullParameter(oVar, "$task");
            if (dVar != null && dVar.a()) {
                pVar.b();
                return;
            }
            try {
                pVar.d(fVar.a(oVar));
            } catch (CancellationException unused) {
                pVar.b();
            } catch (Exception e5) {
                pVar.c(e5);
            }
        }

        public final o g(Callable callable, Executor executor) {
            Intrinsics.checkNotNullParameter(callable, "callable");
            Intrinsics.checkNotNullParameter(executor, "executor");
            return h(callable, executor, null);
        }

        public final o h(final Callable callable, Executor executor, final d dVar) {
            Intrinsics.checkNotNullParameter(callable, "callable");
            Intrinsics.checkNotNullParameter(executor, "executor");
            final p pVar = new p();
            try {
                executor.execute(new Runnable() { // from class: g2.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a.i(d.this, pVar, callable);
                    }
                });
            } catch (Exception e5) {
                pVar.c(new g(e5));
            }
            return pVar.a();
        }

        public final o j(Callable callable) {
            Intrinsics.checkNotNullParameter(callable, "callable");
            return h(callable, o.f18892k, null);
        }

        public final o k(Callable callable, d dVar) {
            Intrinsics.checkNotNullParameter(callable, "callable");
            return h(callable, o.f18892k, dVar);
        }

        public final o l() {
            return o.f18898q;
        }

        public final o r(Exception exc) {
            p pVar = new p();
            pVar.c(exc);
            return pVar.a();
        }

        public final o s(Object obj) {
            if (obj == null) {
                return o.f18895n;
            }
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue() ? o.f18896o : o.f18897p;
            }
            p pVar = new p();
            pVar.d(obj);
            return pVar.a();
        }

        public final o t(Collection collection) {
            Intrinsics.checkNotNullParameter(collection, "tasks");
            if (collection.isEmpty()) {
                return s(null);
            }
            p pVar = new p();
            ArrayList arrayList = new ArrayList();
            ReentrantLock reentrantLock = new ReentrantLock();
            AtomicInteger atomicInteger = new AtomicInteger(collection.size());
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((o) it.next()).i(new C0217a(reentrantLock, atomicBoolean, atomicInteger, arrayList, pVar));
            }
            return pVar.a();
        }

        private a() {
        }
    }

    static {
        c.a aVar = c.f18854d;
        f18892k = aVar.b();
        f18893l = aVar.c();
        f18894m = b.f18848b.b();
        f18895n = new o((Object) null);
        f18896o = new o(Boolean.TRUE);
        f18897p = new o(Boolean.FALSE);
        f18898q = new o(true);
    }

    public o() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f18899a = reentrantLock;
        this.f18900b = reentrantLock.newCondition();
        this.f18907i = new ArrayList();
    }

    public static final o h(Callable callable) {
        return f18891j.j(callable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void m(p pVar, f fVar, Executor executor, d dVar, o oVar) {
        Intrinsics.checkNotNullParameter(pVar, "$tcs");
        Intrinsics.checkNotNullParameter(fVar, "$continuation");
        Intrinsics.checkNotNullParameter(executor, "$executor");
        Intrinsics.checkNotNullParameter(oVar, "task");
        f18891j.p(pVar, fVar, oVar, executor, dVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void p(p pVar, f fVar, Executor executor, d dVar, o oVar) {
        Intrinsics.checkNotNullParameter(pVar, "$tcs");
        Intrinsics.checkNotNullParameter(fVar, "$continuation");
        Intrinsics.checkNotNullParameter(executor, "$executor");
        Intrinsics.checkNotNullParameter(oVar, "task");
        f18891j.m(pVar, fVar, oVar, executor, dVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o y(d dVar, f fVar, o oVar) {
        Intrinsics.checkNotNullParameter(fVar, "$continuation");
        Intrinsics.checkNotNullParameter(oVar, "task");
        return (dVar == null || !dVar.a()) ? oVar.u() ? f18891j.r(oVar.q()) : oVar.s() ? f18891j.l() : oVar.i(fVar) : f18891j.l();
    }

    private final void z() {
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            List list = this.f18907i;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        ((f) it.next()).a(this);
                    } catch (RuntimeException e5) {
                        throw e5;
                    } catch (Throwable th) {
                        throw new RuntimeException(th);
                    }
                }
            }
            this.f18907i = null;
            Unit unit = Unit.a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean A() {
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            if (this.f18901c) {
                reentrantLock.unlock();
                return false;
            }
            this.f18901c = true;
            this.f18902d = true;
            this.f18900b.signalAll();
            z();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean B(Exception exc) {
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            if (this.f18901c) {
                return false;
            }
            this.f18901c = true;
            this.f18904f = exc;
            this.f18905g = false;
            this.f18900b.signalAll();
            z();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean C(Object obj) {
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            if (this.f18901c) {
                reentrantLock.unlock();
                return false;
            }
            this.f18901c = true;
            this.f18903e = obj;
            this.f18900b.signalAll();
            z();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final o i(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        return l(fVar, f18893l, null);
    }

    public final o j(f fVar, d dVar) {
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        return l(fVar, f18893l, dVar);
    }

    public final o k(f fVar, Executor executor) {
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        return l(fVar, executor, null);
    }

    public final o l(final f fVar, final Executor executor, final d dVar) {
        List list;
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        final p pVar = new p();
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            boolean t5 = t();
            if (!t5 && (list = this.f18907i) != null) {
                list.add(new f() { // from class: g2.h
                    @Override // g2.f
                    public final Object a(o oVar) {
                        Void m5;
                        m5 = o.m(p.this, fVar, executor, dVar, oVar);
                        return m5;
                    }
                });
            }
            Unit unit = Unit.a;
            reentrantLock.unlock();
            if (t5) {
                f18891j.p(pVar, fVar, this, executor, dVar);
            }
            return pVar.a();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final o n(f fVar, Executor executor) {
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        return o(fVar, executor, null);
    }

    public final o o(final f fVar, final Executor executor, final d dVar) {
        List list;
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        final p pVar = new p();
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            boolean t5 = t();
            if (!t5 && (list = this.f18907i) != null) {
                list.add(new f() { // from class: g2.j
                    @Override // g2.f
                    public final Object a(o oVar) {
                        Void p5;
                        p5 = o.p(p.this, fVar, executor, dVar, oVar);
                        return p5;
                    }
                });
            }
            Unit unit = Unit.a;
            reentrantLock.unlock();
            if (t5) {
                f18891j.m(pVar, fVar, this, executor, dVar);
            }
            return pVar.a();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Exception q() {
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            if (this.f18904f != null) {
                this.f18905g = true;
            }
            Exception exc = this.f18904f;
            reentrantLock.unlock();
            return exc;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Object r() {
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            return this.f18903e;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean s() {
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            return this.f18902d;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean t() {
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            return this.f18901c;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean u() {
        ReentrantLock reentrantLock = this.f18899a;
        reentrantLock.lock();
        try {
            return this.f18904f != null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final o v(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        return x(fVar, f18893l, null);
    }

    public final o w(f fVar, Executor executor) {
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        return x(fVar, executor, null);
    }

    public final o x(final f fVar, Executor executor, final d dVar) {
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        return n(new f() { // from class: g2.i
            @Override // g2.f
            public final Object a(o oVar) {
                o y5;
                y5 = o.y(d.this, fVar, oVar);
                return y5;
            }
        }, executor);
    }

    private o(Object obj) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f18899a = reentrantLock;
        this.f18900b = reentrantLock.newCondition();
        this.f18907i = new ArrayList();
        C(obj);
    }

    private o(boolean z5) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f18899a = reentrantLock;
        this.f18900b = reentrantLock.newCondition();
        this.f18907i = new ArrayList();
        if (z5) {
            A();
        } else {
            C(null);
        }
    }
}
