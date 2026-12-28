package H6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public static final H6.A f1393a = new H6.A();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicInteger f1394b = new java.util.concurrent.atomic.AtomicInteger();

    /* renamed from: c, reason: collision with root package name */
    private static final s7.InterfaceC3236i f1395c = s7.AbstractC3237j.a(H6.A.a.f1397b);

    /* renamed from: d, reason: collision with root package name */
    private static final s7.InterfaceC3236i f1396d = s7.AbstractC3237j.a(H6.A.b.f1398b);

    static final class a extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final H6.A.a f1397b = new H6.A.a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final android.os.Handler invoke() {
            return new android.os.Handler(android.os.Looper.getMainLooper());
        }
    }

    static final class b extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final H6.A.b f1398b = new H6.A.b();

        b() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.Thread e(java.lang.Runnable runnable) {
            return new java.lang.Thread(runnable, "vk-api-network-thread-" + H6.A.f1394b.getAndIncrement());
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final java.util.concurrent.ExecutorService invoke() {
            return java.util.concurrent.Executors.newFixedThreadPool(32, new java.util.concurrent.ThreadFactory() { // from class: H6.B
                @Override // java.util.concurrent.ThreadFactory
                public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                    java.lang.Thread e9;
                    e9 = H6.A.b.e(runnable);
                    return e9;
                }
            });
        }
    }

    private A() {
    }

    private final android.os.Handler b() {
        return (android.os.Handler) f1395c.getValue();
    }

    public static final void d(java.lang.Runnable runnable, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (kotlin.jvm.internal.Intrinsics.a(android.os.Looper.myLooper(), android.os.Looper.getMainLooper()) && j9 == 0) {
            runnable.run();
        } else {
            f1393a.b().postDelayed(runnable, j9);
        }
    }

    public static /* synthetic */ void e(java.lang.Runnable runnable, long j9, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            j9 = 0;
        }
        d(runnable, j9);
    }

    public final java.util.concurrent.ExecutorService c() {
        java.lang.Object value = f1396d.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(value, "<get-networkExecutor>(...)");
        return (java.util.concurrent.ExecutorService) value;
    }
}
