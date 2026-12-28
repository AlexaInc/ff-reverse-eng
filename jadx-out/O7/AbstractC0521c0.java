package O7;

/* renamed from: O7.c0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0521c0 extends O7.AbstractC0523d0 implements O7.Q {

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f3123f = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(O7.AbstractC0521c0.class, java.lang.Object.class, "_queue$volatile");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f3124g = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(O7.AbstractC0521c0.class, java.lang.Object.class, "_delayed$volatile");

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f3125h = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(O7.AbstractC0521c0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ java.lang.Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ java.lang.Object _queue$volatile;

    /* renamed from: O7.c0$a */
    private final class a extends O7.AbstractC0521c0.b {

        /* renamed from: c, reason: collision with root package name */
        private final O7.InterfaceC0538l f3126c;

        public a(long j9, O7.InterfaceC0538l interfaceC0538l) {
            super(j9);
            this.f3126c = interfaceC0538l;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3126c.l(O7.AbstractC0521c0.this, kotlin.Unit.f27331a);
        }

        @Override // O7.AbstractC0521c0.b
        public java.lang.String toString() {
            return super.toString() + this.f3126c;
        }
    }

    /* renamed from: O7.c0$b */
    public static abstract class b implements java.lang.Runnable, java.lang.Comparable, O7.Y, T7.N {
        private volatile java.lang.Object _heap;

        /* renamed from: a, reason: collision with root package name */
        public long f3128a;

        /* renamed from: b, reason: collision with root package name */
        private int f3129b = -1;

        public b(long j9) {
            this.f3128a = j9;
        }

        @Override // T7.N
        public T7.M a() {
            java.lang.Object obj = this._heap;
            if (obj instanceof T7.M) {
                return (T7.M) obj;
            }
            return null;
        }

        @Override // T7.N
        public void b(T7.M m9) {
            T7.G g9;
            java.lang.Object obj = this._heap;
            g9 = O7.AbstractC0527f0.f3135a;
            if (obj == g9) {
                throw new java.lang.IllegalArgumentException("Failed requirement.");
            }
            this._heap = m9;
        }

        @Override // T7.N
        public void d(int i9) {
            this.f3129b = i9;
        }

        @Override // O7.Y
        public final void e() {
            T7.G g9;
            T7.G g10;
            synchronized (this) {
                try {
                    java.lang.Object obj = this._heap;
                    g9 = O7.AbstractC0527f0.f3135a;
                    if (obj == g9) {
                        return;
                    }
                    O7.AbstractC0521c0.c cVar = obj instanceof O7.AbstractC0521c0.c ? (O7.AbstractC0521c0.c) obj : null;
                    if (cVar != null) {
                        cVar.h(this);
                    }
                    g10 = O7.AbstractC0527f0.f3135a;
                    this._heap = g10;
                    kotlin.Unit unit = kotlin.Unit.f27331a;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        @Override // T7.N
        public int f() {
            return this.f3129b;
        }

        @Override // java.lang.Comparable
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public int compareTo(O7.AbstractC0521c0.b bVar) {
            long j9 = this.f3128a - bVar.f3128a;
            if (j9 > 0) {
                return 1;
            }
            return j9 < 0 ? -1 : 0;
        }

        public final int h(long j9, O7.AbstractC0521c0.c cVar, O7.AbstractC0521c0 abstractC0521c0) {
            T7.G g9;
            synchronized (this) {
                java.lang.Object obj = this._heap;
                g9 = O7.AbstractC0527f0.f3135a;
                if (obj == g9) {
                    return 2;
                }
                synchronized (cVar) {
                    try {
                        O7.AbstractC0521c0.b bVar = (O7.AbstractC0521c0.b) cVar.b();
                        if (abstractC0521c0.H()) {
                            return 1;
                        }
                        if (bVar == null) {
                            cVar.f3130c = j9;
                        } else {
                            long j10 = bVar.f3128a;
                            if (j10 - j9 < 0) {
                                j9 = j10;
                            }
                            if (j9 - cVar.f3130c > 0) {
                                cVar.f3130c = j9;
                            }
                        }
                        long j11 = this.f3128a;
                        long j12 = cVar.f3130c;
                        if (j11 - j12 < 0) {
                            this.f3128a = j12;
                        }
                        cVar.a(this);
                        return 0;
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean j(long j9) {
            return j9 - this.f3128a >= 0;
        }

        public java.lang.String toString() {
            return "Delayed[nanos=" + this.f3128a + ']';
        }
    }

    /* renamed from: O7.c0$c */
    public static final class c extends T7.M {

        /* renamed from: c, reason: collision with root package name */
        public long f3130c;

        public c(long j9) {
            this.f3130c = j9;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H() {
        return f3125h.get(this) != 0;
    }

    private final void L0() {
        O7.AbstractC0521c0.b bVar;
        O7.AbstractC0520c.a();
        long nanoTime = java.lang.System.nanoTime();
        while (true) {
            O7.AbstractC0521c0.c cVar = (O7.AbstractC0521c0.c) f3124g.get(this);
            if (cVar == null || (bVar = (O7.AbstractC0521c0.b) cVar.j()) == null) {
                return;
            } else {
                o0(nanoTime, bVar);
            }
        }
    }

    private final int Q0(long j9, O7.AbstractC0521c0.b bVar) {
        if (H()) {
            return 1;
        }
        O7.AbstractC0521c0.c cVar = (O7.AbstractC0521c0.c) f3124g.get(this);
        if (cVar == null) {
            androidx.concurrent.futures.b.a(f3124g, this, null, new O7.AbstractC0521c0.c(j9));
            java.lang.Object obj = f3124g.get(this);
            kotlin.jvm.internal.Intrinsics.c(obj);
            cVar = (O7.AbstractC0521c0.c) obj;
        }
        return bVar.h(j9, cVar, this);
    }

    private final void S0(boolean z9) {
        f3125h.set(this, z9 ? 1 : 0);
    }

    private final boolean T0(O7.AbstractC0521c0.b bVar) {
        O7.AbstractC0521c0.c cVar = (O7.AbstractC0521c0.c) f3124g.get(this);
        return (cVar != null ? (O7.AbstractC0521c0.b) cVar.f() : null) == bVar;
    }

    private final void t0() {
        T7.G g9;
        T7.G g10;
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3123f;
        while (true) {
            java.lang.Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3123f;
                g9 = O7.AbstractC0527f0.f3136b;
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, null, g9)) {
                    return;
                }
            } else {
                if (obj instanceof T7.t) {
                    ((T7.t) obj).d();
                    return;
                }
                g10 = O7.AbstractC0527f0.f3136b;
                if (obj == g10) {
                    return;
                }
                T7.t tVar = new T7.t(8, true);
                kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                tVar.a((java.lang.Runnable) obj);
                if (androidx.concurrent.futures.b.a(f3123f, this, obj, tVar)) {
                    return;
                }
            }
        }
    }

    private final java.lang.Runnable u0() {
        T7.G g9;
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3123f;
        while (true) {
            java.lang.Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof T7.t) {
                kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                T7.t tVar = (T7.t) obj;
                java.lang.Object m9 = tVar.m();
                if (m9 != T7.t.f4668h) {
                    return (java.lang.Runnable) m9;
                }
                androidx.concurrent.futures.b.a(f3123f, this, obj, tVar.l());
            } else {
                g9 = O7.AbstractC0527f0.f3136b;
                if (obj == g9) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f3123f, this, obj, null)) {
                    kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (java.lang.Runnable) obj;
                }
            }
        }
    }

    private final boolean x0(java.lang.Runnable runnable) {
        T7.G g9;
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3123f;
        while (true) {
            java.lang.Object obj = atomicReferenceFieldUpdater.get(this);
            if (H()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f3123f, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof T7.t) {
                kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                T7.t tVar = (T7.t) obj;
                int a9 = tVar.a(runnable);
                if (a9 == 0) {
                    return true;
                }
                if (a9 == 1) {
                    androidx.concurrent.futures.b.a(f3123f, this, obj, tVar.l());
                } else if (a9 == 2) {
                    return false;
                }
            } else {
                g9 = O7.AbstractC0527f0.f3136b;
                if (obj == g9) {
                    return false;
                }
                T7.t tVar2 = new T7.t(8, true);
                kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                tVar2.a((java.lang.Runnable) obj);
                tVar2.a(runnable);
                if (androidx.concurrent.futures.b.a(f3123f, this, obj, tVar2)) {
                    return true;
                }
            }
        }
    }

    protected boolean G0() {
        T7.G g9;
        if (!c0()) {
            return false;
        }
        O7.AbstractC0521c0.c cVar = (O7.AbstractC0521c0.c) f3124g.get(this);
        if (cVar != null && !cVar.e()) {
            return false;
        }
        java.lang.Object obj = f3123f.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof T7.t) {
            return ((T7.t) obj).j();
        }
        g9 = O7.AbstractC0527f0.f3136b;
        return obj == g9;
    }

    protected final void M0() {
        f3123f.set(this, null);
        f3124g.set(this, null);
    }

    public final void N0(long j9, O7.AbstractC0521c0.b bVar) {
        int Q02 = Q0(j9, bVar);
        if (Q02 == 0) {
            if (T0(bVar)) {
                r0();
            }
        } else if (Q02 == 1) {
            o0(j9, bVar);
        } else if (Q02 != 2) {
            throw new java.lang.IllegalStateException("unexpected result");
        }
    }

    @Override // O7.AbstractC0519b0
    protected long Y() {
        O7.AbstractC0521c0.b bVar;
        T7.G g9;
        if (super.Y() == 0) {
            return 0L;
        }
        java.lang.Object obj = f3123f.get(this);
        if (obj != null) {
            if (!(obj instanceof T7.t)) {
                g9 = O7.AbstractC0527f0.f3136b;
                return obj == g9 ? Long.MAX_VALUE : 0L;
            }
            if (!((T7.t) obj).j()) {
                return 0L;
            }
        }
        O7.AbstractC0521c0.c cVar = (O7.AbstractC0521c0.c) f3124g.get(this);
        if (cVar == null || (bVar = (O7.AbstractC0521c0.b) cVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j9 = bVar.f3128a;
        O7.AbstractC0520c.a();
        return kotlin.ranges.d.c(j9 - java.lang.System.nanoTime(), 0L);
    }

    @Override // O7.Q
    public void e(long j9, O7.InterfaceC0538l interfaceC0538l) {
        long c9 = O7.AbstractC0527f0.c(j9);
        if (c9 < 4611686018427387903L) {
            O7.AbstractC0520c.a();
            long nanoTime = java.lang.System.nanoTime();
            O7.AbstractC0521c0.a aVar = new O7.AbstractC0521c0.a(c9 + nanoTime, interfaceC0538l);
            N0(nanoTime, aVar);
            O7.AbstractC0544o.a(interfaceC0538l, aVar);
        }
    }

    @Override // O7.AbstractC0519b0
    public long e0() {
        T7.N n9;
        if (f0()) {
            return 0L;
        }
        O7.AbstractC0521c0.c cVar = (O7.AbstractC0521c0.c) f3124g.get(this);
        if (cVar != null && !cVar.e()) {
            O7.AbstractC0520c.a();
            long nanoTime = java.lang.System.nanoTime();
            do {
                synchronized (cVar) {
                    try {
                        T7.N b9 = cVar.b();
                        if (b9 != null) {
                            O7.AbstractC0521c0.b bVar = (O7.AbstractC0521c0.b) b9;
                            n9 = bVar.j(nanoTime) ? x0(bVar) : false ? cVar.i(0) : null;
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            } while (((O7.AbstractC0521c0.b) n9) != null);
        }
        java.lang.Runnable u02 = u0();
        if (u02 == null) {
            return Y();
        }
        u02.run();
        return 0L;
    }

    @Override // O7.E
    public final void o(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable) {
        v0(runnable);
    }

    @Override // O7.AbstractC0519b0
    public void shutdown() {
        O7.O0.f3103a.c();
        S0(true);
        t0();
        while (e0() <= 0) {
        }
        L0();
    }

    public void v0(java.lang.Runnable runnable) {
        if (x0(runnable)) {
            r0();
        } else {
            O7.M.f3099i.v0(runnable);
        }
    }
}
