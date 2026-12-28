package l4;

/* renamed from: l4.k5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C2794k5 implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: h, reason: collision with root package name */
    private static final java.util.Map f28254h = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f28255a;

    /* renamed from: b, reason: collision with root package name */
    private int f28256b;

    /* renamed from: c, reason: collision with root package name */
    private double f28257c;

    /* renamed from: d, reason: collision with root package name */
    private long f28258d;

    /* renamed from: e, reason: collision with root package name */
    private long f28259e;

    /* renamed from: f, reason: collision with root package name */
    private long f28260f;

    /* renamed from: g, reason: collision with root package name */
    private long f28261g;

    private C2794k5(java.lang.String str) {
        this.f28260f = 2147483647L;
        this.f28261g = -2147483648L;
        this.f28255a = str;
    }

    private final void a() {
        this.f28256b = 0;
        this.f28257c = 0.0d;
        this.f28258d = 0L;
        this.f28260f = 2147483647L;
        this.f28261g = -2147483648L;
    }

    public static l4.C2794k5 e(java.lang.String str) {
        l4.C2780i5 c2780i5;
        l4.K5.a();
        if (!l4.K5.b()) {
            c2780i5 = l4.C2780i5.f28223i;
            return c2780i5;
        }
        java.util.Map map = f28254h;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new l4.C2794k5("detectorTaskWithResource#run"));
        }
        return (l4.C2794k5) map.get("detectorTaskWithResource#run");
    }

    public l4.C2794k5 b() {
        this.f28258d = android.os.SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    public void c(long j9) {
        long elapsedRealtimeNanos = android.os.SystemClock.elapsedRealtimeNanos() / 1000;
        long j10 = this.f28259e;
        if (j10 != 0 && elapsedRealtimeNanos - j10 >= 1000000) {
            a();
        }
        this.f28259e = elapsedRealtimeNanos;
        this.f28256b++;
        this.f28257c += j9;
        this.f28260f = java.lang.Math.min(this.f28260f, j9);
        this.f28261g = java.lang.Math.max(this.f28261g, j9);
        if (this.f28256b % 50 == 0) {
            java.lang.String.format(java.util.Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.f28255a, java.lang.Long.valueOf(j9), java.lang.Integer.valueOf(this.f28256b), java.lang.Long.valueOf(this.f28260f), java.lang.Long.valueOf(this.f28261g), java.lang.Integer.valueOf((int) (this.f28257c / this.f28256b)));
            l4.K5.a();
        }
        if (this.f28256b % 500 == 0) {
            a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j9 = this.f28258d;
        if (j9 == 0) {
            throw new java.lang.IllegalStateException("Did you forget to call start()?");
        }
        d(j9);
    }

    public void d(long j9) {
        c((android.os.SystemClock.elapsedRealtimeNanos() / 1000) - j9);
    }
}
