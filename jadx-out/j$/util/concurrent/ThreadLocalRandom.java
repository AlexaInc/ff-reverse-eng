package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class ThreadLocalRandom extends java.util.Random {
    private static final long serialVersionUID = -5851777807851030925L;

    /* renamed from: a, reason: collision with root package name */
    public long f25352a;

    /* renamed from: b, reason: collision with root package name */
    public int f25353b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f25354c;
    private static final java.io.ObjectStreamField[] serialPersistentFields = {new java.io.ObjectStreamField("rnd", java.lang.Long.TYPE), new java.io.ObjectStreamField("initialized", java.lang.Boolean.TYPE)};

    /* renamed from: d, reason: collision with root package name */
    public static final java.lang.ThreadLocal f25348d = new java.lang.ThreadLocal();

    /* renamed from: e, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicInteger f25349e = new java.util.concurrent.atomic.AtomicInteger();

    /* renamed from: f, reason: collision with root package name */
    public static final j$.util.concurrent.v f25350f = new j$.util.concurrent.v();

    /* renamed from: g, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLong f25351g = new java.util.concurrent.atomic.AtomicLong(f(java.lang.System.currentTimeMillis()) ^ f(java.lang.System.nanoTime()));

    public /* synthetic */ ThreadLocalRandom(int i9) {
        this();
    }

    public static int e(long j9) {
        long j10 = (j9 ^ (j9 >>> 33)) * (-49064778989728563L);
        return (int) (((j10 ^ (j10 >>> 33)) * (-4265267296055464877L)) >>> 32);
    }

    public static long f(long j9) {
        long j10 = (j9 ^ (j9 >>> 33)) * (-49064778989728563L);
        long j11 = (j10 ^ (j10 >>> 33)) * (-4265267296055464877L);
        return j11 ^ (j11 >>> 33);
    }

    private ThreadLocalRandom() {
        this.f25354c = true;
    }

    public static final void d() {
        int addAndGet = f25349e.addAndGet(-1640531527);
        if (addAndGet == 0) {
            addAndGet = 1;
        }
        long f9 = f(f25351g.getAndAdd(-4942790177534073029L));
        j$.util.concurrent.ThreadLocalRandom threadLocalRandom = (j$.util.concurrent.ThreadLocalRandom) f25350f.get();
        threadLocalRandom.f25352a = f9;
        threadLocalRandom.f25353b = addAndGet;
    }

    public static j$.util.concurrent.ThreadLocalRandom current() {
        j$.util.concurrent.ThreadLocalRandom threadLocalRandom = (j$.util.concurrent.ThreadLocalRandom) f25350f.get();
        if (threadLocalRandom.f25353b == 0) {
            d();
        }
        return threadLocalRandom;
    }

    @Override // java.util.Random
    public final void setSeed(long j9) {
        if (this.f25354c) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public final long g() {
        long j9 = this.f25352a - 7046029254386353131L;
        this.f25352a = j9;
        return j9;
    }

    @Override // java.util.Random
    public final int next(int i9) {
        return nextInt() >>> (32 - i9);
    }

    public final long c(long j9, long j10) {
        long f9 = f(g());
        if (j9 >= j10) {
            return f9;
        }
        long j11 = j10 - j9;
        long j12 = j11 - 1;
        if ((j11 & j12) == 0) {
            return (f9 & j12) + j9;
        }
        if (j11 > 0) {
            while (true) {
                long j13 = f9 >>> 1;
                long j14 = j13 + j12;
                long j15 = j13 % j11;
                if (j14 - j15 >= 0) {
                    return j15 + j9;
                }
                f9 = f(g());
            }
        } else {
            while (true) {
                if (f9 >= j9 && f9 < j10) {
                    return f9;
                }
                f9 = f(g());
            }
        }
    }

    public final int b(int i9, int i10) {
        int e9 = e(g());
        if (i9 >= i10) {
            return e9;
        }
        int i11 = i10 - i9;
        int i12 = i11 - 1;
        if ((i11 & i12) == 0) {
            return (e9 & i12) + i9;
        }
        if (i11 > 0) {
            int i13 = e9 >>> 1;
            while (true) {
                int i14 = i13 + i12;
                int i15 = i13 % i11;
                if (i14 - i15 >= 0) {
                    return i15 + i9;
                }
                i13 = e(g()) >>> 1;
            }
        } else {
            while (true) {
                if (e9 >= i9 && e9 < i10) {
                    return e9;
                }
                e9 = e(g());
            }
        }
    }

    public final double a(double d9, double d10) {
        double nextLong = (nextLong() >>> 11) * 1.1102230246251565E-16d;
        if (d9 >= d10) {
            return nextLong;
        }
        double d11 = ((d10 - d9) * nextLong) + d9;
        return d11 >= d10 ? java.lang.Double.longBitsToDouble(java.lang.Double.doubleToLongBits(d10) - 1) : d11;
    }

    @Override // java.util.Random
    public final int nextInt() {
        return e(g());
    }

    @Override // java.util.Random
    public final int nextInt(int i9) {
        if (i9 <= 0) {
            throw new java.lang.IllegalArgumentException("bound must be positive");
        }
        int e9 = e(g());
        int i10 = i9 - 1;
        if ((i9 & i10) == 0) {
            return e9 & i10;
        }
        while (true) {
            int i11 = e9 >>> 1;
            int i12 = i11 + i10;
            int i13 = i11 % i9;
            if (i12 - i13 >= 0) {
                return i13;
            }
            e9 = e(g());
        }
    }

    public int nextInt(int i9, int i10) {
        if (i9 >= i10) {
            throw new java.lang.IllegalArgumentException("bound must be greater than origin");
        }
        return b(i9, i10);
    }

    @Override // java.util.Random
    public final long nextLong() {
        return f(g());
    }

    public final long nextLong(long j9) {
        if (j9 <= 0) {
            throw new java.lang.IllegalArgumentException("bound must be positive");
        }
        long f9 = f(g());
        long j10 = j9 - 1;
        if ((j9 & j10) == 0) {
            return f9 & j10;
        }
        while (true) {
            long j11 = f9 >>> 1;
            long j12 = j11 + j10;
            long j13 = j11 % j9;
            if (j12 - j13 >= 0) {
                return j13;
            }
            f9 = f(g());
        }
    }

    public final long nextLong(long j9, long j10) {
        if (j9 >= j10) {
            throw new java.lang.IllegalArgumentException("bound must be greater than origin");
        }
        return c(j9, j10);
    }

    @Override // java.util.Random
    public final double nextDouble() {
        return (f(g()) >>> 11) * 1.1102230246251565E-16d;
    }

    public final double nextDouble(double d9) {
        if (d9 <= 0.0d) {
            throw new java.lang.IllegalArgumentException("bound must be positive");
        }
        double f9 = (f(g()) >>> 11) * 1.1102230246251565E-16d * d9;
        return f9 < d9 ? f9 : java.lang.Double.longBitsToDouble(java.lang.Double.doubleToLongBits(d9) - 1);
    }

    public final double nextDouble(double d9, double d10) {
        if (d9 >= d10) {
            throw new java.lang.IllegalArgumentException("bound must be greater than origin");
        }
        return a(d9, d10);
    }

    @Override // java.util.Random
    public final boolean nextBoolean() {
        return e(g()) < 0;
    }

    @Override // java.util.Random
    public final float nextFloat() {
        return (e(g()) >>> 8) * 5.9604645E-8f;
    }

    @Override // java.util.Random
    public final double nextGaussian() {
        java.lang.ThreadLocal threadLocal = f25348d;
        java.lang.Double d9 = (java.lang.Double) threadLocal.get();
        if (d9 != null) {
            threadLocal.set(null);
            return d9.doubleValue();
        }
        while (true) {
            double nextDouble = (nextDouble() * 2.0d) - 1.0d;
            double nextDouble2 = (nextDouble() * 2.0d) - 1.0d;
            double d10 = (nextDouble2 * nextDouble2) + (nextDouble * nextDouble);
            if (d10 < 1.0d && d10 != 0.0d) {
                double sqrt = java.lang.StrictMath.sqrt((java.lang.StrictMath.log(d10) * (-2.0d)) / d10);
                threadLocal.set(java.lang.Double.valueOf(nextDouble2 * sqrt));
                return nextDouble * sqrt;
            }
        }
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints(long j9) {
        if (j9 < 0) {
            throw new java.lang.IllegalArgumentException("size must be non-negative");
        }
        j$.util.concurrent.x xVar = new j$.util.concurrent.x(0L, j9, com.google.protobuf.Reader.READ_DONE, 0);
        return j$.util.stream.IntStream.Wrapper.convert(new j$.util.stream.W(xVar, j$.util.stream.U2.p(xVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints() {
        j$.util.concurrent.x xVar = new j$.util.concurrent.x(0L, Long.MAX_VALUE, com.google.protobuf.Reader.READ_DONE, 0);
        return j$.util.stream.IntStream.Wrapper.convert(new j$.util.stream.W(xVar, j$.util.stream.U2.p(xVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints(long j9, int i9, int i10) {
        if (j9 < 0) {
            throw new java.lang.IllegalArgumentException("size must be non-negative");
        }
        if (i9 >= i10) {
            throw new java.lang.IllegalArgumentException("bound must be greater than origin");
        }
        j$.util.concurrent.x xVar = new j$.util.concurrent.x(0L, j9, i9, i10);
        return j$.util.stream.IntStream.Wrapper.convert(new j$.util.stream.W(xVar, j$.util.stream.U2.p(xVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints(int i9, int i10) {
        if (i9 >= i10) {
            throw new java.lang.IllegalArgumentException("bound must be greater than origin");
        }
        j$.util.concurrent.x xVar = new j$.util.concurrent.x(0L, Long.MAX_VALUE, i9, i10);
        return j$.util.stream.IntStream.Wrapper.convert(new j$.util.stream.W(xVar, j$.util.stream.U2.p(xVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.LongStream longs(long j9) {
        if (j9 < 0) {
            throw new java.lang.IllegalArgumentException("size must be non-negative");
        }
        j$.util.concurrent.y yVar = new j$.util.concurrent.y(0L, j9, Long.MAX_VALUE, 0L);
        return j$.util.stream.C2195i0.k(new j$.util.stream.C2175e0(yVar, j$.util.stream.U2.p(yVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.LongStream longs() {
        j$.util.concurrent.y yVar = new j$.util.concurrent.y(0L, Long.MAX_VALUE, Long.MAX_VALUE, 0L);
        return j$.util.stream.C2195i0.k(new j$.util.stream.C2175e0(yVar, j$.util.stream.U2.p(yVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.LongStream longs(long j9, long j10, long j11) {
        if (j9 < 0) {
            throw new java.lang.IllegalArgumentException("size must be non-negative");
        }
        if (j10 >= j11) {
            throw new java.lang.IllegalArgumentException("bound must be greater than origin");
        }
        j$.util.concurrent.y yVar = new j$.util.concurrent.y(0L, j9, j10, j11);
        return j$.util.stream.C2195i0.k(new j$.util.stream.C2175e0(yVar, j$.util.stream.U2.p(yVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.LongStream longs(long j9, long j10) {
        if (j9 >= j10) {
            throw new java.lang.IllegalArgumentException("bound must be greater than origin");
        }
        j$.util.concurrent.y yVar = new j$.util.concurrent.y(0L, Long.MAX_VALUE, j9, j10);
        return j$.util.stream.C2195i0.k(new j$.util.stream.C2175e0(yVar, j$.util.stream.U2.p(yVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.DoubleStream doubles(long j9) {
        if (j9 < 0) {
            throw new java.lang.IllegalArgumentException("size must be non-negative");
        }
        j$.util.concurrent.w wVar = new j$.util.concurrent.w(0L, j9, Double.MAX_VALUE, 0.0d);
        return j$.util.stream.C2278z.k(new j$.util.stream.C2258v(wVar, j$.util.stream.U2.p(wVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.DoubleStream doubles() {
        j$.util.concurrent.w wVar = new j$.util.concurrent.w(0L, Long.MAX_VALUE, Double.MAX_VALUE, 0.0d);
        return j$.util.stream.C2278z.k(new j$.util.stream.C2258v(wVar, j$.util.stream.U2.p(wVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.DoubleStream doubles(long j9, double d9, double d10) {
        if (j9 < 0) {
            throw new java.lang.IllegalArgumentException("size must be non-negative");
        }
        if (d9 >= d10) {
            throw new java.lang.IllegalArgumentException("bound must be greater than origin");
        }
        j$.util.concurrent.w wVar = new j$.util.concurrent.w(0L, j9, d9, d10);
        return j$.util.stream.C2278z.k(new j$.util.stream.C2258v(wVar, j$.util.stream.U2.p(wVar), false));
    }

    @Override // java.util.Random
    public final java.util.stream.DoubleStream doubles(double d9, double d10) {
        if (d9 >= d10) {
            throw new java.lang.IllegalArgumentException("bound must be greater than origin");
        }
        j$.util.concurrent.w wVar = new j$.util.concurrent.w(0L, Long.MAX_VALUE, d9, d10);
        return j$.util.stream.C2278z.k(new j$.util.stream.C2258v(wVar, j$.util.stream.U2.p(wVar), false));
    }

    static {
        if (((java.lang.Boolean) java.security.AccessController.doPrivileged(new j$.util.r0(1))).booleanValue()) {
            byte[] seed = java.security.SecureRandom.getSeed(8);
            long j9 = seed[0] & 255;
            for (int i9 = 1; i9 < 8; i9++) {
                j9 = (j9 << 8) | (seed[i9] & 255);
            }
            f25351g.set(j9);
        }
    }

    private void writeObject(java.io.ObjectOutputStream objectOutputStream) {
        java.io.ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("rnd", this.f25352a);
        putFields.put("initialized", true);
        objectOutputStream.writeFields();
    }

    private java.lang.Object readResolve() {
        return current();
    }
}
