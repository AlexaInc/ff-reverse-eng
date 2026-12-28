package j$.util.stream;

/* renamed from: j$.util.stream.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2159b extends j$.util.stream.AbstractC2169d {

    /* renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f25712h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f25713i;

    public abstract java.lang.Object h();

    public AbstractC2159b(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        super(abstractC2154a, spliterator);
        this.f25712h = new java.util.concurrent.atomic.AtomicReference(null);
    }

    public AbstractC2159b(j$.util.stream.AbstractC2159b abstractC2159b, j$.util.Spliterator spliterator) {
        super(abstractC2159b, spliterator);
        this.f25712h = abstractC2159b.f25712h;
    }

    @Override // j$.util.stream.AbstractC2169d, java.util.concurrent.CountedCompleter
    public final void compute() {
        java.lang.Object obj;
        j$.util.Spliterator trySplit;
        j$.util.Spliterator spliterator = this.f25727b;
        long estimateSize = spliterator.estimateSize();
        long j9 = this.f25728c;
        if (j9 == 0) {
            j9 = j$.util.stream.AbstractC2169d.e(estimateSize);
            this.f25728c = j9;
        }
        java.util.concurrent.atomic.AtomicReference atomicReference = this.f25712h;
        boolean z9 = false;
        j$.util.stream.AbstractC2159b abstractC2159b = this;
        while (true) {
            obj = atomicReference.get();
            if (obj != null) {
                break;
            }
            boolean z10 = abstractC2159b.f25713i;
            if (!z10) {
                java.util.concurrent.CountedCompleter<?> completer = abstractC2159b.getCompleter();
                while (true) {
                    j$.util.stream.AbstractC2159b abstractC2159b2 = (j$.util.stream.AbstractC2159b) ((j$.util.stream.AbstractC2169d) completer);
                    if (z10 || abstractC2159b2 == null) {
                        break;
                    }
                    z10 = abstractC2159b2.f25713i;
                    completer = abstractC2159b2.getCompleter();
                }
            }
            if (z10) {
                obj = abstractC2159b.h();
                break;
            }
            if (estimateSize <= j9 || (trySplit = spliterator.trySplit()) == null) {
                break;
            }
            j$.util.stream.AbstractC2159b abstractC2159b3 = (j$.util.stream.AbstractC2159b) abstractC2159b.c(trySplit);
            abstractC2159b.f25729d = abstractC2159b3;
            j$.util.stream.AbstractC2159b abstractC2159b4 = (j$.util.stream.AbstractC2159b) abstractC2159b.c(spliterator);
            abstractC2159b.f25730e = abstractC2159b4;
            abstractC2159b.setPendingCount(1);
            if (z9) {
                spliterator = trySplit;
                abstractC2159b = abstractC2159b3;
                abstractC2159b3 = abstractC2159b4;
            } else {
                abstractC2159b = abstractC2159b4;
            }
            z9 = !z9;
            abstractC2159b3.fork();
            estimateSize = spliterator.estimateSize();
        }
        obj = abstractC2159b.a();
        abstractC2159b.d(obj);
        abstractC2159b.tryComplete();
    }

    @Override // j$.util.stream.AbstractC2169d
    public final void d(java.lang.Object obj) {
        if (!b()) {
            this.f25731f = obj;
        } else if (obj != null) {
            java.util.concurrent.atomic.AtomicReference atomicReference = this.f25712h;
            while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
            }
        }
    }

    @Override // j$.util.stream.AbstractC2169d, java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final java.lang.Object getRawResult() {
        return i();
    }

    public final java.lang.Object i() {
        if (b()) {
            java.lang.Object obj = this.f25712h.get();
            return obj == null ? h() : obj;
        }
        return this.f25731f;
    }

    public void f() {
        this.f25713i = true;
    }

    public final void g() {
        j$.util.stream.AbstractC2159b abstractC2159b = this;
        for (j$.util.stream.AbstractC2159b abstractC2159b2 = (j$.util.stream.AbstractC2159b) ((j$.util.stream.AbstractC2169d) getCompleter()); abstractC2159b2 != null; abstractC2159b2 = (j$.util.stream.AbstractC2159b) ((j$.util.stream.AbstractC2169d) abstractC2159b2.getCompleter())) {
            if (abstractC2159b2.f25729d == abstractC2159b) {
                j$.util.stream.AbstractC2159b abstractC2159b3 = (j$.util.stream.AbstractC2159b) abstractC2159b2.f25730e;
                if (!abstractC2159b3.f25713i) {
                    abstractC2159b3.f();
                }
            }
            abstractC2159b = abstractC2159b2;
        }
    }
}
