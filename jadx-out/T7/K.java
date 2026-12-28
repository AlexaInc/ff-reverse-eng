package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class K {

    /* renamed from: a, reason: collision with root package name */
    public static final T7.G f4621a = new T7.G("NO_THREAD_ELEMENTS");

    /* renamed from: b, reason: collision with root package name */
    private static final kotlin.jvm.functions.Function2 f4622b = T7.K.a.f4625b;

    /* renamed from: c, reason: collision with root package name */
    private static final kotlin.jvm.functions.Function2 f4623c = T7.K.b.f4626b;

    /* renamed from: d, reason: collision with root package name */
    private static final kotlin.jvm.functions.Function2 f4624d = T7.K.c.f4627b;

    static final class a extends G7.n implements kotlin.jvm.functions.Function2 {

        /* renamed from: b, reason: collision with root package name */
        public static final T7.K.a f4625b = new T7.K.a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Object invoke(java.lang.Object obj, kotlin.coroutines.CoroutineContext.Element element) {
            if (!(element instanceof O7.N0)) {
                return obj;
            }
            java.lang.Integer num = obj instanceof java.lang.Integer ? (java.lang.Integer) obj : null;
            int intValue = num != null ? num.intValue() : 1;
            return intValue == 0 ? element : java.lang.Integer.valueOf(intValue + 1);
        }
    }

    static final class b extends G7.n implements kotlin.jvm.functions.Function2 {

        /* renamed from: b, reason: collision with root package name */
        public static final T7.K.b f4626b = new T7.K.b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final O7.N0 invoke(O7.N0 n02, kotlin.coroutines.CoroutineContext.Element element) {
            if (n02 != null) {
                return n02;
            }
            if (element instanceof O7.N0) {
                return (O7.N0) element;
            }
            return null;
        }
    }

    static final class c extends G7.n implements kotlin.jvm.functions.Function2 {

        /* renamed from: b, reason: collision with root package name */
        public static final T7.K.c f4627b = new T7.K.c();

        c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T7.O invoke(T7.O o9, kotlin.coroutines.CoroutineContext.Element element) {
            if (element instanceof O7.N0) {
                O7.N0 n02 = (O7.N0) element;
                o9.a(n02, n02.M(o9.f4630a));
            }
            return o9;
        }
    }

    public static final void a(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Object obj) {
        if (obj == f4621a) {
            return;
        }
        if (obj instanceof T7.O) {
            ((T7.O) obj).b(coroutineContext);
            return;
        }
        java.lang.Object G9 = coroutineContext.G(null, f4623c);
        kotlin.jvm.internal.Intrinsics.d(G9, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((O7.N0) G9).x(coroutineContext, obj);
    }

    public static final java.lang.Object b(kotlin.coroutines.CoroutineContext coroutineContext) {
        java.lang.Object G9 = coroutineContext.G(0, f4622b);
        kotlin.jvm.internal.Intrinsics.c(G9);
        return G9;
    }

    public static final java.lang.Object c(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return f4621a;
        }
        if (obj instanceof java.lang.Integer) {
            return coroutineContext.G(new T7.O(coroutineContext, ((java.lang.Number) obj).intValue()), f4624d);
        }
        kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((O7.N0) obj).M(coroutineContext);
    }
}
