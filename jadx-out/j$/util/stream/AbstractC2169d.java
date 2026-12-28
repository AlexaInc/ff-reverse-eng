package j$.util.stream;

/* renamed from: j$.util.stream.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2169d extends java.util.concurrent.CountedCompleter {

    /* renamed from: g, reason: collision with root package name */
    public static final int f25725g = java.util.concurrent.ForkJoinPool.getCommonPoolParallelism() << 2;

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.stream.AbstractC2154a f25726a;

    /* renamed from: b, reason: collision with root package name */
    public j$.util.Spliterator f25727b;

    /* renamed from: c, reason: collision with root package name */
    public long f25728c;

    /* renamed from: d, reason: collision with root package name */
    public j$.util.stream.AbstractC2169d f25729d;

    /* renamed from: e, reason: collision with root package name */
    public j$.util.stream.AbstractC2169d f25730e;

    /* renamed from: f, reason: collision with root package name */
    public java.lang.Object f25731f;

    public abstract java.lang.Object a();

    public abstract j$.util.stream.AbstractC2169d c(j$.util.Spliterator spliterator);

    public AbstractC2169d(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        super(null);
        this.f25726a = abstractC2154a;
        this.f25727b = spliterator;
        this.f25728c = 0L;
    }

    public AbstractC2169d(j$.util.stream.AbstractC2169d abstractC2169d, j$.util.Spliterator spliterator) {
        super(abstractC2169d);
        this.f25727b = spliterator;
        this.f25726a = abstractC2169d.f25726a;
        this.f25728c = abstractC2169d.f25728c;
    }

    public static long e(long j9) {
        long j10 = j9 / f25725g;
        if (j10 > 0) {
            return j10;
        }
        return 1L;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public java.lang.Object getRawResult() {
        return this.f25731f;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final void setRawResult(java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.IllegalStateException();
        }
    }

    public void d(java.lang.Object obj) {
        this.f25731f = obj;
    }

    public final boolean b() {
        return ((j$.util.stream.AbstractC2169d) getCompleter()) == null;
    }

    @Override // java.util.concurrent.CountedCompleter
    public void compute() {
        j$.util.Spliterator trySplit;
        j$.util.Spliterator spliterator = this.f25727b;
        long estimateSize = spliterator.estimateSize();
        long j9 = this.f25728c;
        if (j9 == 0) {
            j9 = e(estimateSize);
            this.f25728c = j9;
        }
        boolean z9 = false;
        j$.util.stream.AbstractC2169d abstractC2169d = this;
        while (estimateSize > j9 && (trySplit = spliterator.trySplit()) != null) {
            j$.util.stream.AbstractC2169d c9 = abstractC2169d.c(trySplit);
            abstractC2169d.f25729d = c9;
            j$.util.stream.AbstractC2169d c10 = abstractC2169d.c(spliterator);
            abstractC2169d.f25730e = c10;
            abstractC2169d.setPendingCount(1);
            if (z9) {
                spliterator = trySplit;
                abstractC2169d = c9;
                c9 = c10;
            } else {
                abstractC2169d = c10;
            }
            z9 = !z9;
            c9.fork();
            estimateSize = spliterator.estimateSize();
        }
        abstractC2169d.d(abstractC2169d.a());
        abstractC2169d.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public void onCompletion(java.util.concurrent.CountedCompleter countedCompleter) {
        this.f25727b = null;
        this.f25730e = null;
        this.f25729d = null;
    }
}
