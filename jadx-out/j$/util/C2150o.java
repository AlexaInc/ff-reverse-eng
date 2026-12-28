package j$.util;

/* renamed from: j$.util.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class C2150o implements java.util.function.Consumer, java.util.function.Predicate, java.util.function.Supplier, java.util.function.DoubleFunction, java.util.function.Function, java.util.function.LongFunction, java.util.function.BooleanSupplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25457a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.Object f25458b;

    public /* synthetic */ C2150o(int i9) {
        this.f25457a = i9;
    }

    public /* synthetic */ C2150o(int i9, java.lang.Object obj) {
        this.f25457a = i9;
        this.f25458b = obj;
    }

    public /* synthetic */ java.util.function.Predicate and(java.util.function.Predicate predicate) {
        return j$.util.function.a.a(this, predicate);
    }

    public /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        switch (this.f25457a) {
            case 0:
                break;
            case 7:
                break;
        }
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    public /* synthetic */ java.util.function.Function andThen(java.util.function.Function function) {
        return j$.util.function.Function$CC.$default$andThen(this, function);
    }

    public /* synthetic */ java.util.function.Function compose(java.util.function.Function function) {
        return j$.util.function.Function$CC.$default$compose(this, function);
    }

    public /* synthetic */ java.util.function.Predicate or(java.util.function.Predicate predicate) {
        return j$.util.function.a.f(this, predicate);
    }

    public java.util.function.Predicate negate() {
        return new j$.util.C2150o(1, this);
    }

    @Override // java.util.function.Predicate
    public boolean test(java.lang.Object obj) {
        return !((java.util.function.Predicate) this.f25458b).test(obj);
    }

    @Override // java.util.function.Function
    public java.lang.Object apply(java.lang.Object obj) {
        java.lang.Object apply = ((java.util.function.Function) this.f25458b).apply(obj);
        if (apply == null) {
            return null;
        }
        if (apply instanceof j$.util.stream.Stream) {
            return j$.util.stream.Stream.Wrapper.convert((j$.util.stream.Stream) apply);
        }
        if (apply instanceof java.util.stream.Stream) {
            return j$.util.stream.S2.k((java.util.stream.Stream) apply);
        }
        if (apply instanceof j$.util.stream.IntStream) {
            return j$.util.stream.IntStream.Wrapper.convert((j$.util.stream.IntStream) apply);
        }
        if (apply instanceof java.util.stream.IntStream) {
            return j$.util.stream.IntStream.VivifiedWrapper.convert((java.util.stream.IntStream) apply);
        }
        if (apply instanceof j$.util.stream.A) {
            return j$.util.stream.C2278z.k((j$.util.stream.A) apply);
        }
        if (apply instanceof java.util.stream.DoubleStream) {
            return j$.util.stream.C2273y.k((java.util.stream.DoubleStream) apply);
        }
        if (apply instanceof j$.util.stream.InterfaceC2200j0) {
            return j$.util.stream.C2195i0.k((j$.util.stream.InterfaceC2200j0) apply);
        }
        if (apply instanceof java.util.stream.LongStream) {
            return j$.util.stream.C2190h0.k((java.util.stream.LongStream) apply);
        }
        j$.util.C2140e.a("java.util.stream.*Stream", apply.getClass());
        throw null;
    }

    @Override // java.util.function.DoubleFunction
    public java.lang.Object apply(double d9) {
        java.lang.Object apply = ((java.util.function.DoubleFunction) this.f25458b).apply(d9);
        if (apply == null) {
            return null;
        }
        if (apply instanceof j$.util.stream.A) {
            return j$.util.stream.C2278z.k((j$.util.stream.A) apply);
        }
        if (apply instanceof java.util.stream.DoubleStream) {
            return j$.util.stream.C2273y.k((java.util.stream.DoubleStream) apply);
        }
        j$.util.C2140e.a("java.util.stream.DoubleStream", apply.getClass());
        throw null;
    }

    @Override // java.util.function.LongFunction
    public java.lang.Object apply(long j9) {
        java.lang.Object apply = ((java.util.function.LongFunction) this.f25458b).apply(j9);
        if (apply == null) {
            return null;
        }
        if (apply instanceof j$.util.stream.InterfaceC2200j0) {
            return j$.util.stream.C2195i0.k((j$.util.stream.InterfaceC2200j0) apply);
        }
        if (apply instanceof java.util.stream.LongStream) {
            return j$.util.stream.C2190h0.k((java.util.stream.LongStream) apply);
        }
        j$.util.C2140e.a("java.util.stream.LongStream", apply.getClass());
        throw null;
    }

    @Override // java.util.function.BooleanSupplier
    public boolean getAsBoolean() {
        switch (this.f25457a) {
            case 10:
                j$.util.stream.C2183f3 c2183f3 = (j$.util.stream.C2183f3) this.f25458b;
                return c2183f3.f25674d.tryAdvance(c2183f3.f25675e);
            case 11:
                j$.util.stream.C2193h3 c2193h3 = (j$.util.stream.C2193h3) this.f25458b;
                return c2193h3.f25674d.tryAdvance(c2193h3.f25675e);
            case 12:
                j$.util.stream.C2203j3 c2203j3 = (j$.util.stream.C2203j3) this.f25458b;
                return c2203j3.f25674d.tryAdvance(c2203j3.f25675e);
            default:
                j$.util.stream.C2277y3 c2277y3 = (j$.util.stream.C2277y3) this.f25458b;
                return c2277y3.f25674d.tryAdvance(c2277y3.f25675e);
        }
    }

    @Override // java.util.function.Supplier
    public java.lang.Object get() {
        switch (this.f25457a) {
            case 2:
                return ((j$.util.stream.AbstractC2154a) this.f25458b).O(0);
            default:
                return (j$.util.Spliterator) this.f25458b;
        }
    }

    public void b(j$.util.stream.T2 t22) {
        ((java.util.EnumMap) this.f25458b).put((java.util.EnumMap) t22, (j$.util.stream.T2) 1);
    }

    @Override // java.util.function.Consumer
    public void accept(java.lang.Object obj) {
        switch (this.f25457a) {
            case 0:
                ((java.util.function.Consumer) this.f25458b).accept(new j$.util.C2151p((java.util.Map.Entry) obj));
                break;
            case 7:
                ((j$.util.stream.InterfaceC2192h2) this.f25458b).accept((j$.util.stream.InterfaceC2192h2) obj);
                break;
            default:
                ((java.util.ArrayList) this.f25458b).add(obj);
                break;
        }
    }
}
