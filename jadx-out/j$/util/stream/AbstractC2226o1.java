package j$.util.stream;

/* renamed from: j$.util.stream.o1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2226o1 extends java.util.concurrent.CountedCompleter implements j$.util.stream.InterfaceC2192h2 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.Spliterator f25792a;

    /* renamed from: b, reason: collision with root package name */
    public final j$.util.stream.AbstractC2154a f25793b;

    /* renamed from: c, reason: collision with root package name */
    public final long f25794c;

    /* renamed from: d, reason: collision with root package name */
    public final long f25795d;

    /* renamed from: e, reason: collision with root package name */
    public final long f25796e;

    /* renamed from: f, reason: collision with root package name */
    public int f25797f;

    /* renamed from: g, reason: collision with root package name */
    public int f25798g;

    public /* synthetic */ void accept(double d9) {
        j$.util.stream.AbstractC2245s1.a();
        throw null;
    }

    public /* synthetic */ void accept(int i9) {
        j$.util.stream.AbstractC2245s1.k();
        throw null;
    }

    public /* synthetic */ void accept(long j9) {
        j$.util.stream.AbstractC2245s1.l();
        throw null;
    }

    public final /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    public abstract j$.util.stream.AbstractC2226o1 b(j$.util.Spliterator spliterator, long j9, long j10);

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ void k() {
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final /* synthetic */ boolean n() {
        return false;
    }

    public AbstractC2226o1(j$.util.Spliterator spliterator, j$.util.stream.AbstractC2154a abstractC2154a, int i9) {
        this.f25792a = spliterator;
        this.f25793b = abstractC2154a;
        this.f25794c = j$.util.stream.AbstractC2169d.e(spliterator.estimateSize());
        this.f25795d = 0L;
        this.f25796e = i9;
    }

    public AbstractC2226o1(j$.util.stream.AbstractC2226o1 abstractC2226o1, j$.util.Spliterator spliterator, long j9, long j10, int i9) {
        super(abstractC2226o1);
        this.f25792a = spliterator;
        this.f25793b = abstractC2226o1.f25793b;
        this.f25794c = abstractC2226o1.f25794c;
        this.f25795d = j9;
        this.f25796e = j10;
        if (j9 < 0 || j10 < 0 || (j9 + j10) - 1 >= i9) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("offset and length interval [%d, %d + %d) is not within array size interval [0, %d)", java.lang.Long.valueOf(j9), java.lang.Long.valueOf(j9), java.lang.Long.valueOf(j10), java.lang.Integer.valueOf(i9)));
        }
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        j$.util.Spliterator trySplit;
        j$.util.Spliterator spliterator = this.f25792a;
        j$.util.stream.AbstractC2226o1 abstractC2226o1 = this;
        while (spliterator.estimateSize() > abstractC2226o1.f25794c && (trySplit = spliterator.trySplit()) != null) {
            abstractC2226o1.setPendingCount(1);
            long estimateSize = trySplit.estimateSize();
            j$.util.stream.AbstractC2226o1 abstractC2226o12 = abstractC2226o1;
            abstractC2226o12.b(trySplit, abstractC2226o1.f25795d, estimateSize).fork();
            abstractC2226o1 = abstractC2226o12.b(spliterator, abstractC2226o12.f25795d + estimateSize, abstractC2226o12.f25796e - estimateSize);
        }
        j$.util.stream.AbstractC2226o1 abstractC2226o13 = abstractC2226o1;
        abstractC2226o13.f25793b.R(spliterator, abstractC2226o13);
        abstractC2226o13.propagateCompletion();
    }

    @Override // j$.util.stream.InterfaceC2192h2
    public final void l(long j9) {
        long j10 = this.f25796e;
        if (j9 > j10) {
            throw new java.lang.IllegalStateException("size passed to Sink.begin exceeds array length");
        }
        int i9 = (int) this.f25795d;
        this.f25797f = i9;
        this.f25798g = i9 + ((int) j10);
    }
}
