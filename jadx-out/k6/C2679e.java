package k6;

/* renamed from: k6.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2679e {

    /* renamed from: a, reason: collision with root package name */
    private static final z3.C3513e f27285a = new z3.C3513e("MLKitImageUtils", "");

    /* renamed from: b, reason: collision with root package name */
    private static final k6.C2679e f27286b = new k6.C2679e();

    private C2679e() {
    }

    public static k6.C2679e b() {
        return f27286b;
    }

    public P3.a a(j6.C2366a c2366a) {
        int f9 = c2366a.f();
        if (f9 == -1) {
            return P3.b.M1((android.graphics.Bitmap) z3.AbstractC3519k.l(c2366a.c()));
        }
        if (f9 != 17) {
            if (f9 == 35) {
                return P3.b.M1(c2366a.h());
            }
            if (f9 != 842094169) {
                throw new Z5.a("Unsupported image format: " + c2366a.f(), 3);
            }
        }
        return P3.b.M1((java.nio.ByteBuffer) z3.AbstractC3519k.l(c2366a.d()));
    }

    public int c(j6.C2366a c2366a) {
        if (c2366a.f() == -1) {
            return ((android.graphics.Bitmap) z3.AbstractC3519k.l(c2366a.c())).getAllocationByteCount();
        }
        if (c2366a.f() == 17 || c2366a.f() == 842094169) {
            return ((java.nio.ByteBuffer) z3.AbstractC3519k.l(c2366a.d())).limit();
        }
        if (c2366a.f() != 35) {
            return 0;
        }
        return (((android.media.Image.Plane[]) z3.AbstractC3519k.l(c2366a.i()))[0].getBuffer().limit() * 3) / 2;
    }
}
