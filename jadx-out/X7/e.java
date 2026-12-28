package X7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final int f5656a;

    /* renamed from: b, reason: collision with root package name */
    private static final T7.G f5657b;

    /* renamed from: c, reason: collision with root package name */
    private static final T7.G f5658c;

    /* renamed from: d, reason: collision with root package name */
    private static final T7.G f5659d;

    /* renamed from: e, reason: collision with root package name */
    private static final T7.G f5660e;

    /* renamed from: f, reason: collision with root package name */
    private static final int f5661f;

    static {
        int e9;
        int e10;
        e9 = T7.J.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
        f5656a = e9;
        f5657b = new T7.G("PERMIT");
        f5658c = new T7.G("TAKEN");
        f5659d = new T7.G("BROKEN");
        f5660e = new T7.G("CANCELLED");
        e10 = T7.J.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
        f5661f = e10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X7.f h(long j9, X7.f fVar) {
        return new X7.f(j9, fVar, 0);
    }
}
