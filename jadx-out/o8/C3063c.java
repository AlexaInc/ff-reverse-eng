package o8;

/* renamed from: o8.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3063c extends o8.a0 {

    /* renamed from: i, reason: collision with root package name */
    public static final o8.C3063c.a f29939i = new o8.C3063c.a(null);

    /* renamed from: j, reason: collision with root package name */
    private static final java.util.concurrent.locks.ReentrantLock f29940j;

    /* renamed from: k, reason: collision with root package name */
    private static final java.util.concurrent.locks.Condition f29941k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f29942l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f29943m;

    /* renamed from: n, reason: collision with root package name */
    private static o8.C3063c f29944n;

    /* renamed from: f, reason: collision with root package name */
    private boolean f29945f;

    /* renamed from: g, reason: collision with root package name */
    private o8.C3063c f29946g;

    /* renamed from: h, reason: collision with root package name */
    private long f29947h;

    /* renamed from: o8.c$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(o8.C3063c c3063c) {
            java.util.concurrent.locks.ReentrantLock f9 = o8.C3063c.f29939i.f();
            f9.lock();
            try {
                if (!c3063c.f29945f) {
                    return false;
                }
                c3063c.f29945f = false;
                for (o8.C3063c c3063c2 = o8.C3063c.f29944n; c3063c2 != null; c3063c2 = c3063c2.f29946g) {
                    if (c3063c2.f29946g == c3063c) {
                        c3063c2.f29946g = c3063c.f29946g;
                        c3063c.f29946g = null;
                        return false;
                    }
                }
                f9.unlock();
                return true;
            } finally {
                f9.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(o8.C3063c c3063c, long j9, boolean z9) {
            java.util.concurrent.locks.ReentrantLock f9 = o8.C3063c.f29939i.f();
            f9.lock();
            try {
                if (c3063c.f29945f) {
                    throw new java.lang.IllegalStateException("Unbalanced enter/exit");
                }
                c3063c.f29945f = true;
                if (o8.C3063c.f29944n == null) {
                    o8.C3063c.f29944n = new o8.C3063c();
                    new o8.C3063c.b().start();
                }
                long nanoTime = java.lang.System.nanoTime();
                if (j9 != 0 && z9) {
                    c3063c.f29947h = java.lang.Math.min(j9, c3063c.c() - nanoTime) + nanoTime;
                } else if (j9 != 0) {
                    c3063c.f29947h = j9 + nanoTime;
                } else {
                    if (!z9) {
                        throw new java.lang.AssertionError();
                    }
                    c3063c.f29947h = c3063c.c();
                }
                long y9 = c3063c.y(nanoTime);
                o8.C3063c c3063c2 = o8.C3063c.f29944n;
                kotlin.jvm.internal.Intrinsics.c(c3063c2);
                while (c3063c2.f29946g != null) {
                    o8.C3063c c3063c3 = c3063c2.f29946g;
                    kotlin.jvm.internal.Intrinsics.c(c3063c3);
                    if (y9 < c3063c3.y(nanoTime)) {
                        break;
                    }
                    c3063c2 = c3063c2.f29946g;
                    kotlin.jvm.internal.Intrinsics.c(c3063c2);
                }
                c3063c.f29946g = c3063c2.f29946g;
                c3063c2.f29946g = c3063c;
                if (c3063c2 == o8.C3063c.f29944n) {
                    o8.C3063c.f29939i.e().signal();
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
                f9.unlock();
            } catch (java.lang.Throwable th) {
                f9.unlock();
                throw th;
            }
        }

        public final o8.C3063c c() {
            o8.C3063c c3063c = o8.C3063c.f29944n;
            kotlin.jvm.internal.Intrinsics.c(c3063c);
            o8.C3063c c3063c2 = c3063c.f29946g;
            if (c3063c2 == null) {
                long nanoTime = java.lang.System.nanoTime();
                e().await(o8.C3063c.f29942l, java.util.concurrent.TimeUnit.MILLISECONDS);
                o8.C3063c c3063c3 = o8.C3063c.f29944n;
                kotlin.jvm.internal.Intrinsics.c(c3063c3);
                if (c3063c3.f29946g != null || java.lang.System.nanoTime() - nanoTime < o8.C3063c.f29943m) {
                    return null;
                }
                return o8.C3063c.f29944n;
            }
            long y9 = c3063c2.y(java.lang.System.nanoTime());
            if (y9 > 0) {
                e().await(y9, java.util.concurrent.TimeUnit.NANOSECONDS);
                return null;
            }
            o8.C3063c c3063c4 = o8.C3063c.f29944n;
            kotlin.jvm.internal.Intrinsics.c(c3063c4);
            c3063c4.f29946g = c3063c2.f29946g;
            c3063c2.f29946g = null;
            return c3063c2;
        }

        public final java.util.concurrent.locks.Condition e() {
            return o8.C3063c.f29941k;
        }

        public final java.util.concurrent.locks.ReentrantLock f() {
            return o8.C3063c.f29940j;
        }

        private a() {
        }
    }

    /* renamed from: o8.c$b */
    private static final class b extends java.lang.Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            java.util.concurrent.locks.ReentrantLock f9;
            o8.C3063c c9;
            while (true) {
                try {
                    o8.C3063c.a aVar = o8.C3063c.f29939i;
                    f9 = aVar.f();
                    f9.lock();
                    try {
                        c9 = aVar.c();
                    } finally {
                        f9.unlock();
                    }
                } catch (java.lang.InterruptedException unused) {
                }
                if (c9 == o8.C3063c.f29944n) {
                    o8.C3063c.f29944n = null;
                    return;
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
                f9.unlock();
                if (c9 != null) {
                    c9.B();
                }
            }
        }
    }

    /* renamed from: o8.c$c, reason: collision with other inner class name */
    public static final class C0371c implements o8.X, java.lang.AutoCloseable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ o8.X f29949b;

        C0371c(o8.X x9) {
            this.f29949b = x9;
        }

        @Override // o8.X
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public o8.C3063c q() {
            return o8.C3063c.this;
        }

        @Override // o8.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            o8.C3063c c3063c = o8.C3063c.this;
            o8.X x9 = this.f29949b;
            c3063c.v();
            try {
                x9.close();
                kotlin.Unit unit = kotlin.Unit.f27331a;
                if (c3063c.w()) {
                    throw c3063c.p(null);
                }
            } catch (java.io.IOException e9) {
                if (!c3063c.w()) {
                    throw e9;
                }
                throw c3063c.p(e9);
            } finally {
                c3063c.w();
            }
        }

        @Override // o8.X, java.io.Flushable
        public void flush() {
            o8.C3063c c3063c = o8.C3063c.this;
            o8.X x9 = this.f29949b;
            c3063c.v();
            try {
                x9.flush();
                kotlin.Unit unit = kotlin.Unit.f27331a;
                if (c3063c.w()) {
                    throw c3063c.p(null);
                }
            } catch (java.io.IOException e9) {
                if (!c3063c.w()) {
                    throw e9;
                }
                throw c3063c.p(e9);
            } finally {
                c3063c.w();
            }
        }

        @Override // o8.X
        public void q0(o8.C3065e source, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            o8.AbstractC3062b.b(source.O(), 0L, j9);
            while (true) {
                long j10 = 0;
                if (j9 <= 0) {
                    return;
                }
                o8.U u9 = source.f29958a;
                kotlin.jvm.internal.Intrinsics.c(u9);
                while (true) {
                    if (j10 >= 65536) {
                        break;
                    }
                    j10 += u9.f29917c - u9.f29916b;
                    if (j10 >= j9) {
                        j10 = j9;
                        break;
                    } else {
                        u9 = u9.f29920f;
                        kotlin.jvm.internal.Intrinsics.c(u9);
                    }
                }
                o8.C3063c c3063c = o8.C3063c.this;
                o8.X x9 = this.f29949b;
                c3063c.v();
                try {
                    try {
                        x9.q0(source, j10);
                        kotlin.Unit unit = kotlin.Unit.f27331a;
                        if (c3063c.w()) {
                            throw c3063c.p(null);
                        }
                        j9 -= j10;
                    } catch (java.io.IOException e9) {
                        if (!c3063c.w()) {
                            throw e9;
                        }
                        throw c3063c.p(e9);
                    }
                } catch (java.lang.Throwable th) {
                    c3063c.w();
                    throw th;
                }
            }
        }

        public java.lang.String toString() {
            return "AsyncTimeout.sink(" + this.f29949b + ')';
        }
    }

    /* renamed from: o8.c$d */
    public static final class d implements o8.Z, java.lang.AutoCloseable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ o8.Z f29951b;

        d(o8.Z z9) {
            this.f29951b = z9;
        }

        @Override // o8.Z
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public o8.C3063c q() {
            return o8.C3063c.this;
        }

        @Override // o8.Z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            o8.C3063c c3063c = o8.C3063c.this;
            o8.Z z9 = this.f29951b;
            c3063c.v();
            try {
                z9.close();
                kotlin.Unit unit = kotlin.Unit.f27331a;
                if (c3063c.w()) {
                    throw c3063c.p(null);
                }
            } catch (java.io.IOException e9) {
                if (!c3063c.w()) {
                    throw e9;
                }
                throw c3063c.p(e9);
            } finally {
                c3063c.w();
            }
        }

        @Override // o8.Z
        public long d2(o8.C3065e sink, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
            o8.C3063c c3063c = o8.C3063c.this;
            o8.Z z9 = this.f29951b;
            c3063c.v();
            try {
                long d22 = z9.d2(sink, j9);
                if (c3063c.w()) {
                    throw c3063c.p(null);
                }
                return d22;
            } catch (java.io.IOException e9) {
                if (c3063c.w()) {
                    throw c3063c.p(e9);
                }
                throw e9;
            } finally {
                c3063c.w();
            }
        }

        public java.lang.String toString() {
            return "AsyncTimeout.source(" + this.f29951b + ')';
        }
    }

    static {
        java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
        f29940j = reentrantLock;
        java.util.concurrent.locks.Condition newCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newCondition, "newCondition(...)");
        f29941k = newCondition;
        long millis = java.util.concurrent.TimeUnit.SECONDS.toMillis(60L);
        f29942l = millis;
        f29943m = java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long j9) {
        return this.f29947h - j9;
    }

    public final o8.Z A(o8.Z source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        return new o8.C3063c.d(source);
    }

    public final java.io.IOException p(java.io.IOException iOException) {
        return x(iOException);
    }

    public final void v() {
        long h9 = h();
        boolean e9 = e();
        if (h9 != 0 || e9) {
            f29939i.g(this, h9, e9);
        }
    }

    public final boolean w() {
        return f29939i.d(this);
    }

    protected java.io.IOException x(java.io.IOException iOException) {
        java.io.InterruptedIOException interruptedIOException = new java.io.InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final o8.X z(o8.X sink) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
        return new o8.C3063c.C0371c(sink);
    }

    protected void B() {
    }
}
