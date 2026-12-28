package androidx.recyclerview.widget;

import W.X;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.appff.haptic.base.Utils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class d extends RecyclerView.n implements RecyclerView.r {

    /* renamed from: D, reason: collision with root package name */
    private static final int[] f8087D = {R.attr.state_pressed};

    /* renamed from: E, reason: collision with root package name */
    private static final int[] f8088E = new int[0];

    /* renamed from: A, reason: collision with root package name */
    int f8089A;

    /* renamed from: B, reason: collision with root package name */
    private final Runnable f8090B;

    /* renamed from: C, reason: collision with root package name */
    private final RecyclerView.s f8091C;

    /* renamed from: a, reason: collision with root package name */
    private final int f8092a;

    /* renamed from: b, reason: collision with root package name */
    private final int f8093b;

    /* renamed from: c, reason: collision with root package name */
    final StateListDrawable f8094c;

    /* renamed from: d, reason: collision with root package name */
    final Drawable f8095d;

    /* renamed from: e, reason: collision with root package name */
    private final int f8096e;

    /* renamed from: f, reason: collision with root package name */
    private final int f8097f;

    /* renamed from: g, reason: collision with root package name */
    private final StateListDrawable f8098g;

    /* renamed from: h, reason: collision with root package name */
    private final Drawable f8099h;

    /* renamed from: i, reason: collision with root package name */
    private final int f8100i;

    /* renamed from: j, reason: collision with root package name */
    private final int f8101j;

    /* renamed from: k, reason: collision with root package name */
    int f8102k;

    /* renamed from: l, reason: collision with root package name */
    int f8103l;

    /* renamed from: m, reason: collision with root package name */
    float f8104m;

    /* renamed from: n, reason: collision with root package name */
    int f8105n;

    /* renamed from: o, reason: collision with root package name */
    int f8106o;

    /* renamed from: p, reason: collision with root package name */
    float f8107p;

    /* renamed from: s, reason: collision with root package name */
    private RecyclerView f8110s;

    /* renamed from: z, reason: collision with root package name */
    final ValueAnimator f8117z;

    /* renamed from: q, reason: collision with root package name */
    private int f8108q = 0;

    /* renamed from: r, reason: collision with root package name */
    private int f8109r = 0;

    /* renamed from: t, reason: collision with root package name */
    private boolean f8111t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f8112u = false;

    /* renamed from: v, reason: collision with root package name */
    private int f8113v = 0;

    /* renamed from: w, reason: collision with root package name */
    private int f8114w = 0;

    /* renamed from: x, reason: collision with root package name */
    private final int[] f8115x = new int[2];

    /* renamed from: y, reason: collision with root package name */
    private final int[] f8116y = new int[2];

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.q(500);
        }
    }

    class b extends RecyclerView.s {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void b(RecyclerView recyclerView, int i5, int i6) {
            d.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    private class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private boolean f8120a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f8120a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f8120a) {
                this.f8120a = false;
                return;
            }
            if (((Float) d.this.f8117z.getAnimatedValue()).floatValue() == 0.0f) {
                d dVar = d.this;
                dVar.f8089A = 0;
                dVar.y(0);
            } else {
                d dVar2 = d.this;
                dVar2.f8089A = 2;
                dVar2.v();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$d, reason: collision with other inner class name */
    private class C0117d implements ValueAnimator.AnimatorUpdateListener {
        C0117d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            d.this.f8094c.setAlpha(floatValue);
            d.this.f8095d.setAlpha(floatValue);
            d.this.v();
        }
    }

    d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i5, int i6, int i7) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f8117z = ofFloat;
        this.f8089A = 0;
        this.f8090B = new a();
        this.f8091C = new b();
        this.f8094c = stateListDrawable;
        this.f8095d = drawable;
        this.f8098g = stateListDrawable2;
        this.f8099h = drawable2;
        this.f8096e = Math.max(i5, stateListDrawable.getIntrinsicWidth());
        this.f8097f = Math.max(i5, drawable.getIntrinsicWidth());
        this.f8100i = Math.max(i5, stateListDrawable2.getIntrinsicWidth());
        this.f8101j = Math.max(i5, drawable2.getIntrinsicWidth());
        this.f8092a = i6;
        this.f8093b = i7;
        stateListDrawable.setAlpha(Utils.MAX_STRENGTH_VALUE);
        drawable.setAlpha(Utils.MAX_STRENGTH_VALUE);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new C0117d());
        j(recyclerView);
    }

    private void C(float f5) {
        int[] p5 = p();
        float max = Math.max(p5[0], Math.min(p5[1], f5));
        if (Math.abs(this.f8103l - max) < 2.0f) {
            return;
        }
        int x5 = x(this.f8104m, max, p5, this.f8110s.computeVerticalScrollRange(), this.f8110s.computeVerticalScrollOffset(), this.f8109r);
        if (x5 != 0) {
            this.f8110s.scrollBy(0, x5);
        }
        this.f8104m = max;
    }

    private void k() {
        this.f8110s.removeCallbacks(this.f8090B);
    }

    private void l() {
        this.f8110s.V0(this);
        this.f8110s.W0(this);
        this.f8110s.X0(this.f8091C);
        k();
    }

    private void m(Canvas canvas) {
        int i5 = this.f8109r;
        int i6 = this.f8100i;
        int i7 = this.f8106o;
        int i8 = this.f8105n;
        this.f8098g.setBounds(0, 0, i8, i6);
        this.f8099h.setBounds(0, 0, this.f8108q, this.f8101j);
        canvas.translate(0.0f, i5 - i6);
        this.f8099h.draw(canvas);
        canvas.translate(i7 - (i8 / 2), 0.0f);
        this.f8098g.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    private void n(Canvas canvas) {
        int i5 = this.f8108q;
        int i6 = this.f8096e;
        int i7 = i5 - i6;
        int i8 = this.f8103l;
        int i9 = this.f8102k;
        int i10 = i8 - (i9 / 2);
        this.f8094c.setBounds(0, 0, i6, i9);
        this.f8095d.setBounds(0, 0, this.f8097f, this.f8109r);
        if (!s()) {
            canvas.translate(i7, 0.0f);
            this.f8095d.draw(canvas);
            canvas.translate(0.0f, i10);
            this.f8094c.draw(canvas);
            canvas.translate(-i7, -i10);
            return;
        }
        this.f8095d.draw(canvas);
        canvas.translate(this.f8096e, i10);
        canvas.scale(-1.0f, 1.0f);
        this.f8094c.draw(canvas);
        canvas.scale(1.0f, 1.0f);
        canvas.translate(-this.f8096e, -i10);
    }

    private int[] o() {
        int[] iArr = this.f8116y;
        int i5 = this.f8093b;
        iArr[0] = i5;
        iArr[1] = this.f8108q - i5;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f8115x;
        int i5 = this.f8093b;
        iArr[0] = i5;
        iArr[1] = this.f8109r - i5;
        return iArr;
    }

    private void r(float f5) {
        int[] o5 = o();
        float max = Math.max(o5[0], Math.min(o5[1], f5));
        if (Math.abs(this.f8106o - max) < 2.0f) {
            return;
        }
        int x5 = x(this.f8107p, max, o5, this.f8110s.computeHorizontalScrollRange(), this.f8110s.computeHorizontalScrollOffset(), this.f8108q);
        if (x5 != 0) {
            this.f8110s.scrollBy(x5, 0);
        }
        this.f8107p = max;
    }

    private boolean s() {
        return X.C(this.f8110s) == 1;
    }

    private void w(int i5) {
        k();
        this.f8110s.postDelayed(this.f8090B, i5);
    }

    private int x(float f5, float f6, int[] iArr, int i5, int i6, int i7) {
        int i8 = iArr[1] - iArr[0];
        if (i8 == 0) {
            return 0;
        }
        int i9 = i5 - i7;
        int i10 = (int) (((f6 - f5) / i8) * i9);
        int i11 = i6 + i10;
        if (i11 >= i9 || i11 < 0) {
            return 0;
        }
        return i10;
    }

    private void z() {
        this.f8110s.h(this);
        this.f8110s.j(this);
        this.f8110s.k(this.f8091C);
    }

    public void A() {
        int i5 = this.f8089A;
        if (i5 != 0) {
            if (i5 != 3) {
                return;
            } else {
                this.f8117z.cancel();
            }
        }
        this.f8089A = 1;
        ValueAnimator valueAnimator = this.f8117z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f8117z.setDuration(500L);
        this.f8117z.setStartDelay(0L);
        this.f8117z.start();
    }

    void B(int i5, int i6) {
        int computeVerticalScrollRange = this.f8110s.computeVerticalScrollRange();
        int i7 = this.f8109r;
        this.f8111t = computeVerticalScrollRange - i7 > 0 && i7 >= this.f8092a;
        int computeHorizontalScrollRange = this.f8110s.computeHorizontalScrollRange();
        int i8 = this.f8108q;
        boolean z5 = computeHorizontalScrollRange - i8 > 0 && i8 >= this.f8092a;
        this.f8112u = z5;
        boolean z6 = this.f8111t;
        if (!z6 && !z5) {
            if (this.f8113v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z6) {
            float f5 = i7;
            this.f8103l = (int) ((f5 * (i6 + (f5 / 2.0f))) / computeVerticalScrollRange);
            this.f8102k = Math.min(i7, (i7 * i7) / computeVerticalScrollRange);
        }
        if (this.f8112u) {
            float f6 = i8;
            this.f8106o = (int) ((f6 * (i5 + (f6 / 2.0f))) / computeHorizontalScrollRange);
            this.f8105n = Math.min(i8, (i8 * i8) / computeHorizontalScrollRange);
        }
        int i9 = this.f8113v;
        if (i9 == 0 || i9 == 1) {
            y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f8113v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean u5 = u(motionEvent.getX(), motionEvent.getY());
            boolean t5 = t(motionEvent.getX(), motionEvent.getY());
            if (u5 || t5) {
                if (t5) {
                    this.f8114w = 1;
                    this.f8107p = (int) motionEvent.getX();
                } else if (u5) {
                    this.f8114w = 2;
                    this.f8104m = (int) motionEvent.getY();
                }
                y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f8113v == 2) {
            this.f8104m = 0.0f;
            this.f8107p = 0.0f;
            y(1);
            this.f8114w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f8113v == 2) {
            A();
            if (this.f8114w == 1) {
                r(motionEvent.getX());
            }
            if (this.f8114w == 2) {
                C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i5 = this.f8113v;
        if (i5 != 1) {
            return i5 == 2;
        }
        boolean u5 = u(motionEvent.getX(), motionEvent.getY());
        boolean t5 = t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!u5 && !t5)) {
            return false;
        }
        if (t5) {
            this.f8114w = 1;
            this.f8107p = (int) motionEvent.getX();
        } else if (u5) {
            this.f8114w = 2;
            this.f8104m = (int) motionEvent.getY();
        }
        y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void c(boolean z5) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
        if (this.f8108q != this.f8110s.getWidth() || this.f8109r != this.f8110s.getHeight()) {
            this.f8108q = this.f8110s.getWidth();
            this.f8109r = this.f8110s.getHeight();
            y(0);
        } else if (this.f8089A != 0) {
            if (this.f8111t) {
                n(canvas);
            }
            if (this.f8112u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f8110s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            l();
        }
        this.f8110s = recyclerView;
        if (recyclerView != null) {
            z();
        }
    }

    void q(int i5) {
        int i6 = this.f8089A;
        if (i6 == 1) {
            this.f8117z.cancel();
        } else if (i6 != 2) {
            return;
        }
        this.f8089A = 3;
        ValueAnimator valueAnimator = this.f8117z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f8117z.setDuration(i5);
        this.f8117z.start();
    }

    boolean t(float f5, float f6) {
        if (f6 < this.f8109r - this.f8100i) {
            return false;
        }
        int i5 = this.f8106o;
        int i6 = this.f8105n;
        return f5 >= ((float) (i5 - (i6 / 2))) && f5 <= ((float) (i5 + (i6 / 2)));
    }

    boolean u(float f5, float f6) {
        if (s()) {
            if (f5 > this.f8096e / 2) {
                return false;
            }
        } else if (f5 < this.f8108q - this.f8096e) {
            return false;
        }
        int i5 = this.f8103l;
        int i6 = this.f8102k;
        return f6 >= ((float) (i5 - (i6 / 2))) && f6 <= ((float) (i5 + (i6 / 2)));
    }

    void v() {
        this.f8110s.invalidate();
    }

    void y(int i5) {
        if (i5 == 2 && this.f8113v != 2) {
            this.f8094c.setState(f8087D);
            k();
        }
        if (i5 == 0) {
            v();
        } else {
            A();
        }
        if (this.f8113v == 2 && i5 != 2) {
            this.f8094c.setState(f8088E);
            w(1200);
        } else if (i5 == 1) {
            w(1500);
        }
        this.f8113v = i5;
    }
}
