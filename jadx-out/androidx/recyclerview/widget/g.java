package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class g extends androidx.recyclerview.widget.RecyclerView.x {

    /* renamed from: k, reason: collision with root package name */
    protected android.graphics.PointF f11115k;

    /* renamed from: l, reason: collision with root package name */
    private final android.util.DisplayMetrics f11116l;

    /* renamed from: n, reason: collision with root package name */
    private float f11118n;

    /* renamed from: i, reason: collision with root package name */
    protected final android.view.animation.LinearInterpolator f11113i = new android.view.animation.LinearInterpolator();

    /* renamed from: j, reason: collision with root package name */
    protected final android.view.animation.DecelerateInterpolator f11114j = new android.view.animation.DecelerateInterpolator();

    /* renamed from: m, reason: collision with root package name */
    private boolean f11117m = false;

    /* renamed from: o, reason: collision with root package name */
    protected int f11119o = 0;

    /* renamed from: p, reason: collision with root package name */
    protected int f11120p = 0;

    public g(android.content.Context context) {
        this.f11116l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f11117m) {
            this.f11118n = v(this.f11116l);
            this.f11117m = true;
        }
        return this.f11118n;
    }

    private int y(int i9, int i10) {
        int i11 = i9 - i10;
        if (i9 * i11 <= 0) {
            return 0;
        }
        return i11;
    }

    protected int B() {
        android.graphics.PointF pointF = this.f11115k;
        if (pointF == null) {
            return 0;
        }
        float f9 = pointF.y;
        if (f9 == 0.0f) {
            return 0;
        }
        return f9 > 0.0f ? 1 : -1;
    }

    protected void C(androidx.recyclerview.widget.RecyclerView.x.a aVar) {
        android.graphics.PointF a9 = a(f());
        if (a9 == null || (a9.x == 0.0f && a9.y == 0.0f)) {
            aVar.b(f());
            r();
            return;
        }
        i(a9);
        this.f11115k = a9;
        this.f11119o = (int) (a9.x * 10000.0f);
        this.f11120p = (int) (a9.y * 10000.0f);
        aVar.d((int) (this.f11119o * 1.2f), (int) (this.f11120p * 1.2f), (int) (x(com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER) * 1.2f), this.f11113i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x
    protected void l(int i9, int i10, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.RecyclerView.x.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f11119o = y(this.f11119o, i9);
        int y9 = y(this.f11120p, i10);
        this.f11120p = y9;
        if (this.f11119o == 0 && y9 == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x
    protected void m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x
    protected void n() {
        this.f11120p = 0;
        this.f11119o = 0;
        this.f11115k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x
    protected void o(android.view.View view, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.RecyclerView.x.a aVar) {
        int t9 = t(view, z());
        int u9 = u(view, B());
        int w9 = w((int) java.lang.Math.sqrt((t9 * t9) + (u9 * u9)));
        if (w9 > 0) {
            aVar.d(-t9, -u9, w9, this.f11114j);
        }
    }

    public int s(int i9, int i10, int i11, int i12, int i13) {
        if (i13 == -1) {
            return i11 - i9;
        }
        if (i13 != 0) {
            if (i13 == 1) {
                return i12 - i10;
            }
            throw new java.lang.IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i14 = i11 - i9;
        if (i14 > 0) {
            return i14;
        }
        int i15 = i12 - i10;
        if (i15 < 0) {
            return i15;
        }
        return 0;
    }

    public int t(android.view.View view, int i9) {
        androidx.recyclerview.widget.RecyclerView.o e9 = e();
        if (e9 == null || !e9.p()) {
            return 0;
        }
        androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
        return s(e9.V(view) - ((android.view.ViewGroup.MarginLayoutParams) pVar).leftMargin, e9.Y(view) + ((android.view.ViewGroup.MarginLayoutParams) pVar).rightMargin, e9.i0(), e9.s0() - e9.j0(), i9);
    }

    public int u(android.view.View view, int i9) {
        androidx.recyclerview.widget.RecyclerView.o e9 = e();
        if (e9 == null || !e9.q()) {
            return 0;
        }
        androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
        return s(e9.Z(view) - ((android.view.ViewGroup.MarginLayoutParams) pVar).topMargin, e9.T(view) + ((android.view.ViewGroup.MarginLayoutParams) pVar).bottomMargin, e9.k0(), e9.b0() - e9.h0(), i9);
    }

    protected float v(android.util.DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected int w(int i9) {
        return (int) java.lang.Math.ceil(x(i9) / 0.3356d);
    }

    protected int x(int i9) {
        return (int) java.lang.Math.ceil(java.lang.Math.abs(i9) * A());
    }

    protected int z() {
        android.graphics.PointF pointF = this.f11115k;
        if (pointF == null) {
            return 0;
        }
        float f9 = pointF.x;
        if (f9 == 0.0f) {
            return 0;
        }
        return f9 > 0.0f ? 1 : -1;
    }
}
