package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.FF.voiceengine.FFVoiceConst;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g extends RecyclerView.x {

    /* renamed from: k, reason: collision with root package name */
    protected PointF f8149k;

    /* renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f8150l;

    /* renamed from: n, reason: collision with root package name */
    private float f8152n;

    /* renamed from: i, reason: collision with root package name */
    protected final LinearInterpolator f8147i = new LinearInterpolator();

    /* renamed from: j, reason: collision with root package name */
    protected final DecelerateInterpolator f8148j = new DecelerateInterpolator();

    /* renamed from: m, reason: collision with root package name */
    private boolean f8151m = false;

    /* renamed from: o, reason: collision with root package name */
    protected int f8153o = 0;

    /* renamed from: p, reason: collision with root package name */
    protected int f8154p = 0;

    public g(Context context) {
        this.f8150l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f8151m) {
            this.f8152n = v(this.f8150l);
            this.f8151m = true;
        }
        return this.f8152n;
    }

    private int y(int i5, int i6) {
        int i7 = i5 - i6;
        if (i5 * i7 <= 0) {
            return 0;
        }
        return i7;
    }

    protected int B() {
        PointF pointF = this.f8149k;
        if (pointF == null) {
            return 0;
        }
        float f5 = pointF.y;
        if (f5 == 0.0f) {
            return 0;
        }
        return f5 > 0.0f ? 1 : -1;
    }

    protected void C(RecyclerView.x.a aVar) {
        PointF a5 = a(f());
        if (a5 == null || (a5.x == 0.0f && a5.y == 0.0f)) {
            aVar.b(f());
            r();
            return;
        }
        i(a5);
        this.f8149k = a5;
        this.f8153o = (int) (a5.x * 10000.0f);
        this.f8154p = (int) (a5.y * 10000.0f);
        aVar.d((int) (this.f8153o * 1.2f), (int) (this.f8154p * 1.2f), (int) (x(FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER) * 1.2f), this.f8147i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x
    protected void l(int i5, int i6, RecyclerView.y yVar, RecyclerView.x.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f8153o = y(this.f8153o, i5);
        int y5 = y(this.f8154p, i6);
        this.f8154p = y5;
        if (this.f8153o == 0 && y5 == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x
    protected void m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x
    protected void n() {
        this.f8154p = 0;
        this.f8153o = 0;
        this.f8149k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x
    protected void o(View view, RecyclerView.y yVar, RecyclerView.x.a aVar) {
        int t5 = t(view, z());
        int u5 = u(view, B());
        int w5 = w((int) Math.sqrt((t5 * t5) + (u5 * u5)));
        if (w5 > 0) {
            aVar.d(-t5, -u5, w5, this.f8148j);
        }
    }

    public int s(int i5, int i6, int i7, int i8, int i9) {
        if (i9 == -1) {
            return i7 - i5;
        }
        if (i9 != 0) {
            if (i9 == 1) {
                return i8 - i6;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i10 = i7 - i5;
        if (i10 > 0) {
            return i10;
        }
        int i11 = i8 - i6;
        if (i11 < 0) {
            return i11;
        }
        return 0;
    }

    public int t(View view, int i5) {
        RecyclerView.o e5 = e();
        if (e5 == null || !e5.p()) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return s(e5.V(view) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, e5.Y(view) + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, e5.i0(), e5.s0() - e5.j0(), i5);
    }

    public int u(View view, int i5) {
        RecyclerView.o e5 = e();
        if (e5 == null || !e5.q()) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return s(e5.Z(view) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, e5.T(view) + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin, e5.k0(), e5.b0() - e5.h0(), i5);
    }

    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected int w(int i5) {
        return (int) Math.ceil(x(i5) / 0.3356d);
    }

    protected int x(int i5) {
        return (int) Math.ceil(Math.abs(i5) * A());
    }

    protected int z() {
        PointF pointF = this.f8149k;
        if (pointF == null) {
            return 0;
        }
        float f5 = pointF.x;
        if (f5 == 0.0f) {
            return 0;
        }
        return f5 > 0.0f ? 1 : -1;
    }
}
