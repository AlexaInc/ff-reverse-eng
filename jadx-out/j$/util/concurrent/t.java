package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class t implements java.util.function.BiConsumer, java.util.function.BiFunction, java.util.function.Consumer, java.util.function.Supplier, j$.util.stream.A3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25393a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.Object f25394b;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.Object f25395c;

    public /* synthetic */ t(int i9, java.lang.Object obj, java.lang.Object obj2) {
        this.f25393a = i9;
        this.f25394b = obj;
        this.f25395c = obj2;
    }

    public /* synthetic */ t(java.util.function.BiFunction biFunction, java.util.function.Function function) {
        this.f25393a = 2;
        this.f25395c = biFunction;
        this.f25394b = function;
    }

    public /* synthetic */ java.util.function.BiConsumer andThen(java.util.function.BiConsumer biConsumer) {
        switch (this.f25393a) {
        }
        return j$.com.android.tools.r8.a.b(this, biConsumer);
    }

    public /* synthetic */ java.util.function.BiFunction andThen(java.util.function.Function function) {
        return j$.util.function.a.b(this, function);
    }

    public /* synthetic */ java.util.function.Consumer andThen(java.util.function.Consumer consumer) {
        switch (this.f25393a) {
        }
        return j$.util.function.Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.BiFunction
    public java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
        return ((java.util.function.Function) this.f25394b).apply(((java.util.function.BiFunction) this.f25395c).apply(obj, obj2));
    }

    @Override // java.util.function.BiConsumer
    public void accept(java.lang.Object obj, java.lang.Object obj2) {
        switch (this.f25393a) {
            case 0:
                break;
            default:
                ((java.util.function.BiConsumer) this.f25394b).accept(obj, obj2);
                ((java.util.function.BiConsumer) this.f25395c).accept(obj, obj2);
                return;
        }
        do {
            java.lang.Object apply = ((java.util.function.BiFunction) this.f25395c).apply(obj, obj2);
            java.util.concurrent.ConcurrentMap concurrentMap = (java.util.concurrent.ConcurrentMap) this.f25394b;
            if (concurrentMap.replace(obj, obj2, apply)) {
                return;
            } else {
                obj2 = concurrentMap.get(obj);
            }
        } while (obj2 != null);
    }

    @Override // java.util.function.Supplier
    public java.lang.Object get() {
        return new j$.util.stream.C2210l0((j$.util.stream.EnumC2235q0) this.f25394b, (java.util.function.Predicate) this.f25395c);
    }

    public t(j$.util.stream.V2 v22, j$.util.stream.EnumC2235q0 enumC2235q0, java.util.function.Supplier supplier) {
        this.f25393a = 6;
        this.f25394b = enumC2235q0;
        this.f25395c = supplier;
    }

    @Override // j$.util.stream.A3
    public int d() {
        return j$.util.stream.U2.f25652u | j$.util.stream.U2.f25649r;
    }

    @Override // j$.util.stream.A3
    public java.lang.Object b(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        j$.util.stream.AbstractC2230p0 abstractC2230p0 = (j$.util.stream.AbstractC2230p0) ((java.util.function.Supplier) this.f25395c).get();
        abstractC2154a.R(spliterator, abstractC2230p0);
        return java.lang.Boolean.valueOf(abstractC2230p0.f25805b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j$.util.stream.A3
    public java.lang.Object c(j$.util.stream.AbstractC2154a abstractC2154a, j$.util.Spliterator spliterator) {
        return (java.lang.Boolean) new j$.util.stream.C2239r0(this, abstractC2154a, spliterator).invoke();
    }

    @Override // java.util.function.Consumer
    public void accept(java.lang.Object obj) {
        switch (this.f25393a) {
            case 3:
                ((java.util.function.Consumer) this.f25394b).accept(obj);
                ((java.util.function.Consumer) this.f25395c).accept(obj);
                break;
            case 4:
                if (obj == null) {
                    ((java.util.concurrent.atomic.AtomicBoolean) this.f25394b).set(true);
                    break;
                } else {
                    ((j$.util.concurrent.ConcurrentHashMap) this.f25395c).putIfAbsent(obj, java.lang.Boolean.TRUE);
                    break;
                }
            case 5:
            case 6:
            default:
                j$.util.stream.C2173d3 c2173d3 = (j$.util.stream.C2173d3) this.f25394b;
                c2173d3.getClass();
                if (c2173d3.f25737b.putIfAbsent(obj != null ? obj : j$.util.stream.C2173d3.f25735d, java.lang.Boolean.TRUE) == null) {
                    ((java.util.function.Consumer) this.f25395c).accept(obj);
                    break;
                }
                break;
            case 7:
                ((java.util.function.BiConsumer) this.f25394b).accept(this.f25395c, obj);
                break;
        }
    }
}
