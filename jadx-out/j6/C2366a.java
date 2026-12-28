package j6;

/* renamed from: j6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2366a implements d6.InterfaceC1913h {

    /* renamed from: a, reason: collision with root package name */
    private volatile android.graphics.Bitmap f26084a;

    /* renamed from: b, reason: collision with root package name */
    private volatile java.nio.ByteBuffer f26085b;

    /* renamed from: c, reason: collision with root package name */
    private volatile j6.C2367b f26086c;

    /* renamed from: d, reason: collision with root package name */
    private final int f26087d;

    /* renamed from: e, reason: collision with root package name */
    private final int f26088e;

    /* renamed from: f, reason: collision with root package name */
    private final int f26089f;

    /* renamed from: g, reason: collision with root package name */
    private final int f26090g;

    /* renamed from: h, reason: collision with root package name */
    private final android.graphics.Matrix f26091h;

    private C2366a(android.graphics.Bitmap bitmap, int i9) {
        this.f26084a = (android.graphics.Bitmap) z3.AbstractC3519k.l(bitmap);
        this.f26087d = bitmap.getWidth();
        this.f26088e = bitmap.getHeight();
        l(i9);
        this.f26089f = i9;
        this.f26090g = -1;
        this.f26091h = null;
    }

    public static j6.C2366a a(android.graphics.Bitmap bitmap, int i9) {
        long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
        j6.C2366a c2366a = new j6.C2366a(bitmap, i9);
        n(-1, 1, elapsedRealtime, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), i9);
        return c2366a;
    }

    public static j6.C2366a b(android.media.Image image, int i9) {
        return m(image, i9, null);
    }

    private static int l(int i9) {
        boolean z9 = true;
        if (i9 != 0 && i9 != 90 && i9 != 180) {
            if (i9 == 270) {
                i9 = 270;
            } else {
                z9 = false;
            }
        }
        z3.AbstractC3519k.b(z9, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i9;
    }

    private static j6.C2366a m(android.media.Image image, int i9, android.graphics.Matrix matrix) {
        android.media.Image image2;
        int i10;
        int limit;
        j6.C2366a c2366a;
        long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
        z3.AbstractC3519k.m(image, "Please provide a valid image");
        l(i9);
        boolean z9 = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z9 = false;
        }
        z3.AbstractC3519k.b(z9, "Only JPEG and YUV_420_888 are supported now");
        android.media.Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            limit = image.getPlanes()[0].getBuffer().limit();
            image2 = image;
            i10 = i9;
            c2366a = new j6.C2366a(k6.C2678d.d().b(image, i9), 0);
        } else {
            for (android.media.Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            image2 = image;
            i10 = i9;
            j6.C2366a c2366a2 = new j6.C2366a(image2, image.getWidth(), image.getHeight(), i10, matrix);
            limit = (image2.getPlanes()[0].getBuffer().limit() * 3) / 2;
            c2366a = c2366a2;
        }
        n(image2.getFormat(), 5, elapsedRealtime, image2.getHeight(), image2.getWidth(), limit, i10);
        return c2366a;
    }

    private static void n(int i9, int i10, long j9, int i11, int i12, int i13, int i14) {
        l4.I5.a(l4.G5.b("vision-common"), i9, i10, j9, i11, i12, i13, i14);
    }

    public android.graphics.Bitmap c() {
        return this.f26084a;
    }

    public java.nio.ByteBuffer d() {
        return this.f26085b;
    }

    public android.graphics.Matrix e() {
        return this.f26091h;
    }

    public int f() {
        return this.f26090g;
    }

    public int g() {
        return this.f26088e;
    }

    public android.media.Image h() {
        if (this.f26086c == null) {
            return null;
        }
        return this.f26086c.a();
    }

    public android.media.Image.Plane[] i() {
        if (this.f26086c == null) {
            return null;
        }
        return this.f26086c.b();
    }

    public int j() {
        return this.f26089f;
    }

    public int k() {
        return this.f26087d;
    }

    private C2366a(android.media.Image image, int i9, int i10, int i11, android.graphics.Matrix matrix) {
        z3.AbstractC3519k.l(image);
        this.f26086c = new j6.C2367b(image);
        this.f26087d = i9;
        this.f26088e = i10;
        l(i11);
        this.f26089f = i11;
        this.f26090g = 35;
        this.f26091h = matrix;
    }
}
