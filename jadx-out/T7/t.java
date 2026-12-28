package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class t {

    /* renamed from: e, reason: collision with root package name */
    public static final T7.t.a f4665e = new T7.t.a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f4666f = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(T7.t.class, java.lang.Object.class, "_next$volatile");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f4667g = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(T7.t.class, "_state$volatile");

    /* renamed from: h, reason: collision with root package name */
    public static final T7.G f4668h = new T7.G("REMOVE_FROZEN");
    private volatile /* synthetic */ java.lang.Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a, reason: collision with root package name */
    private final int f4669a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4670b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4671c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceArray f4672d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(long j9) {
            return (j9 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j9, int i9) {
            return d(j9, 1073741823L) | i9;
        }

        public final long c(long j9, int i9) {
            return d(j9, 1152921503533105152L) | (i9 << 30);
        }

        public final long d(long j9, long j10) {
            return j9 & (~j10);
        }

        private a() {
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f4673a;

        public b(int i9) {
            this.f4673a = i9;
        }
    }

    public t(int i9, boolean z9) {
        this.f4669a = i9;
        this.f4670b = z9;
        int i10 = i9 - 1;
        this.f4671c = i10;
        this.f4672d = new java.util.concurrent.atomic.AtomicReferenceArray(i9);
        if (i10 > 1073741823) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        if ((i9 & i10) != 0) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
    }

    private final T7.t b(long j9) {
        T7.t tVar = new T7.t(this.f4669a * 2, this.f4670b);
        int i9 = (int) (1073741823 & j9);
        int i10 = (int) ((1152921503533105152L & j9) >> 30);
        while (true) {
            int i11 = this.f4671c;
            if ((i9 & i11) == (i11 & i10)) {
                f4667g.set(tVar, f4665e.d(j9, 1152921504606846976L));
                return tVar;
            }
            java.lang.Object obj = f().get(this.f4671c & i9);
            if (obj == null) {
                obj = new T7.t.b(i9);
            }
            tVar.f().set(tVar.f4671c & i9, obj);
            i9++;
        }
    }

    private final T7.t c(long j9) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4666f;
        while (true) {
            T7.t tVar = (T7.t) atomicReferenceFieldUpdater.get(this);
            if (tVar != null) {
                return tVar;
            }
            androidx.concurrent.futures.b.a(f4666f, this, null, b(j9));
        }
    }

    private final T7.t e(int i9, java.lang.Object obj) {
        java.lang.Object obj2 = f().get(this.f4671c & i9);
        if (!(obj2 instanceof T7.t.b) || ((T7.t.b) obj2).f4673a != i9) {
            return null;
        }
        f().set(i9 & this.f4671c, obj);
        return this;
    }

    private final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceArray f() {
        return this.f4672d;
    }

    private final long k() {
        long j9;
        long j10;
        java.util.concurrent.atomic.AtomicLongFieldUpdater atomicLongFieldUpdater = f4667g;
        do {
            j9 = atomicLongFieldUpdater.get(this);
            if ((j9 & 1152921504606846976L) != 0) {
                return j9;
            }
            j10 = 1152921504606846976L | j9;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j9, j10));
        return j10;
    }

    private final T7.t n(int i9, int i10) {
        long j9;
        int i11;
        java.util.concurrent.atomic.AtomicLongFieldUpdater atomicLongFieldUpdater = f4667g;
        do {
            j9 = atomicLongFieldUpdater.get(this);
            i11 = (int) (1073741823 & j9);
            if ((1152921504606846976L & j9) != 0) {
                return l();
            }
        } while (!f4667g.compareAndSet(this, j9, f4665e.b(j9, i10)));
        f().set(this.f4671c & i11, null);
        return null;
    }

    public final int a(java.lang.Object obj) {
        java.util.concurrent.atomic.AtomicLongFieldUpdater atomicLongFieldUpdater = f4667g;
        while (true) {
            long j9 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j9) != 0) {
                return f4665e.a(j9);
            }
            int i9 = (int) (1073741823 & j9);
            int i10 = (int) ((1152921503533105152L & j9) >> 30);
            int i11 = this.f4671c;
            if (((i10 + 2) & i11) == (i9 & i11)) {
                return 1;
            }
            if (!this.f4670b && f().get(i10 & i11) != null) {
                int i12 = this.f4669a;
                if (i12 < 1024 || ((i10 - i9) & 1073741823) > (i12 >> 1)) {
                    break;
                }
            } else if (f4667g.compareAndSet(this, j9, f4665e.c(j9, (i10 + 1) & 1073741823))) {
                f().set(i10 & i11, obj);
                T7.t tVar = this;
                while ((f4667g.get(tVar) & 1152921504606846976L) != 0 && (tVar = tVar.l().e(i10, obj)) != null) {
                }
                return 0;
            }
        }
        return 1;
    }

    public final boolean d() {
        long j9;
        java.util.concurrent.atomic.AtomicLongFieldUpdater atomicLongFieldUpdater = f4667g;
        do {
            j9 = atomicLongFieldUpdater.get(this);
            if ((j9 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j9) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j9, 2305843009213693952L | j9));
        return true;
    }

    public final int g() {
        long j9 = f4667g.get(this);
        return 1073741823 & (((int) ((j9 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j9)));
    }

    public final boolean j() {
        long j9 = f4667g.get(this);
        return ((int) (1073741823 & j9)) == ((int) ((j9 & 1152921503533105152L) >> 30));
    }

    public final T7.t l() {
        return c(k());
    }

    public final java.lang.Object m() {
        java.util.concurrent.atomic.AtomicLongFieldUpdater atomicLongFieldUpdater = f4667g;
        while (true) {
            long j9 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j9) != 0) {
                return f4668h;
            }
            int i9 = (int) (1073741823 & j9);
            int i10 = (int) ((1152921503533105152L & j9) >> 30);
            int i11 = this.f4671c;
            if ((i10 & i11) == (i11 & i9)) {
                return null;
            }
            java.lang.Object obj = f().get(this.f4671c & i9);
            if (obj == null) {
                if (this.f4670b) {
                    return null;
                }
            } else {
                if (obj instanceof T7.t.b) {
                    return null;
                }
                int i12 = (i9 + 1) & 1073741823;
                if (f4667g.compareAndSet(this, j9, f4665e.b(j9, i12))) {
                    f().set(this.f4671c & i9, null);
                    return obj;
                }
                if (this.f4670b) {
                    T7.t tVar = this;
                    do {
                        tVar = tVar.n(i9, i12);
                    } while (tVar != null);
                    return obj;
                }
            }
        }
    }
}
