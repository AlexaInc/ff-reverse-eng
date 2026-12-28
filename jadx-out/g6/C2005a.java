package g6;

/* renamed from: g6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C2005a {

    /* renamed from: a, reason: collision with root package name */
    private final h6.InterfaceC2084a f24214a;

    /* renamed from: b, reason: collision with root package name */
    private final android.graphics.Rect f24215b;

    /* renamed from: c, reason: collision with root package name */
    private final android.graphics.Point[] f24216c;

    public C2005a(h6.InterfaceC2084a interfaceC2084a, android.graphics.Matrix matrix) {
        this.f24214a = (h6.InterfaceC2084a) z3.AbstractC3519k.l(interfaceC2084a);
        android.graphics.Rect a9 = interfaceC2084a.a();
        if (a9 != null && matrix != null) {
            k6.AbstractC2676b.c(a9, matrix);
        }
        this.f24215b = a9;
        android.graphics.Point[] c9 = interfaceC2084a.c();
        if (c9 != null && matrix != null) {
            k6.AbstractC2676b.b(c9, matrix);
        }
        this.f24216c = c9;
    }

    public android.graphics.Point[] a() {
        return this.f24216c;
    }

    public int b() {
        int d9 = this.f24214a.d();
        if (d9 > 4096 || d9 == 0) {
            return -1;
        }
        return d9;
    }

    public java.lang.String c() {
        return this.f24214a.b();
    }

    public int d() {
        return this.f24214a.getValueType();
    }
}
