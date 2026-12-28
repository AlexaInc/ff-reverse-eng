package l4;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import z3.C2543h;

/* renamed from: l4.x5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2151x5 {

    /* renamed from: k, reason: collision with root package name */
    private static N5 f21788k;

    /* renamed from: l, reason: collision with root package name */
    private static final P5 f21789l = P5.e("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a, reason: collision with root package name */
    private final String f21790a;

    /* renamed from: b, reason: collision with root package name */
    private final String f21791b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC2103q5 f21792c;

    /* renamed from: d, reason: collision with root package name */
    private final d6.m f21793d;

    /* renamed from: e, reason: collision with root package name */
    private final Task f21794e;

    /* renamed from: f, reason: collision with root package name */
    private final Task f21795f;

    /* renamed from: g, reason: collision with root package name */
    private final String f21796g;

    /* renamed from: h, reason: collision with root package name */
    private final int f21797h;

    /* renamed from: i, reason: collision with root package name */
    private final Map f21798i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private final Map f21799j = new HashMap();

    public C2151x5(Context context, final d6.m mVar, InterfaceC2103q5 interfaceC2103q5, String str) {
        this.f21790a = context.getPackageName();
        this.f21791b = d6.c.a(context);
        this.f21793d = mVar;
        this.f21792c = interfaceC2103q5;
        K5.a();
        this.f21796g = str;
        this.f21794e = d6.g.a().b(new Callable() { // from class: l4.u5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2151x5.this.a();
            }
        });
        d6.g a5 = d6.g.a();
        mVar.getClass();
        this.f21795f = a5.b(new Callable() { // from class: l4.v5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mVar.a();
            }
        });
        P5 p5 = f21789l;
        this.f21797h = p5.containsKey(str) ? DynamiteModule.b(context, (String) p5.get(str)) : -1;
    }

    private static synchronized N5 d() {
        synchronized (C2151x5.class) {
            try {
                N5 n5 = f21788k;
                if (n5 != null) {
                    return n5;
                }
                R.i a5 = R.e.a(Resources.getSystem().getConfiguration());
                C2082n5 c2082n5 = new C2082n5();
                for (int i5 = 0; i5 < a5.g(); i5++) {
                    c2082n5.c(d6.c.b(a5.d(i5)));
                }
                N5 d5 = c2082n5.d();
                f21788k = d5;
                return d5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ String a() {
        return C2543h.a().b(this.f21796g);
    }

    final /* synthetic */ void b(InterfaceC2096p5 interfaceC2096p5, F3 f32, String str) {
        interfaceC2096p5.b(f32);
        String a5 = interfaceC2096p5.a();
        K4 k42 = new K4();
        k42.b(this.f21790a);
        k42.c(this.f21791b);
        k42.h(d());
        k42.g(Boolean.TRUE);
        k42.l(a5);
        k42.j(str);
        k42.i(this.f21795f.isSuccessful() ? (String) this.f21795f.getResult() : this.f21793d.a());
        k42.d(10);
        k42.k(Integer.valueOf(this.f21797h));
        interfaceC2096p5.c(k42);
        this.f21792c.a(interfaceC2096p5);
    }

    public final void c(H5 h5, final F3 f32) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f21798i.get(f32) != null && elapsedRealtime - ((Long) this.f21798i.get(f32)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.f21798i.put(f32, Long.valueOf(elapsedRealtime));
        int i5 = h5.f21037a;
        int i6 = h5.f21038b;
        int i7 = h5.f21039c;
        int i8 = h5.f21040d;
        int i9 = h5.f21041e;
        long j5 = h5.f21042f;
        int i10 = h5.f21043g;
        C2149x3 c2149x3 = new C2149x3();
        c2149x3.d(i5 != -1 ? i5 != 35 ? i5 != 842094169 ? i5 != 16 ? i5 != 17 ? EnumC2114s3.UNKNOWN_FORMAT : EnumC2114s3.NV21 : EnumC2114s3.NV16 : EnumC2114s3.YV12 : EnumC2114s3.YUV_420_888 : EnumC2114s3.BITMAP);
        c2149x3.f(i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? EnumC2156y3.ANDROID_MEDIA_IMAGE : EnumC2156y3.FILEPATH : EnumC2156y3.BYTEBUFFER : EnumC2156y3.BYTEARRAY : EnumC2156y3.BITMAP);
        c2149x3.c(Integer.valueOf(i7));
        c2149x3.e(Integer.valueOf(i8));
        c2149x3.g(Integer.valueOf(i9));
        c2149x3.b(Long.valueOf(j5));
        c2149x3.h(Integer.valueOf(i10));
        A3 j6 = c2149x3.j();
        G3 g32 = new G3();
        g32.d(j6);
        final InterfaceC2096p5 e5 = y5.e(g32);
        final String b5 = this.f21794e.isSuccessful() ? (String) this.f21794e.getResult() : C2543h.a().b(this.f21796g);
        d6.g.d().execute(new Runnable() { // from class: l4.w5
            @Override // java.lang.Runnable
            public final void run() {
                C2151x5.this.b(e5, f32, b5);
            }
        });
    }
}
