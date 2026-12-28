package S6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class d {

    /* renamed from: i, reason: collision with root package name */
    public static final S6.d.a f4160i = new S6.d.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final long f4161a;

    /* renamed from: b, reason: collision with root package name */
    private final long f4162b;

    /* renamed from: c, reason: collision with root package name */
    private final float f4163c;

    /* renamed from: d, reason: collision with root package name */
    private final float f4164d;

    /* renamed from: e, reason: collision with root package name */
    private final float f4165e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.Random f4166f;

    /* renamed from: g, reason: collision with root package name */
    private volatile long f4167g;

    /* renamed from: h, reason: collision with root package name */
    private volatile int f4168h;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(long j9, long j10, float f9, float f10, float f11) {
        this.f4161a = j9;
        this.f4162b = j10;
        this.f4163c = f9;
        this.f4164d = f10;
        this.f4165e = f11;
        this.f4166f = new java.util.Random(java.lang.System.currentTimeMillis());
        this.f4167g = j9;
    }

    private final void c(float f9) {
        this.f4167g = (long) java.lang.Math.min(this.f4167g * f9, this.f4162b);
        this.f4167g += g(this.f4167g * this.f4165e);
        this.f4168h++;
    }

    private final long g(float f9) {
        return (long) (this.f4166f.nextGaussian() * f9);
    }

    public final long a() {
        return this.f4167g;
    }

    public final int b() {
        return this.f4168h;
    }

    public final void d() {
        c(this.f4163c);
    }

    public final void e() {
        this.f4167g = this.f4161a;
        this.f4168h = 0;
    }

    public final boolean f() {
        return this.f4168h > 0;
    }

    public final void h() {
        if (f()) {
            java.lang.Thread.sleep(this.f4167g);
        }
    }

    public /* synthetic */ d(long j9, long j10, float f9, float f10, float f11, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? java.util.concurrent.TimeUnit.MILLISECONDS.toMillis(100L) : j9, (i9 & 2) != 0 ? java.util.concurrent.TimeUnit.MINUTES.toMillis(5L) : j10, (i9 & 4) != 0 ? 2.0f : f9, (i9 & 8) != 0 ? 5.0f : f10, (i9 & 16) != 0 ? 0.1f : f11);
    }
}
