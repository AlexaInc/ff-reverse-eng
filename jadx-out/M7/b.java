package M7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b implements kotlin.sequences.Sequence, M7.c {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.sequences.Sequence f2639a;

    /* renamed from: b, reason: collision with root package name */
    private final int f2640b;

    public static final class a implements java.util.Iterator, H7.a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Iterator f2641a;

        /* renamed from: b, reason: collision with root package name */
        private int f2642b;

        a(M7.b bVar) {
            this.f2641a = bVar.f2639a.iterator();
            this.f2642b = bVar.f2640b;
        }

        private final void a() {
            while (this.f2642b > 0 && this.f2641a.hasNext()) {
                this.f2641a.next();
                this.f2642b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f2641a.hasNext();
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            a();
            return this.f2641a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(kotlin.sequences.Sequence sequence, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f2639a = sequence;
        this.f2640b = i9;
        if (i9 >= 0) {
            return;
        }
        throw new java.lang.IllegalArgumentException(("count must be non-negative, but was " + i9 + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR).toString());
    }

    @Override // M7.c
    public kotlin.sequences.Sequence a(int i9) {
        int i10 = this.f2640b + i9;
        return i10 < 0 ? new M7.b(this, i9) : new M7.b(this.f2639a, i10);
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator iterator() {
        return new M7.b.a(this);
    }
}
