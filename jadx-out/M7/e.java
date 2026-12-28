package M7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class e implements kotlin.sequences.Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.sequences.Sequence f2644a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f2645b;

    /* renamed from: c, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f2646c;

    public static final class a implements java.util.Iterator, H7.a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Iterator f2647a;

        /* renamed from: b, reason: collision with root package name */
        private int f2648b = -1;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Object f2649c;

        a() {
            this.f2647a = M7.e.this.f2644a.iterator();
        }

        private final void a() {
            while (this.f2647a.hasNext()) {
                java.lang.Object next = this.f2647a.next();
                if (((java.lang.Boolean) M7.e.this.f2646c.invoke(next)).booleanValue() == M7.e.this.f2645b) {
                    this.f2649c = next;
                    this.f2648b = 1;
                    return;
                }
            }
            this.f2648b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f2648b == -1) {
                a();
            }
            return this.f2648b == 1;
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            if (this.f2648b == -1) {
                a();
            }
            if (this.f2648b == 0) {
                throw new java.util.NoSuchElementException();
            }
            java.lang.Object obj = this.f2649c;
            this.f2649c = null;
            this.f2648b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(kotlin.sequences.Sequence sequence, boolean z9, kotlin.jvm.functions.Function1 predicate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "sequence");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f2644a = sequence;
        this.f2645b = z9;
        this.f2646c = predicate;
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator iterator() {
        return new M7.e.a();
    }
}
