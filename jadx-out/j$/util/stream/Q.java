package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class Q extends java.util.concurrent.CountedCompleter {

    /* renamed from: a, reason: collision with root package name */
    public j$.util.Spliterator f25606a;

    /* renamed from: b, reason: collision with root package name */
    public final j$.util.stream.InterfaceC2192h2 f25607b;

    /* renamed from: c, reason: collision with root package name */
    public final j$.util.stream.AbstractC2154a f25608c;

    /* renamed from: d, reason: collision with root package name */
    public long f25609d;

    public Q(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator, j$.util.stream.InterfaceC2192h2 interfaceC2192h2) {
        super(null);
        this.f25607b = interfaceC2192h2;
        this.f25608c = abstractC2154a;
        this.f25606a = spliterator;
        this.f25609d = 0L;
    }

    public Q(j$.util.stream.Q q9, j$.util.Spliterator spliterator) {
        super(q9);
        this.f25606a = spliterator;
        this.f25607b = q9.f25607b;
        this.f25609d = q9.f25609d;
        this.f25608c = q9.f25608c;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        j$.util.Spliterator trySplit;
        j$.util.Spliterator spliterator = this.f25606a;
        long estimateSize = spliterator.estimateSize();
        long j9 = this.f25609d;
        if (j9 == 0) {
            j9 = j$.util.stream.AbstractC2169d.e(estimateSize);
            this.f25609d = j9;
        }
        boolean r9 = j$.util.stream.U2.SHORT_CIRCUIT.r(this.f25608c.f25702f);
        j$.util.stream.InterfaceC2192h2 interfaceC2192h2 = this.f25607b;
        boolean z9 = false;
        j$.util.stream.Q q9 = this;
        while (true) {
            if (r9 && interfaceC2192h2.n()) {
                break;
            }
            if (estimateSize <= j9 || (trySplit = spliterator.trySplit()) == null) {
                break;
            }
            j$.util.stream.Q q10 = new j$.util.stream.Q(q9, trySplit);
            q9.addToPendingCount(1);
            if (z9) {
                spliterator = trySplit;
            } else {
                j$.util.stream.Q q11 = q9;
                q9 = q10;
                q10 = q11;
            }
            z9 = !z9;
            q9.fork();
            q9 = q10;
            estimateSize = spliterator.estimateSize();
        }
        q9.f25608c.A(spliterator, interfaceC2192h2);
        q9.f25606a = null;
        q9.propagateCompletion();
    }
}
