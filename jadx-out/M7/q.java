package M7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class q implements kotlin.sequences.Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.sequences.Sequence f2666a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.jvm.functions.Function1 f2667b;

    public static final class a implements java.util.Iterator, H7.a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Iterator f2668a;

        a() {
            this.f2668a = M7.q.this.f2666a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2668a.hasNext();
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            return M7.q.this.f2667b.invoke(this.f2668a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public q(kotlin.sequences.Sequence sequence, kotlin.jvm.functions.Function1 transformer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "sequence");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.f2666a = sequence;
        this.f2667b = transformer;
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator iterator() {
        return new M7.q.a();
    }
}
