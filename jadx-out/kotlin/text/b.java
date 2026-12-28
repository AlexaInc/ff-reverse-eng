package kotlin.text;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class b implements kotlin.sequences.Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.CharSequence f27409a;

    /* renamed from: b, reason: collision with root package name */
    private final int f27410b;

    /* renamed from: c, reason: collision with root package name */
    private final int f27411c;

    /* renamed from: d, reason: collision with root package name */
    private final kotlin.jvm.functions.Function2 f27412d;

    public static final class a implements java.util.Iterator, H7.a {

        /* renamed from: a, reason: collision with root package name */
        private int f27413a = -1;

        /* renamed from: b, reason: collision with root package name */
        private int f27414b;

        /* renamed from: c, reason: collision with root package name */
        private int f27415c;

        /* renamed from: d, reason: collision with root package name */
        private kotlin.ranges.IntRange f27416d;

        /* renamed from: e, reason: collision with root package name */
        private int f27417e;

        a() {
            int f9 = kotlin.ranges.d.f(kotlin.text.b.this.f27410b, 0, kotlin.text.b.this.f27409a.length());
            this.f27414b = f9;
            this.f27415c = f9;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        
            if (r0 < r6.f27418f.f27411c) goto L10;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.f27415c
                r1 = 0
                if (r0 >= 0) goto Lb
                r6.f27413a = r1
                r0 = 0
                r6.f27416d = r0
                return
            Lb:
                kotlin.text.b r0 = kotlin.text.b.this
                int r0 = kotlin.text.b.d(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L22
                int r0 = r6.f27417e
                int r0 = r0 + r3
                r6.f27417e = r0
                kotlin.text.b r4 = kotlin.text.b.this
                int r4 = kotlin.text.b.d(r4)
                if (r0 >= r4) goto L30
            L22:
                int r0 = r6.f27415c
                kotlin.text.b r4 = kotlin.text.b.this
                java.lang.CharSequence r4 = kotlin.text.b.c(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L46
            L30:
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r6.f27414b
                kotlin.text.b r4 = kotlin.text.b.this
                java.lang.CharSequence r4 = kotlin.text.b.c(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.T(r4)
                r0.<init>(r1, r4)
                r6.f27416d = r0
                r6.f27415c = r2
                goto L9b
            L46:
                kotlin.text.b r0 = kotlin.text.b.this
                kotlin.jvm.functions.Function2 r0 = kotlin.text.b.b(r0)
                kotlin.text.b r4 = kotlin.text.b.this
                java.lang.CharSequence r4 = kotlin.text.b.c(r4)
                int r5 = r6.f27415c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L76
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r6.f27414b
                kotlin.text.b r4 = kotlin.text.b.this
                java.lang.CharSequence r4 = kotlin.text.b.c(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.T(r4)
                r0.<init>(r1, r4)
                r6.f27416d = r0
                r6.f27415c = r2
                goto L9b
            L76:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f27414b
                kotlin.ranges.IntRange r4 = kotlin.ranges.d.k(r4, r2)
                r6.f27416d = r4
                int r2 = r2 + r0
                r6.f27414b = r2
                if (r0 != 0) goto L98
                r1 = 1
            L98:
                int r2 = r2 + r1
                r6.f27415c = r2
            L9b:
                r6.f27413a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.b.a.a():void");
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public kotlin.ranges.IntRange next() {
            if (this.f27413a == -1) {
                a();
            }
            if (this.f27413a == 0) {
                throw new java.util.NoSuchElementException();
            }
            kotlin.ranges.IntRange intRange = this.f27416d;
            kotlin.jvm.internal.Intrinsics.d(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f27416d = null;
            this.f27413a = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f27413a == -1) {
                a();
            }
            return this.f27413a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(java.lang.CharSequence input, int i9, int i10, kotlin.jvm.functions.Function2 getNextMatch) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(getNextMatch, "getNextMatch");
        this.f27409a = input;
        this.f27410b = i9;
        this.f27411c = i10;
        this.f27412d = getNextMatch;
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator iterator() {
        return new kotlin.text.b.a();
    }
}
