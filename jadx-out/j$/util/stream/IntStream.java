package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public interface IntStream extends j$.util.stream.InterfaceC2184g {
    j$.util.stream.IntStream a();

    j$.util.stream.A asDoubleStream();

    j$.util.stream.InterfaceC2200j0 asLongStream();

    j$.util.C2288z average();

    j$.util.stream.IntStream b();

    j$.util.stream.Stream boxed();

    j$.util.stream.IntStream c();

    java.lang.Object collect(java.util.function.Supplier supplier, java.util.function.ObjIntConsumer objIntConsumer, java.util.function.BiConsumer biConsumer);

    long count();

    j$.util.stream.IntStream d();

    j$.util.stream.IntStream distinct();

    j$.util.stream.A f();

    j$.util.A findAny();

    j$.util.A findFirst();

    void forEach(java.util.function.IntConsumer intConsumer);

    void forEachOrdered(java.util.function.IntConsumer intConsumer);

    boolean g();

    @Override // j$.util.stream.InterfaceC2184g
    j$.util.J iterator();

    j$.util.stream.IntStream limit(long j9);

    j$.util.stream.InterfaceC2200j0 m();

    j$.util.stream.Stream mapToObj(java.util.function.IntFunction intFunction);

    j$.util.A max();

    j$.util.A min();

    @Override // j$.util.stream.InterfaceC2184g
    j$.util.stream.IntStream parallel();

    j$.util.stream.IntStream peek(java.util.function.IntConsumer intConsumer);

    int reduce(int i9, java.util.function.IntBinaryOperator intBinaryOperator);

    j$.util.A reduce(java.util.function.IntBinaryOperator intBinaryOperator);

    boolean s();

    @Override // j$.util.stream.InterfaceC2184g
    j$.util.stream.IntStream sequential();

    j$.util.stream.IntStream skip(long j9);

    j$.util.stream.IntStream sorted();

    @Override // j$.util.stream.InterfaceC2184g
    j$.util.W spliterator();

    int sum();

    j$.util.C2285w summaryStatistics();

    int[] toArray();

    boolean v();

    j$.util.stream.IntStream y(j$.util.stream.J j9);

    public final /* synthetic */ class Wrapper implements java.util.stream.IntStream {
        public /* synthetic */ Wrapper() {
        }

        public static /* synthetic */ java.util.stream.IntStream convert(j$.util.stream.IntStream intStream) {
            if (intStream == null) {
                return null;
            }
            return intStream instanceof j$.util.stream.IntStream.VivifiedWrapper ? ((j$.util.stream.IntStream.VivifiedWrapper) intStream).f25560a : intStream.new Wrapper();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ boolean allMatch(java.util.function.IntPredicate intPredicate) {
            return j$.util.stream.IntStream.this.v();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ boolean anyMatch(java.util.function.IntPredicate intPredicate) {
            return j$.util.stream.IntStream.this.s();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.DoubleStream asDoubleStream() {
            return j$.util.stream.C2278z.k(j$.util.stream.IntStream.this.asDoubleStream());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.LongStream asLongStream() {
            return j$.util.stream.C2195i0.k(j$.util.stream.IntStream.this.asLongStream());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.OptionalDouble average() {
            return j$.com.android.tools.r8.a.G(j$.util.stream.IntStream.this.average());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.Stream boxed() {
            return j$.util.stream.Stream.Wrapper.convert(j$.util.stream.IntStream.this.boxed());
        }

        @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            j$.util.stream.IntStream.this.close();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.lang.Object collect(java.util.function.Supplier supplier, java.util.function.ObjIntConsumer objIntConsumer, java.util.function.BiConsumer biConsumer) {
            return j$.util.stream.IntStream.this.collect(supplier, objIntConsumer, biConsumer);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ long count() {
            return j$.util.stream.IntStream.this.count();
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream distinct() {
            return convert(j$.util.stream.IntStream.this.distinct());
        }

        public final /* synthetic */ java.util.stream.IntStream dropWhile(java.util.function.IntPredicate intPredicate) {
            return convert(j$.util.stream.IntStream.this.c());
        }

        public final /* synthetic */ boolean equals(java.lang.Object obj) {
            j$.util.stream.IntStream intStream = j$.util.stream.IntStream.this;
            if (obj instanceof j$.util.stream.IntStream.Wrapper) {
                obj = j$.util.stream.IntStream.this;
            }
            return intStream.equals(obj);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream filter(java.util.function.IntPredicate intPredicate) {
            return convert(j$.util.stream.IntStream.this.b());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.OptionalInt findAny() {
            return j$.com.android.tools.r8.a.H(j$.util.stream.IntStream.this.findAny());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.OptionalInt findFirst() {
            return j$.com.android.tools.r8.a.H(j$.util.stream.IntStream.this.findFirst());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ void forEach(java.util.function.IntConsumer intConsumer) {
            j$.util.stream.IntStream.this.forEach(intConsumer);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ void forEachOrdered(java.util.function.IntConsumer intConsumer) {
            j$.util.stream.IntStream.this.forEachOrdered(intConsumer);
        }

        public final /* synthetic */ int hashCode() {
            return j$.util.stream.IntStream.this.hashCode();
        }

        @Override // java.util.stream.BaseStream
        public final /* synthetic */ boolean isParallel() {
            return j$.util.stream.IntStream.this.isParallel();
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ java.util.Iterator<java.lang.Integer> iterator() {
            return j$.util.stream.IntStream.this.iterator();
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: iterator, reason: avoid collision after fix types in other method */
        public final /* synthetic */ java.util.Iterator<java.lang.Integer> iterator2() {
            j$.util.J it = j$.util.stream.IntStream.this.iterator();
            if (it == null) {
                return null;
            }
            return it instanceof j$.util.H ? ((j$.util.H) it).f25303a : new j$.util.I(it);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream limit(long j9) {
            return convert(j$.util.stream.IntStream.this.limit(j9));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream map(java.util.function.IntUnaryOperator intUnaryOperator) {
            return convert(j$.util.stream.IntStream.this.d());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.DoubleStream mapToDouble(java.util.function.IntToDoubleFunction intToDoubleFunction) {
            return j$.util.stream.C2278z.k(j$.util.stream.IntStream.this.f());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.LongStream mapToLong(java.util.function.IntToLongFunction intToLongFunction) {
            return j$.util.stream.C2195i0.k(j$.util.stream.IntStream.this.m());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.Stream mapToObj(java.util.function.IntFunction intFunction) {
            return j$.util.stream.Stream.Wrapper.convert(j$.util.stream.IntStream.this.mapToObj(intFunction));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.OptionalInt max() {
            return j$.com.android.tools.r8.a.H(j$.util.stream.IntStream.this.max());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.OptionalInt min() {
            return j$.com.android.tools.r8.a.H(j$.util.stream.IntStream.this.min());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ boolean noneMatch(java.util.function.IntPredicate intPredicate) {
            return j$.util.stream.IntStream.this.g();
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [java.util.stream.BaseStream, java.util.stream.IntStream] */
        @Override // java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream onClose(java.lang.Runnable runnable) {
            return j$.util.stream.C2179f.k(j$.util.stream.IntStream.this.onClose(runnable));
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.stream.BaseStream, java.util.stream.IntStream] */
        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream parallel() {
            return j$.util.stream.C2179f.k(j$.util.stream.IntStream.this.parallel());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: parallel, reason: avoid collision after fix types in other method */
        public final /* synthetic */ java.util.stream.IntStream parallel2() {
            return convert(j$.util.stream.IntStream.this.parallel());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream peek(java.util.function.IntConsumer intConsumer) {
            return convert(j$.util.stream.IntStream.this.peek(intConsumer));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ int reduce(int i9, java.util.function.IntBinaryOperator intBinaryOperator) {
            return j$.util.stream.IntStream.this.reduce(i9, intBinaryOperator);
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.OptionalInt reduce(java.util.function.IntBinaryOperator intBinaryOperator) {
            return j$.com.android.tools.r8.a.H(j$.util.stream.IntStream.this.reduce(intBinaryOperator));
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.stream.BaseStream, java.util.stream.IntStream] */
        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream sequential() {
            return j$.util.stream.C2179f.k(j$.util.stream.IntStream.this.sequential());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: sequential, reason: avoid collision after fix types in other method */
        public final /* synthetic */ java.util.stream.IntStream sequential2() {
            return convert(j$.util.stream.IntStream.this.sequential());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream skip(long j9) {
            return convert(j$.util.stream.IntStream.this.skip(j9));
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ java.util.stream.IntStream sorted() {
            return convert(j$.util.stream.IntStream.this.sorted());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        public final /* synthetic */ java.util.Spliterator<java.lang.Integer> spliterator() {
            return j$.util.V.a(j$.util.stream.IntStream.this.spliterator());
        }

        @Override // java.util.stream.IntStream, java.util.stream.BaseStream
        /* renamed from: spliterator, reason: avoid collision after fix types in other method */
        public final /* synthetic */ java.util.Spliterator<java.lang.Integer> spliterator2() {
            return j$.util.Spliterator.Wrapper.convert(j$.util.stream.IntStream.this.spliterator());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ int sum() {
            return j$.util.stream.IntStream.this.sum();
        }

        public final /* synthetic */ java.util.stream.IntStream takeWhile(java.util.function.IntPredicate intPredicate) {
            return convert(j$.util.stream.IntStream.this.a());
        }

        @Override // java.util.stream.IntStream
        public final /* synthetic */ int[] toArray() {
            return j$.util.stream.IntStream.this.toArray();
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.stream.BaseStream, java.util.stream.IntStream] */
        @Override // java.util.stream.BaseStream
        public final /* synthetic */ java.util.stream.IntStream unordered() {
            return j$.util.stream.C2179f.k(j$.util.stream.IntStream.this.unordered());
        }

        @Override // java.util.stream.IntStream
        public final java.util.IntSummaryStatistics summaryStatistics() {
            j$.util.stream.IntStream.this.summaryStatistics();
            throw new java.lang.Error("Java 8+ API desugaring (library desugaring) cannot convert to java.util.IntSummaryStatistics");
        }

        @Override // java.util.stream.IntStream
        public final java.util.stream.IntStream flatMap(java.util.function.IntFunction intFunction) {
            j$.util.stream.IntStream intStream = j$.util.stream.IntStream.this;
            j$.util.stream.J j9 = new j$.util.stream.J();
            j9.f25562a = intFunction;
            return convert(intStream.y(j9));
        }
    }

    public final /* synthetic */ class VivifiedWrapper implements j$.util.stream.IntStream, java.lang.AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.stream.IntStream f25560a;

        public /* synthetic */ VivifiedWrapper(java.util.stream.IntStream intStream) {
            this.f25560a = intStream;
        }

        public static /* synthetic */ j$.util.stream.IntStream convert(java.util.stream.IntStream intStream) {
            if (intStream == null) {
                return null;
            }
            return intStream instanceof j$.util.stream.IntStream.Wrapper ? j$.util.stream.IntStream.this : new j$.util.stream.IntStream.VivifiedWrapper(intStream);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.IntStream a() {
            return convert(this.f25560a.takeWhile(null));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.A asDoubleStream() {
            return j$.util.stream.C2273y.k(this.f25560a.asDoubleStream());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.InterfaceC2200j0 asLongStream() {
            return j$.util.stream.C2190h0.k(this.f25560a.asLongStream());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.C2288z average() {
            return j$.com.android.tools.r8.a.C(this.f25560a.average());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.IntStream b() {
            return convert(this.f25560a.filter(null));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.Stream boxed() {
            return j$.util.stream.S2.k(this.f25560a.boxed());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.IntStream c() {
            return convert(this.f25560a.dropWhile(null));
        }

        @Override // java.lang.AutoCloseable
        public final /* synthetic */ void close() {
            this.f25560a.close();
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ java.lang.Object collect(java.util.function.Supplier supplier, java.util.function.ObjIntConsumer objIntConsumer, java.util.function.BiConsumer biConsumer) {
            return this.f25560a.collect(supplier, objIntConsumer, biConsumer);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ long count() {
            return this.f25560a.count();
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.IntStream d() {
            return convert(this.f25560a.map(null));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.IntStream distinct() {
            return convert(this.f25560a.distinct());
        }

        public final /* synthetic */ boolean equals(java.lang.Object obj) {
            java.util.stream.IntStream intStream = this.f25560a;
            if (obj instanceof j$.util.stream.IntStream.VivifiedWrapper) {
                obj = ((j$.util.stream.IntStream.VivifiedWrapper) obj).f25560a;
            }
            return intStream.equals(obj);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.A f() {
            return j$.util.stream.C2273y.k(this.f25560a.mapToDouble(null));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.A findAny() {
            return j$.com.android.tools.r8.a.D(this.f25560a.findAny());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.A findFirst() {
            return j$.com.android.tools.r8.a.D(this.f25560a.findFirst());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ void forEach(java.util.function.IntConsumer intConsumer) {
            this.f25560a.forEach(intConsumer);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ void forEachOrdered(java.util.function.IntConsumer intConsumer) {
            this.f25560a.forEachOrdered(intConsumer);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ boolean g() {
            return this.f25560a.noneMatch(null);
        }

        public final /* synthetic */ int hashCode() {
            return this.f25560a.hashCode();
        }

        @Override // j$.util.stream.InterfaceC2184g
        public final /* synthetic */ boolean isParallel() {
            return this.f25560a.isParallel();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.PrimitiveIterator$OfInt] */
        @Override // j$.util.stream.IntStream, j$.util.stream.InterfaceC2184g
        public final /* synthetic */ j$.util.J iterator() {
            ?? it = this.f25560a.iterator();
            if (it == 0) {
                return null;
            }
            return it instanceof j$.util.I ? ((j$.util.I) it).f25304a : new j$.util.H(it);
        }

        @Override // j$.util.stream.InterfaceC2184g
        public final /* synthetic */ java.util.Iterator iterator() {
            return this.f25560a.iterator();
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.IntStream limit(long j9) {
            return convert(this.f25560a.limit(j9));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.InterfaceC2200j0 m() {
            return j$.util.stream.C2190h0.k(this.f25560a.mapToLong(null));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.Stream mapToObj(java.util.function.IntFunction intFunction) {
            return j$.util.stream.S2.k(this.f25560a.mapToObj(intFunction));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.A max() {
            return j$.com.android.tools.r8.a.D(this.f25560a.max());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.A min() {
            return j$.com.android.tools.r8.a.D(this.f25560a.min());
        }

        @Override // j$.util.stream.InterfaceC2184g
        public final /* synthetic */ j$.util.stream.InterfaceC2184g onClose(java.lang.Runnable runnable) {
            return j$.util.stream.C2174e.k(this.f25560a.onClose(runnable));
        }

        @Override // j$.util.stream.IntStream, j$.util.stream.InterfaceC2184g
        public final /* synthetic */ j$.util.stream.IntStream parallel() {
            return convert(this.f25560a.parallel());
        }

        @Override // j$.util.stream.InterfaceC2184g
        public final /* synthetic */ j$.util.stream.InterfaceC2184g parallel() {
            return j$.util.stream.C2174e.k(this.f25560a.parallel());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.IntStream peek(java.util.function.IntConsumer intConsumer) {
            return convert(this.f25560a.peek(intConsumer));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ int reduce(int i9, java.util.function.IntBinaryOperator intBinaryOperator) {
            return this.f25560a.reduce(i9, intBinaryOperator);
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.A reduce(java.util.function.IntBinaryOperator intBinaryOperator) {
            return j$.com.android.tools.r8.a.D(this.f25560a.reduce(intBinaryOperator));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ boolean s() {
            return this.f25560a.anyMatch(null);
        }

        @Override // j$.util.stream.IntStream, j$.util.stream.InterfaceC2184g
        public final /* synthetic */ j$.util.stream.IntStream sequential() {
            return convert(this.f25560a.sequential());
        }

        @Override // j$.util.stream.InterfaceC2184g
        public final /* synthetic */ j$.util.stream.InterfaceC2184g sequential() {
            return j$.util.stream.C2174e.k(this.f25560a.sequential());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.IntStream skip(long j9) {
            return convert(this.f25560a.skip(j9));
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ j$.util.stream.IntStream sorted() {
            return convert(this.f25560a.sorted());
        }

        @Override // j$.util.stream.InterfaceC2184g
        public final /* synthetic */ j$.util.Spliterator spliterator() {
            return j$.util.d0.a(this.f25560a.spliterator());
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Spliterator$OfInt] */
        @Override // j$.util.stream.IntStream, j$.util.stream.InterfaceC2184g
        public final /* synthetic */ j$.util.W spliterator() {
            return j$.util.U.a(this.f25560a.spliterator());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ int sum() {
            return this.f25560a.sum();
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ int[] toArray() {
            return this.f25560a.toArray();
        }

        @Override // j$.util.stream.InterfaceC2184g
        public final /* synthetic */ j$.util.stream.InterfaceC2184g unordered() {
            return j$.util.stream.C2174e.k(this.f25560a.unordered());
        }

        @Override // j$.util.stream.IntStream
        public final /* synthetic */ boolean v() {
            return this.f25560a.allMatch(null);
        }

        @Override // j$.util.stream.IntStream
        public final j$.util.C2285w summaryStatistics() {
            this.f25560a.summaryStatistics();
            throw new java.lang.Error("Java 8+ API desugaring (library desugaring) cannot convert from java.util.IntSummaryStatistics");
        }

        @Override // j$.util.stream.IntStream
        public final j$.util.stream.IntStream y(j$.util.stream.J j9) {
            java.util.stream.IntStream intStream = this.f25560a;
            j$.util.stream.J j10 = new j$.util.stream.J();
            j10.f25562a = j9;
            return convert(intStream.flatMap(j10));
        }
    }
}
