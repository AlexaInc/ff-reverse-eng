package g2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o {

    /* renamed from: j, reason: collision with root package name */
    public static final g2.o.a f24091j = new g2.o.a(null);

    /* renamed from: k, reason: collision with root package name */
    public static final java.util.concurrent.ExecutorService f24092k;

    /* renamed from: l, reason: collision with root package name */
    private static final java.util.concurrent.Executor f24093l;

    /* renamed from: m, reason: collision with root package name */
    public static final java.util.concurrent.Executor f24094m;

    /* renamed from: n, reason: collision with root package name */
    private static final g2.o f24095n;

    /* renamed from: o, reason: collision with root package name */
    private static final g2.o f24096o;

    /* renamed from: p, reason: collision with root package name */
    private static final g2.o f24097p;

    /* renamed from: q, reason: collision with root package name */
    private static final g2.o f24098q;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.locks.ReentrantLock f24099a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.locks.Condition f24100b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f24101c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f24102d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.Object f24103e;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.Exception f24104f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f24105g;

    /* renamed from: h, reason: collision with root package name */
    private g2.q f24106h;

    /* renamed from: i, reason: collision with root package name */
    private java.util.List f24107i;

    public static final class a {

        /* renamed from: g2.o$a$a, reason: collision with other inner class name */
        static final class C0316a implements g2.f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ java.util.concurrent.locks.ReentrantLock f24108a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean f24109b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ java.util.concurrent.atomic.AtomicInteger f24110c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ java.util.ArrayList f24111d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ g2.p f24112e;

            C0316a(java.util.concurrent.locks.ReentrantLock reentrantLock, java.util.concurrent.atomic.AtomicBoolean atomicBoolean, java.util.concurrent.atomic.AtomicInteger atomicInteger, java.util.ArrayList arrayList, g2.p pVar) {
                this.f24108a = reentrantLock;
                this.f24109b = atomicBoolean;
                this.f24110c = atomicInteger;
                this.f24111d = arrayList;
                this.f24112e = pVar;
            }

            @Override // g2.f
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final java.lang.Void a(g2.o it) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
                if (it.u()) {
                    java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24108a;
                    java.util.ArrayList arrayList = this.f24111d;
                    reentrantLock.lock();
                    try {
                        arrayList.add(it.q());
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                if (it.s()) {
                    this.f24109b.set(true);
                }
                if (this.f24110c.decrementAndGet() == 0) {
                    if (this.f24111d.size() != 0) {
                        if (this.f24111d.size() == 1) {
                            this.f24112e.c((java.lang.Exception) this.f24111d.get(0));
                        } else {
                            G7.G g9 = G7.G.f1234a;
                            java.lang.String format = java.lang.String.format("There were %d exceptions.", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(this.f24111d.size())}, 1));
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
                            this.f24112e.c(new g2.C1989a(format, this.f24111d));
                        }
                    } else if (this.f24109b.get()) {
                        this.f24112e.b();
                    } else {
                        this.f24112e.d(null);
                    }
                }
                return null;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(g2.d dVar, g2.p tcs, java.util.concurrent.Callable callable) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tcs, "$tcs");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callable, "$callable");
            if (dVar != null && dVar.a()) {
                tcs.b();
                return;
            }
            try {
                tcs.d(callable.call());
            } catch (java.util.concurrent.CancellationException unused) {
                tcs.b();
            } catch (java.lang.Exception e9) {
                tcs.c(e9);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void m(final g2.p pVar, final g2.f fVar, final g2.o oVar, java.util.concurrent.Executor executor, final g2.d dVar) {
            try {
                executor.execute(new java.lang.Runnable() { // from class: g2.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        g2.o.a.n(g2.d.this, pVar, fVar, oVar);
                    }
                });
            } catch (java.lang.Exception e9) {
                pVar.c(new g2.g(e9));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void n(final g2.d dVar, final g2.p tcs, g2.f continuation, g2.o task) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tcs, "$tcs");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "$continuation");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "$task");
            if (dVar != null && dVar.a()) {
                tcs.b();
                return;
            }
            try {
                g2.o oVar = (g2.o) continuation.a(task);
                if (oVar == null) {
                    tcs.d(null);
                } else {
                    oVar.i(new g2.f() { // from class: g2.n
                        @Override // g2.f
                        public final java.lang.Object a(g2.o oVar2) {
                            java.lang.Void o9;
                            o9 = g2.o.a.o(g2.d.this, tcs, oVar2);
                            return o9;
                        }
                    });
                }
            } catch (java.util.concurrent.CancellationException unused) {
                tcs.b();
            } catch (java.lang.Exception e9) {
                tcs.c(e9);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.Void o(g2.d dVar, g2.p tcs, g2.o task) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tcs, "$tcs");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "task");
            if (dVar != null && dVar.a()) {
                tcs.b();
                return null;
            }
            if (task.s()) {
                tcs.b();
            } else if (task.u()) {
                tcs.c(task.q());
            } else {
                tcs.d(task.r());
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void p(final g2.p pVar, final g2.f fVar, final g2.o oVar, java.util.concurrent.Executor executor, final g2.d dVar) {
            try {
                executor.execute(new java.lang.Runnable() { // from class: g2.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        g2.o.a.q(g2.d.this, pVar, fVar, oVar);
                    }
                });
            } catch (java.lang.Exception e9) {
                pVar.c(new g2.g(e9));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(g2.d dVar, g2.p tcs, g2.f continuation, g2.o task) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tcs, "$tcs");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "$continuation");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "$task");
            if (dVar != null && dVar.a()) {
                tcs.b();
                return;
            }
            try {
                tcs.d(continuation.a(task));
            } catch (java.util.concurrent.CancellationException unused) {
                tcs.b();
            } catch (java.lang.Exception e9) {
                tcs.c(e9);
            }
        }

        public final g2.o g(java.util.concurrent.Callable callable, java.util.concurrent.Executor executor) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callable, "callable");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
            return h(callable, executor, null);
        }

        public final g2.o h(final java.util.concurrent.Callable callable, java.util.concurrent.Executor executor, final g2.d dVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callable, "callable");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
            final g2.p pVar = new g2.p();
            try {
                executor.execute(new java.lang.Runnable() { // from class: g2.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        g2.o.a.i(g2.d.this, pVar, callable);
                    }
                });
            } catch (java.lang.Exception e9) {
                pVar.c(new g2.g(e9));
            }
            return pVar.a();
        }

        public final g2.o j(java.util.concurrent.Callable callable) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callable, "callable");
            return h(callable, g2.o.f24092k, null);
        }

        public final g2.o k(java.util.concurrent.Callable callable, g2.d dVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callable, "callable");
            return h(callable, g2.o.f24092k, dVar);
        }

        public final g2.o l() {
            return g2.o.f24098q;
        }

        public final g2.o r(java.lang.Exception exc) {
            g2.p pVar = new g2.p();
            pVar.c(exc);
            return pVar.a();
        }

        public final g2.o s(java.lang.Object obj) {
            if (obj == null) {
                return g2.o.f24095n;
            }
            if (obj instanceof java.lang.Boolean) {
                return ((java.lang.Boolean) obj).booleanValue() ? g2.o.f24096o : g2.o.f24097p;
            }
            g2.p pVar = new g2.p();
            pVar.d(obj);
            return pVar.a();
        }

        public final g2.o t(java.util.Collection tasks) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tasks, "tasks");
            if (tasks.isEmpty()) {
                return s(null);
            }
            g2.p pVar = new g2.p();
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
            java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(tasks.size());
            java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
            java.util.Iterator it = tasks.iterator();
            while (it.hasNext()) {
                ((g2.o) it.next()).i(new g2.o.a.C0316a(reentrantLock, atomicBoolean, atomicInteger, arrayList, pVar));
            }
            return pVar.a();
        }

        private a() {
        }
    }

    static {
        g2.c.a aVar = g2.c.f24054d;
        f24092k = aVar.b();
        f24093l = aVar.c();
        f24094m = g2.b.f24048b.b();
        f24095n = new g2.o((java.lang.Object) null);
        f24096o = new g2.o(java.lang.Boolean.TRUE);
        f24097p = new g2.o(java.lang.Boolean.FALSE);
        f24098q = new g2.o(true);
    }

    public o() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
        this.f24099a = reentrantLock;
        this.f24100b = reentrantLock.newCondition();
        this.f24107i = new java.util.ArrayList();
    }

    public static final g2.o h(java.util.concurrent.Callable callable) {
        return f24091j.j(callable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Void m(g2.p tcs, g2.f continuation, java.util.concurrent.Executor executor, g2.d dVar, g2.o task) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tcs, "$tcs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "$continuation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "$executor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "task");
        f24091j.p(tcs, continuation, task, executor, dVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Void p(g2.p tcs, g2.f continuation, java.util.concurrent.Executor executor, g2.d dVar, g2.o task) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tcs, "$tcs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "$continuation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "$executor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "task");
        f24091j.m(tcs, continuation, task, executor, dVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g2.o y(g2.d dVar, g2.f continuation, g2.o task) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "$continuation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "task");
        return (dVar == null || !dVar.a()) ? task.u() ? f24091j.r(task.q()) : task.s() ? f24091j.l() : task.i(continuation) : f24091j.l();
    }

    private final void z() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            java.util.List list = this.f24107i;
            if (list != null) {
                java.util.Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        ((g2.f) it.next()).a(this);
                    } catch (java.lang.RuntimeException e9) {
                        throw e9;
                    } catch (java.lang.Throwable th) {
                        throw new java.lang.RuntimeException(th);
                    }
                }
            }
            this.f24107i = null;
            kotlin.Unit unit = kotlin.Unit.f27331a;
            reentrantLock.unlock();
        } catch (java.lang.Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean A() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            if (this.f24101c) {
                reentrantLock.unlock();
                return false;
            }
            this.f24101c = true;
            this.f24102d = true;
            this.f24100b.signalAll();
            z();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean B(java.lang.Exception exc) {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            if (this.f24101c) {
                return false;
            }
            this.f24101c = true;
            this.f24104f = exc;
            this.f24105g = false;
            this.f24100b.signalAll();
            z();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean C(java.lang.Object obj) {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            if (this.f24101c) {
                reentrantLock.unlock();
                return false;
            }
            this.f24101c = true;
            this.f24103e = obj;
            this.f24100b.signalAll();
            z();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final g2.o i(g2.f continuation) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        return l(continuation, f24093l, null);
    }

    public final g2.o j(g2.f continuation, g2.d dVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        return l(continuation, f24093l, dVar);
    }

    public final g2.o k(g2.f continuation, java.util.concurrent.Executor executor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        return l(continuation, executor, null);
    }

    public final g2.o l(final g2.f continuation, final java.util.concurrent.Executor executor, final g2.d dVar) {
        java.util.List list;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        final g2.p pVar = new g2.p();
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            boolean t9 = t();
            if (!t9 && (list = this.f24107i) != null) {
                list.add(new g2.f() { // from class: g2.h
                    @Override // g2.f
                    public final java.lang.Object a(g2.o oVar) {
                        java.lang.Void m9;
                        m9 = g2.o.m(g2.p.this, continuation, executor, dVar, oVar);
                        return m9;
                    }
                });
            }
            kotlin.Unit unit = kotlin.Unit.f27331a;
            reentrantLock.unlock();
            if (t9) {
                f24091j.p(pVar, continuation, this, executor, dVar);
            }
            return pVar.a();
        } catch (java.lang.Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final g2.o n(g2.f continuation, java.util.concurrent.Executor executor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        return o(continuation, executor, null);
    }

    public final g2.o o(final g2.f continuation, final java.util.concurrent.Executor executor, final g2.d dVar) {
        java.util.List list;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        final g2.p pVar = new g2.p();
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            boolean t9 = t();
            if (!t9 && (list = this.f24107i) != null) {
                list.add(new g2.f() { // from class: g2.j
                    @Override // g2.f
                    public final java.lang.Object a(g2.o oVar) {
                        java.lang.Void p9;
                        p9 = g2.o.p(g2.p.this, continuation, executor, dVar, oVar);
                        return p9;
                    }
                });
            }
            kotlin.Unit unit = kotlin.Unit.f27331a;
            reentrantLock.unlock();
            if (t9) {
                f24091j.m(pVar, continuation, this, executor, dVar);
            }
            return pVar.a();
        } catch (java.lang.Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final java.lang.Exception q() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            if (this.f24104f != null) {
                this.f24105g = true;
            }
            java.lang.Exception exc = this.f24104f;
            reentrantLock.unlock();
            return exc;
        } catch (java.lang.Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final java.lang.Object r() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            return this.f24103e;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean s() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            return this.f24102d;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean t() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            return this.f24101c;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean u() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f24099a;
        reentrantLock.lock();
        try {
            return this.f24104f != null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final g2.o v(g2.f continuation) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        return x(continuation, f24093l, null);
    }

    public final g2.o w(g2.f continuation, java.util.concurrent.Executor executor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        return x(continuation, executor, null);
    }

    public final g2.o x(final g2.f continuation, java.util.concurrent.Executor executor, final g2.d dVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        return n(new g2.f() { // from class: g2.i
            @Override // g2.f
            public final java.lang.Object a(g2.o oVar) {
                g2.o y9;
                y9 = g2.o.y(g2.d.this, continuation, oVar);
                return y9;
            }
        }, executor);
    }

    private o(java.lang.Object obj) {
        java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
        this.f24099a = reentrantLock;
        this.f24100b = reentrantLock.newCondition();
        this.f24107i = new java.util.ArrayList();
        C(obj);
    }

    private o(boolean z9) {
        java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
        this.f24099a = reentrantLock;
        this.f24100b = reentrantLock.newCondition();
        this.f24107i = new java.util.ArrayList();
        if (z9) {
            A();
        } else {
            C(null);
        }
    }
}
