package V7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final java.lang.String f5158a = T7.H.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* renamed from: b, reason: collision with root package name */
    public static final long f5159b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f5160c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f5161d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f5162e;

    /* renamed from: f, reason: collision with root package name */
    public static V7.g f5163f;

    /* renamed from: g, reason: collision with root package name */
    public static final V7.i f5164g;

    /* renamed from: h, reason: collision with root package name */
    public static final V7.i f5165h;

    static {
        long f9;
        int e9;
        int e10;
        long f10;
        f9 = T7.J.f("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        f5159b = f9;
        e9 = T7.J.e("kotlinx.coroutines.scheduler.core.pool.size", kotlin.ranges.d.b(T7.H.a(), 2), 1, 0, 8, null);
        f5160c = e9;
        e10 = T7.J.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        f5161d = e10;
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
        f10 = T7.J.f("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        f5162e = timeUnit.toNanos(f10);
        f5163f = V7.e.f5148a;
        f5164g = new V7.j(0);
        f5165h = new V7.j(1);
    }
}
