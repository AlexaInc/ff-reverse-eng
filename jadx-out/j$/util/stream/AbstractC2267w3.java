package j$.util.stream;

/* renamed from: j$.util.stream.w3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2267w3 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.Spliterator f25866a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f25867b;

    /* renamed from: c, reason: collision with root package name */
    public final int f25868c;

    /* renamed from: d, reason: collision with root package name */
    public final long f25869d;

    /* renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f25870e;

    public abstract j$.util.Spliterator c(j$.util.Spliterator spliterator);

    public AbstractC2267w3(j$.util.Spliterator spliterator, long j9, long j10) {
        this.f25866a = spliterator;
        this.f25867b = j10 < 0;
        this.f25869d = j10 >= 0 ? j10 : 0L;
        this.f25868c = 128;
        this.f25870e = new java.util.concurrent.atomic.AtomicLong(j10 >= 0 ? j9 + j10 : j9);
    }

    public AbstractC2267w3(j$.util.Spliterator spliterator, j$.util.stream.AbstractC2267w3 abstractC2267w3) {
        this.f25866a = spliterator;
        this.f25867b = abstractC2267w3.f25867b;
        this.f25870e = abstractC2267w3.f25870e;
        this.f25869d = abstractC2267w3.f25869d;
        this.f25868c = abstractC2267w3.f25868c;
    }

    public final long b(long j9) {
        java.util.concurrent.atomic.AtomicLong atomicLong;
        long j10;
        boolean z9;
        long min;
        do {
            atomicLong = this.f25870e;
            j10 = atomicLong.get();
            z9 = this.f25867b;
            if (j10 != 0) {
                min = java.lang.Math.min(j10, j9);
                if (min <= 0) {
                    break;
                }
            } else {
                if (z9) {
                    return j9;
                }
                return 0L;
            }
        } while (!atomicLong.compareAndSet(j10, j10 - min));
        if (z9) {
            return java.lang.Math.max(j9 - min, 0L);
        }
        long j11 = this.f25869d;
        return j10 > j11 ? java.lang.Math.max(min - (j10 - j11), 0L) : min;
    }

    public final j$.util.stream.EnumC2262v3 d() {
        if (this.f25870e.get() > 0) {
            return j$.util.stream.EnumC2262v3.MAYBE_MORE;
        }
        return this.f25867b ? j$.util.stream.EnumC2262v3.UNLIMITED : j$.util.stream.EnumC2262v3.NO_MORE;
    }

    public final j$.util.Spliterator trySplit() {
        j$.util.Spliterator trySplit;
        if (this.f25870e.get() == 0 || (trySplit = this.f25866a.trySplit()) == null) {
            return null;
        }
        return c(trySplit);
    }

    public final long estimateSize() {
        return this.f25866a.estimateSize();
    }

    public final int characteristics() {
        return this.f25866a.characteristics() & (-16465);
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.c0 m14trySplit() {
        return (j$.util.c0) trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.W m12trySplit() {
        return (j$.util.W) trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.Z m13trySplit() {
        return (j$.util.Z) trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ j$.util.T m11trySplit() {
        return (j$.util.T) trySplit();
    }
}
