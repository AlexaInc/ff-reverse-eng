package o8;

/* renamed from: o8.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3069i implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f29973a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f29974b;

    /* renamed from: c, reason: collision with root package name */
    private int f29975c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.locks.ReentrantLock f29976d = o8.d0.b();

    /* renamed from: o8.i$a */
    private static final class a implements o8.X, java.lang.AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        private final o8.AbstractC3069i f29977a;

        /* renamed from: b, reason: collision with root package name */
        private long f29978b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f29979c;

        public a(o8.AbstractC3069i fileHandle, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.f29977a = fileHandle;
            this.f29978b = j9;
        }

        @Override // o8.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f29979c) {
                return;
            }
            this.f29979c = true;
            java.util.concurrent.locks.ReentrantLock f9 = this.f29977a.f();
            f9.lock();
            try {
                o8.AbstractC3069i abstractC3069i = this.f29977a;
                abstractC3069i.f29975c--;
                if (this.f29977a.f29975c == 0 && this.f29977a.f29974b) {
                    kotlin.Unit unit = kotlin.Unit.f27331a;
                    f9.unlock();
                    this.f29977a.g();
                }
            } finally {
                f9.unlock();
            }
        }

        @Override // o8.X, java.io.Flushable
        public void flush() {
            if (this.f29979c) {
                throw new java.lang.IllegalStateException("closed");
            }
            this.f29977a.h();
        }

        @Override // o8.X
        public o8.a0 q() {
            return o8.a0.f29933e;
        }

        @Override // o8.X
        public void q0(o8.C3065e source, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            if (this.f29979c) {
                throw new java.lang.IllegalStateException("closed");
            }
            this.f29977a.s(this.f29978b, source, j9);
            this.f29978b += j9;
        }
    }

    /* renamed from: o8.i$b */
    private static final class b implements o8.Z, java.lang.AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        private final o8.AbstractC3069i f29980a;

        /* renamed from: b, reason: collision with root package name */
        private long f29981b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f29982c;

        public b(o8.AbstractC3069i fileHandle, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.f29980a = fileHandle;
            this.f29981b = j9;
        }

        @Override // o8.Z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f29982c) {
                return;
            }
            this.f29982c = true;
            java.util.concurrent.locks.ReentrantLock f9 = this.f29980a.f();
            f9.lock();
            try {
                o8.AbstractC3069i abstractC3069i = this.f29980a;
                abstractC3069i.f29975c--;
                if (this.f29980a.f29975c == 0 && this.f29980a.f29974b) {
                    kotlin.Unit unit = kotlin.Unit.f27331a;
                    f9.unlock();
                    this.f29980a.g();
                }
            } finally {
                f9.unlock();
            }
        }

        @Override // o8.Z
        public long d2(o8.C3065e sink, long j9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.f29982c) {
                throw new java.lang.IllegalStateException("closed");
            }
            long l9 = this.f29980a.l(this.f29981b, sink, j9);
            if (l9 != -1) {
                this.f29981b += l9;
            }
            return l9;
        }

        @Override // o8.Z
        public o8.a0 q() {
            return o8.a0.f29933e;
        }
    }

    public AbstractC3069i(boolean z9) {
        this.f29973a = z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long l(long j9, o8.C3065e c3065e, long j10) {
        if (j10 < 0) {
            throw new java.lang.IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        long j11 = j10 + j9;
        long j12 = j9;
        while (true) {
            if (j12 >= j11) {
                break;
            }
            o8.U S8 = c3065e.S(1);
            int i9 = i(j12, S8.f29915a, S8.f29917c, (int) java.lang.Math.min(j11 - j12, 8192 - r7));
            if (i9 == -1) {
                if (S8.f29916b == S8.f29917c) {
                    c3065e.f29958a = S8.b();
                    o8.V.b(S8);
                }
                if (j9 == j12) {
                    return -1L;
                }
            } else {
                S8.f29917c += i9;
                long j13 = i9;
                j12 += j13;
                c3065e.M(c3065e.O() + j13);
            }
        }
        return j12 - j9;
    }

    public static /* synthetic */ o8.X n(o8.AbstractC3069i abstractC3069i, long j9, int i9, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i9 & 1) != 0) {
            j9 = 0;
        }
        return abstractC3069i.m(j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(long j9, o8.C3065e c3065e, long j10) {
        o8.AbstractC3062b.b(c3065e.O(), 0L, j10);
        long j11 = j9 + j10;
        long j12 = j9;
        while (j12 < j11) {
            o8.U u9 = c3065e.f29958a;
            kotlin.jvm.internal.Intrinsics.c(u9);
            int min = (int) java.lang.Math.min(j11 - j12, u9.f29917c - u9.f29916b);
            k(j12, u9.f29915a, u9.f29916b, min);
            u9.f29916b += min;
            long j13 = min;
            j12 += j13;
            c3065e.M(c3065e.O() - j13);
            if (u9.f29916b == u9.f29917c) {
                c3065e.f29958a = u9.b();
                o8.V.b(u9);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f29976d;
        reentrantLock.lock();
        try {
            if (this.f29974b) {
                return;
            }
            this.f29974b = true;
            if (this.f29975c != 0) {
                return;
            }
            kotlin.Unit unit = kotlin.Unit.f27331a;
            reentrantLock.unlock();
            g();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final java.util.concurrent.locks.ReentrantLock f() {
        return this.f29976d;
    }

    public final void flush() {
        if (!this.f29973a) {
            throw new java.lang.IllegalStateException("file handle is read-only");
        }
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f29976d;
        reentrantLock.lock();
        try {
            if (this.f29974b) {
                throw new java.lang.IllegalStateException("closed");
            }
            kotlin.Unit unit = kotlin.Unit.f27331a;
            reentrantLock.unlock();
            h();
        } catch (java.lang.Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    protected abstract void g();

    protected abstract void h();

    protected abstract int i(long j9, byte[] bArr, int i9, int i10);

    protected abstract long j();

    protected abstract void k(long j9, byte[] bArr, int i9, int i10);

    public final o8.X m(long j9) {
        if (!this.f29973a) {
            throw new java.lang.IllegalStateException("file handle is read-only");
        }
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f29976d;
        reentrantLock.lock();
        try {
            if (this.f29974b) {
                throw new java.lang.IllegalStateException("closed");
            }
            this.f29975c++;
            reentrantLock.unlock();
            return new o8.AbstractC3069i.a(this, j9);
        } catch (java.lang.Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long o() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f29976d;
        reentrantLock.lock();
        try {
            if (this.f29974b) {
                throw new java.lang.IllegalStateException("closed");
            }
            kotlin.Unit unit = kotlin.Unit.f27331a;
            reentrantLock.unlock();
            return j();
        } catch (java.lang.Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final o8.Z r(long j9) {
        java.util.concurrent.locks.ReentrantLock reentrantLock = this.f29976d;
        reentrantLock.lock();
        try {
            if (this.f29974b) {
                throw new java.lang.IllegalStateException("closed");
            }
            this.f29975c++;
            reentrantLock.unlock();
            return new o8.AbstractC3069i.b(this, j9);
        } catch (java.lang.Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
