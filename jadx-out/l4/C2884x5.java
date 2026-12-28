package l4;

/* renamed from: l4.x5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2884x5 {

    /* renamed from: k, reason: collision with root package name */
    private static l4.N5 f28603k;

    /* renamed from: l, reason: collision with root package name */
    private static final l4.P5 f28604l = l4.P5.e("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f28605a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f28606b;

    /* renamed from: c, reason: collision with root package name */
    private final l4.InterfaceC2836q5 f28607c;

    /* renamed from: d, reason: collision with root package name */
    private final d6.m f28608d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.tasks.Task f28609e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.tasks.Task f28610f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f28611g;

    /* renamed from: h, reason: collision with root package name */
    private final int f28612h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.Map f28613i = new java.util.HashMap();

    /* renamed from: j, reason: collision with root package name */
    private final java.util.Map f28614j = new java.util.HashMap();

    public C2884x5(android.content.Context context, final d6.m mVar, l4.InterfaceC2836q5 interfaceC2836q5, java.lang.String str) {
        this.f28605a = context.getPackageName();
        this.f28606b = d6.AbstractC1908c.a(context);
        this.f28608d = mVar;
        this.f28607c = interfaceC2836q5;
        l4.K5.a();
        this.f28611g = str;
        this.f28609e = d6.C1912g.a().b(new java.util.concurrent.Callable() { // from class: l4.u5
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return l4.C2884x5.this.a();
            }
        });
        d6.C1912g a9 = d6.C1912g.a();
        mVar.getClass();
        this.f28610f = a9.b(new java.util.concurrent.Callable() { // from class: l4.v5
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return d6.m.this.a();
            }
        });
        l4.P5 p52 = f28604l;
        this.f28612h = p52.containsKey(str) ? com.google.android.gms.dynamite.DynamiteModule.b(context, (java.lang.String) p52.get(str)) : -1;
    }

    private static synchronized l4.N5 d() {
        synchronized (l4.C2884x5.class) {
            try {
                l4.N5 n52 = f28603k;
                if (n52 != null) {
                    return n52;
                }
                R.i a9 = R.e.a(android.content.res.Resources.getSystem().getConfiguration());
                l4.C2815n5 c2815n5 = new l4.C2815n5();
                for (int i9 = 0; i9 < a9.g(); i9++) {
                    c2815n5.c(d6.AbstractC1908c.b(a9.d(i9)));
                }
                l4.N5 d9 = c2815n5.d();
                f28603k = d9;
                return d9;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ java.lang.String a() {
        return z3.C3516h.a().b(this.f28611g);
    }

    final /* synthetic */ void b(l4.InterfaceC2829p5 interfaceC2829p5, l4.F3 f32, java.lang.String str) {
        interfaceC2829p5.b(f32);
        java.lang.String a9 = interfaceC2829p5.a();
        l4.K4 k42 = new l4.K4();
        k42.b(this.f28605a);
        k42.c(this.f28606b);
        k42.h(d());
        k42.g(java.lang.Boolean.TRUE);
        k42.l(a9);
        k42.j(str);
        k42.i(this.f28610f.isSuccessful() ? (java.lang.String) this.f28610f.getResult() : this.f28608d.a());
        k42.d(10);
        k42.k(java.lang.Integer.valueOf(this.f28612h));
        interfaceC2829p5.c(k42);
        this.f28607c.a(interfaceC2829p5);
    }

    public final void c(l4.H5 h52, final l4.F3 f32) {
        long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (this.f28613i.get(f32) != null && elapsedRealtime - ((java.lang.Long) this.f28613i.get(f32)).longValue() <= java.util.concurrent.TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.f28613i.put(f32, java.lang.Long.valueOf(elapsedRealtime));
        int i9 = h52.f27852a;
        int i10 = h52.f27853b;
        int i11 = h52.f27854c;
        int i12 = h52.f27855d;
        int i13 = h52.f27856e;
        long j9 = h52.f27857f;
        int i14 = h52.f27858g;
        l4.C2882x3 c2882x3 = new l4.C2882x3();
        c2882x3.d(i9 != -1 ? i9 != 35 ? i9 != 842094169 ? i9 != 16 ? i9 != 17 ? l4.EnumC2847s3.UNKNOWN_FORMAT : l4.EnumC2847s3.NV21 : l4.EnumC2847s3.NV16 : l4.EnumC2847s3.YV12 : l4.EnumC2847s3.YUV_420_888 : l4.EnumC2847s3.BITMAP);
        c2882x3.f(i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? l4.EnumC2889y3.ANDROID_MEDIA_IMAGE : l4.EnumC2889y3.FILEPATH : l4.EnumC2889y3.BYTEBUFFER : l4.EnumC2889y3.BYTEARRAY : l4.EnumC2889y3.BITMAP);
        c2882x3.c(java.lang.Integer.valueOf(i11));
        c2882x3.e(java.lang.Integer.valueOf(i12));
        c2882x3.g(java.lang.Integer.valueOf(i13));
        c2882x3.b(java.lang.Long.valueOf(j9));
        c2882x3.h(java.lang.Integer.valueOf(i14));
        l4.A3 j10 = c2882x3.j();
        l4.G3 g32 = new l4.G3();
        g32.d(j10);
        final l4.InterfaceC2829p5 e9 = l4.y5.e(g32);
        final java.lang.String b9 = this.f28609e.isSuccessful() ? (java.lang.String) this.f28609e.getResult() : z3.C3516h.a().b(this.f28611g);
        d6.C1912g.d().execute(new java.lang.Runnable() { // from class: l4.w5
            @Override // java.lang.Runnable
            public final void run() {
                l4.C2884x5.this.b(e9, f32, b9);
            }
        });
    }
}
