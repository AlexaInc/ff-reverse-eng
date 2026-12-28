package k6;

/* renamed from: k6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2675a {

    /* renamed from: c, reason: collision with root package name */
    private static final z3.C3513e f27281c = new z3.C3513e("StreamingFormatChecker", "");

    /* renamed from: a, reason: collision with root package name */
    private final java.util.LinkedList f27282a = new java.util.LinkedList();

    /* renamed from: b, reason: collision with root package name */
    private long f27283b = -1;

    public void a(j6.C2366a c2366a) {
        if (c2366a.f() != -1) {
            return;
        }
        long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
        this.f27282a.add(java.lang.Long.valueOf(elapsedRealtime));
        if (this.f27282a.size() > 5) {
            this.f27282a.removeFirst();
        }
        if (this.f27282a.size() != 5 || elapsedRealtime - ((java.lang.Long) z3.AbstractC3519k.l((java.lang.Long) this.f27282a.peekFirst())).longValue() >= 5000) {
            return;
        }
        long j9 = this.f27283b;
        if (j9 == -1 || elapsedRealtime - j9 >= java.util.concurrent.TimeUnit.SECONDS.toMillis(5L)) {
            this.f27283b = elapsedRealtime;
            f27281c.g("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
