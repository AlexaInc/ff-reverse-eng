package M7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class f implements kotlin.sequences.Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.jvm.functions.Function0 f2651a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f2652b;

    public static final class a implements java.util.Iterator, H7.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Object f2653a;

        /* renamed from: b, reason: collision with root package name */
        private int f2654b = -2;

        a() {
        }

        private final void a() {
            java.lang.Object invoke;
            if (this.f2654b == -2) {
                invoke = M7.f.this.f2651a.invoke();
            } else {
                kotlin.jvm.functions.Function1 function1 = M7.f.this.f2652b;
                java.lang.Object obj = this.f2653a;
                kotlin.jvm.internal.Intrinsics.c(obj);
                invoke = function1.invoke(obj);
            }
            this.f2653a = invoke;
            this.f2654b = invoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f2654b < 0) {
                a();
            }
            return this.f2654b == 1;
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            if (this.f2654b < 0) {
                a();
            }
            if (this.f2654b == 0) {
                throw new java.util.NoSuchElementException();
            }
            java.lang.Object obj = this.f2653a;
            kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f2654b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(kotlin.jvm.functions.Function0 getInitialValue, kotlin.jvm.functions.Function1 getNextValue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(getInitialValue, "getInitialValue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(getNextValue, "getNextValue");
        this.f2651a = getInitialValue;
        this.f2652b = getNextValue;
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator iterator() {
        return new M7.f.a();
    }
}
