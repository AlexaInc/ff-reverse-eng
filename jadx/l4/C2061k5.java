package l4;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: l4.k5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2061k5 implements Closeable, AutoCloseable {

    /* renamed from: h, reason: collision with root package name */
    private static final Map f21439h = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final String f21440a;

    /* renamed from: b, reason: collision with root package name */
    private int f21441b;

    /* renamed from: c, reason: collision with root package name */
    private double f21442c;

    /* renamed from: d, reason: collision with root package name */
    private long f21443d;

    /* renamed from: e, reason: collision with root package name */
    private long f21444e;

    /* renamed from: f, reason: collision with root package name */
    private long f21445f;

    /* renamed from: g, reason: collision with root package name */
    private long f21446g;

    private C2061k5(String str) {
        this.f21445f = 2147483647L;
        this.f21446g = -2147483648L;
        this.f21440a = str;
    }

    private final void a() {
        this.f21441b = 0;
        this.f21442c = 0.0d;
        this.f21443d = 0L;
        this.f21445f = 2147483647L;
        this.f21446g = -2147483648L;
    }

    public static C2061k5 e(String str) {
        C2047i5 c2047i5;
        K5.a();
        if (!K5.b()) {
            c2047i5 = C2047i5.f21408i;
            return c2047i5;
        }
        Map map = f21439h;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new C2061k5("detectorTaskWithResource#run"));
        }
        return (C2061k5) map.get("detectorTaskWithResource#run");
    }

    public C2061k5 b() {
        this.f21443d = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    public void c(long j5) {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j6 = this.f21444e;
        if (j6 != 0 && elapsedRealtimeNanos - j6 >= 1000000) {
            a();
        }
        this.f21444e = elapsedRealtimeNanos;
        this.f21441b++;
        this.f21442c += j5;
        this.f21445f = Math.min(this.f21445f, j5);
        this.f21446g = Math.max(this.f21446g, j5);
        if (this.f21441b % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.f21440a, Long.valueOf(j5), Integer.valueOf(this.f21441b), Long.valueOf(this.f21445f), Long.valueOf(this.f21446g), Integer.valueOf((int) (this.f21442c / this.f21441b)));
            K5.a();
        }
        if (this.f21441b % 500 == 0) {
            a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j5 = this.f21443d;
        if (j5 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        d(j5);
    }

    public void d(long j5) {
        c((SystemClock.elapsedRealtimeNanos() / 1000) - j5);
    }
}
