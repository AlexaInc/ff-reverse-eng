package e8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class g {

    /* renamed from: f, reason: collision with root package name */
    public static final e8.g.a f23630f = new e8.g.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f23631a;

    /* renamed from: b, reason: collision with root package name */
    private final long f23632b;

    /* renamed from: c, reason: collision with root package name */
    private final d8.C1920d f23633c;

    /* renamed from: d, reason: collision with root package name */
    private final e8.g.b f23634d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.concurrent.ConcurrentLinkedQueue f23635e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends d8.AbstractC1917a {
        b(java.lang.String str) {
            super(str, false, 2, null);
        }

        @Override // d8.AbstractC1917a
        public long f() {
            return e8.g.this.b(java.lang.System.nanoTime());
        }
    }

    public g(d8.e taskRunner, int i9, long j9, java.util.concurrent.TimeUnit timeUnit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.f23631a = i9;
        this.f23632b = timeUnit.toNanos(j9);
        this.f23633c = taskRunner.i();
        this.f23634d = new e8.g.b(a8.d.f6928i + " ConnectionPool");
        this.f23635e = new java.util.concurrent.ConcurrentLinkedQueue();
        if (j9 > 0) {
            return;
        }
        throw new java.lang.IllegalArgumentException(("keepAliveDuration <= 0: " + j9).toString());
    }

    private final int d(e8.f fVar, long j9) {
        if (a8.d.f6927h && !java.lang.Thread.holdsLock(fVar)) {
            throw new java.lang.AssertionError("Thread " + java.lang.Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        java.util.List o9 = fVar.o();
        int i9 = 0;
        while (i9 < o9.size()) {
            java.lang.ref.Reference reference = (java.lang.ref.Reference) o9.get(i9);
            if (reference.get() != null) {
                i9++;
            } else {
                kotlin.jvm.internal.Intrinsics.d(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                j8.m.f26125a.g().m("A connection to " + fVar.A().a().l() + " was leaked. Did you forget to close a response body?", ((e8.e.b) reference).a());
                o9.remove(i9);
                fVar.D(true);
                if (o9.isEmpty()) {
                    fVar.C(j9 - this.f23632b);
                    return 0;
                }
            }
        }
        return o9.size();
    }

    public final boolean a(Z7.C0738a address, e8.e call, java.util.List list, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(call, "call");
        java.util.Iterator it = this.f23635e.iterator();
        while (it.hasNext()) {
            e8.f connection = (e8.f) it.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(connection, "connection");
            synchronized (connection) {
                if (z9) {
                    try {
                        if (connection.w()) {
                        }
                        kotlin.Unit unit = kotlin.Unit.f27331a;
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
                if (connection.u(address, list)) {
                    call.c(connection);
                    return true;
                }
                kotlin.Unit unit2 = kotlin.Unit.f27331a;
            }
        }
        return false;
    }

    public final long b(long j9) {
        java.util.Iterator it = this.f23635e.iterator();
        int i9 = 0;
        long j10 = Long.MIN_VALUE;
        e8.f fVar = null;
        int i10 = 0;
        while (it.hasNext()) {
            e8.f connection = (e8.f) it.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(connection, "connection");
            synchronized (connection) {
                if (d(connection, j9) > 0) {
                    i10++;
                } else {
                    i9++;
                    long p9 = j9 - connection.p();
                    if (p9 > j10) {
                        fVar = connection;
                        j10 = p9;
                    }
                    kotlin.Unit unit = kotlin.Unit.f27331a;
                }
            }
        }
        long j11 = this.f23632b;
        if (j10 < j11 && i9 <= this.f23631a) {
            if (i9 > 0) {
                return j11 - j10;
            }
            if (i10 > 0) {
                return j11;
            }
            return -1L;
        }
        kotlin.jvm.internal.Intrinsics.c(fVar);
        synchronized (fVar) {
            if (!fVar.o().isEmpty()) {
                return 0L;
            }
            if (fVar.p() + j10 != j9) {
                return 0L;
            }
            fVar.D(true);
            this.f23635e.remove(fVar);
            a8.d.n(fVar.E());
            if (this.f23635e.isEmpty()) {
                this.f23633c.a();
            }
            return 0L;
        }
    }

    public final boolean c(e8.f connection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connection, "connection");
        if (a8.d.f6927h && !java.lang.Thread.holdsLock(connection)) {
            throw new java.lang.AssertionError("Thread " + java.lang.Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
        if (!connection.q() && this.f23631a != 0) {
            d8.C1920d.j(this.f23633c, this.f23634d, 0L, 2, null);
            return false;
        }
        connection.D(true);
        this.f23635e.remove(connection);
        if (this.f23635e.isEmpty()) {
            this.f23633c.a();
        }
        return true;
    }

    public final void e(e8.f connection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connection, "connection");
        if (!a8.d.f6927h || java.lang.Thread.holdsLock(connection)) {
            this.f23635e.add(connection);
            d8.C1920d.j(this.f23633c, this.f23634d, 0L, 2, null);
            return;
        }
        throw new java.lang.AssertionError("Thread " + java.lang.Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }
}
