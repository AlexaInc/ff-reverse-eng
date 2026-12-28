package com.google.android.material.timepicker;

import W.X;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.internal.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w4.AbstractC2443a;
import w4.AbstractC2445c;
import w4.i;
import w4.j;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class ClockHandView extends View {

    /* renamed from: W0, reason: collision with root package name */
    private boolean f18077W0;

    /* renamed from: X0, reason: collision with root package name */
    private double f18078X0;

    /* renamed from: Y0, reason: collision with root package name */
    private int f18079Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private int f18080Z0;

    /* renamed from: a, reason: collision with root package name */
    private final int f18081a;

    /* renamed from: b, reason: collision with root package name */
    private final TimeInterpolator f18082b;

    /* renamed from: c, reason: collision with root package name */
    private final ValueAnimator f18083c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f18084d;

    /* renamed from: e, reason: collision with root package name */
    private float f18085e;

    /* renamed from: f, reason: collision with root package name */
    private float f18086f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f18087g;

    /* renamed from: h, reason: collision with root package name */
    private final int f18088h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f18089i;

    /* renamed from: j, reason: collision with root package name */
    private final List f18090j;

    /* renamed from: k, reason: collision with root package name */
    private final int f18091k;

    /* renamed from: l, reason: collision with root package name */
    private final float f18092l;

    /* renamed from: v, reason: collision with root package name */
    private final Paint f18093v;

    /* renamed from: w, reason: collision with root package name */
    private final RectF f18094w;

    /* renamed from: x, reason: collision with root package name */
    private final int f18095x;

    /* renamed from: y, reason: collision with root package name */
    private float f18096y;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface b {
        void a(float f5, boolean z5);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23327x);
    }

    public static /* synthetic */ void a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.o(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f5, float f6) {
        this.f18080Z0 = G4.a.a((float) (getWidth() / 2), (float) (getHeight() / 2), f5, f6) > ((float) h(2)) + v.c(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f5 = width;
        float h5 = h(this.f18080Z0);
        float cos = (((float) Math.cos(this.f18078X0)) * h5) + f5;
        float f6 = height;
        float sin = (h5 * ((float) Math.sin(this.f18078X0))) + f6;
        this.f18093v.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f18091k, this.f18093v);
        double sin2 = Math.sin(this.f18078X0);
        double cos2 = Math.cos(this.f18078X0);
        this.f18093v.setStrokeWidth(this.f18095x);
        canvas.drawLine(f5, f6, width + ((int) (cos2 * r2)), height + ((int) (r2 * sin2)), this.f18093v);
        canvas.drawCircle(f5, f6, this.f18092l, this.f18093v);
    }

    private int f(float f5, float f6) {
        int degrees = (int) Math.toDegrees(Math.atan2(f6 - (getHeight() / 2), f5 - (getWidth() / 2)));
        int i5 = degrees + 90;
        return i5 < 0 ? degrees + 450 : i5;
    }

    private int h(int i5) {
        return i5 == 2 ? Math.round(this.f18079Y0 * 0.66f) : this.f18079Y0;
    }

    private Pair j(float f5) {
        float g5 = g();
        if (Math.abs(g5 - f5) > 180.0f) {
            if (g5 > 180.0f && f5 < 180.0f) {
                f5 += 360.0f;
            }
            if (g5 < 180.0f && f5 > 180.0f) {
                g5 += 360.0f;
            }
        }
        return new Pair(Float.valueOf(g5), Float.valueOf(f5));
    }

    private boolean k(float f5, float f6, boolean z5, boolean z6, boolean z7) {
        float f7 = f(f5, f6);
        boolean z8 = false;
        boolean z9 = g() != f7;
        if (z6 && z9) {
            return true;
        }
        if (!z9 && !z5) {
            return false;
        }
        if (z7 && this.f18084d) {
            z8 = true;
        }
        n(f7, z8);
        return true;
    }

    private void o(float f5, boolean z5) {
        float f6 = f5 % 360.0f;
        this.f18096y = f6;
        this.f18078X0 = Math.toRadians(f6 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float h5 = h(this.f18080Z0);
        float cos = width + (((float) Math.cos(this.f18078X0)) * h5);
        float sin = height + (h5 * ((float) Math.sin(this.f18078X0)));
        RectF rectF = this.f18094w;
        int i5 = this.f18091k;
        rectF.set(cos - i5, sin - i5, cos + i5, sin + i5);
        Iterator it = this.f18090j.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(f6, z5);
        }
        invalidate();
    }

    public void b(b bVar) {
        this.f18090j.add(bVar);
    }

    public RectF e() {
        return this.f18094w;
    }

    public float g() {
        return this.f18096y;
    }

    public int i() {
        return this.f18091k;
    }

    public void l(int i5) {
        this.f18079Y0 = i5;
        invalidate();
    }

    public void m(float f5) {
        n(f5, false);
    }

    public void n(float f5, boolean z5) {
        ValueAnimator valueAnimator = this.f18083c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z5) {
            o(f5, false);
            return;
        }
        Pair j5 = j(f5);
        this.f18083c.setFloatValues(((Float) j5.first).floatValue(), ((Float) j5.second).floatValue());
        this.f18083c.setDuration(this.f18081a);
        this.f18083c.setInterpolator(this.f18082b);
        this.f18083c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.a(ClockHandView.this, valueAnimator2);
            }
        });
        this.f18083c.addListener(new a());
        this.f18083c.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        if (this.f18083c.isRunning()) {
            return;
        }
        m(g());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        boolean z7;
        int actionMasked = motionEvent.getActionMasked();
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f18085e = x5;
            this.f18086f = y5;
            this.f18087g = true;
            this.f18077W0 = false;
            z5 = false;
            z6 = true;
        } else {
            if (actionMasked == 1 || actionMasked == 2) {
                int i5 = (int) (x5 - this.f18085e);
                int i6 = (int) (y5 - this.f18086f);
                this.f18087g = (i5 * i5) + (i6 * i6) > this.f18088h;
                z5 = this.f18077W0;
                boolean z8 = actionMasked == 1;
                if (this.f18089i) {
                    c(x5, y5);
                }
                z7 = z8;
                z6 = false;
                this.f18077W0 |= k(x5, y5, z5, z6, z7);
                return true;
            }
            z5 = false;
            z6 = false;
        }
        z7 = false;
        this.f18077W0 |= k(x5, y5, z5, z6, z7);
        return true;
    }

    void p(boolean z5) {
        if (this.f18089i && !z5) {
            this.f18080Z0 = 1;
        }
        this.f18089i = z5;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f18083c = new ValueAnimator();
        this.f18090j = new ArrayList();
        Paint paint = new Paint();
        this.f18093v = paint;
        this.f18094w = new RectF();
        this.f18080Z0 = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f23732i1, i5, i.f23525r);
        this.f18081a = H4.d.f(context, AbstractC2443a.f23329z, 200);
        this.f18082b = H4.d.g(context, AbstractC2443a.f23284G, AbstractC2500a.f24010b);
        this.f18079Y0 = obtainStyledAttributes.getDimensionPixelSize(j.f23744k1, 0);
        this.f18091k = obtainStyledAttributes.getDimensionPixelSize(j.f23750l1, 0);
        this.f18095x = getResources().getDimensionPixelSize(AbstractC2445c.f23385u);
        this.f18092l = r7.getDimensionPixelSize(AbstractC2445c.f23383s);
        int color = obtainStyledAttributes.getColor(j.f23738j1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m(0.0f);
        this.f18088h = ViewConfiguration.get(context).getScaledTouchSlop();
        X.x0(this, 2);
        obtainStyledAttributes.recycle();
    }
}
