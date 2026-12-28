package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public static final o8.V f29922a = new o8.V();

    /* renamed from: b, reason: collision with root package name */
    private static final int f29923b = 65536;

    /* renamed from: c, reason: collision with root package name */
    private static final o8.U f29924c = new o8.U(new byte[0], 0, 0, false, false);

    /* renamed from: d, reason: collision with root package name */
    private static final int f29925d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReference[] f29926e;

    static {
        int highestOneBit = java.lang.Integer.highestOneBit((java.lang.Runtime.getRuntime().availableProcessors() * 2) - 1);
        f29925d = highestOneBit;
        java.util.concurrent.atomic.AtomicReference[] atomicReferenceArr = new java.util.concurrent.atomic.AtomicReference[highestOneBit];
        for (int i9 = 0; i9 < highestOneBit; i9++) {
            atomicReferenceArr[i9] = new java.util.concurrent.atomic.AtomicReference();
        }
        f29926e = atomicReferenceArr;
    }

    private V() {
    }

    private final java.util.concurrent.atomic.AtomicReference a() {
        return f29926e[(int) (java.lang.Thread.currentThread().getId() & (f29925d - 1))];
    }

    public static final void b(o8.U segment) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.f29920f != null || segment.f29921g != null) {
            throw new java.lang.IllegalArgumentException("Failed requirement.");
        }
        if (segment.f29918d) {
            return;
        }
        java.util.concurrent.atomic.AtomicReference a9 = f29922a.a();
        o8.U u9 = f29924c;
        o8.U u10 = (o8.U) a9.getAndSet(u9);
        if (u10 == u9) {
            return;
        }
        int i9 = u10 != null ? u10.f29917c : 0;
        if (i9 >= f29923b) {
            a9.set(u10);
            return;
        }
        segment.f29920f = u10;
        segment.f29916b = 0;
        segment.f29917c = i9 + 8192;
        a9.set(segment);
    }

    public static final o8.U c() {
        java.util.concurrent.atomic.AtomicReference a9 = f29922a.a();
        o8.U u9 = f29924c;
        o8.U u10 = (o8.U) a9.getAndSet(u9);
        if (u10 == u9) {
            return new o8.U();
        }
        if (u10 == null) {
            a9.set(null);
            return new o8.U();
        }
        a9.set(u10.f29920f);
        u10.f29920f = null;
        u10.f29917c = 0;
        return u10;
    }
}
