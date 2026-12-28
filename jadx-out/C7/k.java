package C7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class k implements kotlin.sequences.Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final java.io.BufferedReader f475a;

    public static final class a implements java.util.Iterator, H7.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f476a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f477b;

        a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.String next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            java.lang.String str = this.f476a;
            this.f476a = null;
            kotlin.jvm.internal.Intrinsics.c(str);
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f476a == null && !this.f477b) {
                java.lang.String readLine = C7.k.this.f475a.readLine();
                this.f476a = readLine;
                if (readLine == null) {
                    this.f477b = true;
                }
            }
            return this.f476a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public k(java.io.BufferedReader reader) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reader, "reader");
        this.f475a = reader;
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator iterator() {
        return new C7.k.a();
    }
}
