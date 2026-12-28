package E4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    /* renamed from: f, reason: collision with root package name */
    private static final int f612f = (int) java.lang.Math.round(5.1000000000000005d);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f613a;

    /* renamed from: b, reason: collision with root package name */
    private final int f614b;

    /* renamed from: c, reason: collision with root package name */
    private final int f615c;

    /* renamed from: d, reason: collision with root package name */
    private final int f616d;

    /* renamed from: e, reason: collision with root package name */
    private final float f617e;

    public a(android.content.Context context) {
        this(J4.b.b(context, w4.AbstractC3365a.f31231p, false), C4.a.b(context, w4.AbstractC3365a.f31230o, 0), C4.a.b(context, w4.AbstractC3365a.f31229n, 0), C4.a.b(context, w4.AbstractC3365a.f31227l, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i9) {
        return M.a.k(i9, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) == this.f616d;
    }

    public float a(float f9) {
        if (this.f617e <= 0.0f || f9 <= 0.0f) {
            return 0.0f;
        }
        return java.lang.Math.min(((((float) java.lang.Math.log1p(f9 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i9, float f9) {
        int i10;
        float a9 = a(f9);
        int alpha = android.graphics.Color.alpha(i9);
        int k9 = C4.a.k(M.a.k(i9, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE), this.f614b, a9);
        if (a9 > 0.0f && (i10 = this.f615c) != 0) {
            k9 = C4.a.j(k9, M.a.k(i10, f612f));
        }
        return M.a.k(k9, alpha);
    }

    public int c(int i9, float f9) {
        return (this.f613a && e(i9)) ? b(i9, f9) : i9;
    }

    public boolean d() {
        return this.f613a;
    }

    public a(boolean z9, int i9, int i10, int i11, float f9) {
        this.f613a = z9;
        this.f614b = i9;
        this.f615c = i10;
        this.f616d = i11;
        this.f617e = f9;
    }
}
