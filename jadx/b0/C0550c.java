package b0;

import W.X;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.FF.voiceengine.FFVoiceConst;
import java.util.Arrays;

/* renamed from: b0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0550c {

    /* renamed from: x, reason: collision with root package name */
    private static final Interpolator f8890x = new a();

    /* renamed from: a, reason: collision with root package name */
    private int f8891a;

    /* renamed from: b, reason: collision with root package name */
    private int f8892b;

    /* renamed from: d, reason: collision with root package name */
    private float[] f8894d;

    /* renamed from: e, reason: collision with root package name */
    private float[] f8895e;

    /* renamed from: f, reason: collision with root package name */
    private float[] f8896f;

    /* renamed from: g, reason: collision with root package name */
    private float[] f8897g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f8898h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f8899i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f8900j;

    /* renamed from: k, reason: collision with root package name */
    private int f8901k;

    /* renamed from: l, reason: collision with root package name */
    private VelocityTracker f8902l;

    /* renamed from: m, reason: collision with root package name */
    private float f8903m;

    /* renamed from: n, reason: collision with root package name */
    private float f8904n;

    /* renamed from: o, reason: collision with root package name */
    private int f8905o;

    /* renamed from: p, reason: collision with root package name */
    private final int f8906p;

    /* renamed from: q, reason: collision with root package name */
    private int f8907q;

    /* renamed from: r, reason: collision with root package name */
    private OverScroller f8908r;

    /* renamed from: s, reason: collision with root package name */
    private final AbstractC0139c f8909s;

    /* renamed from: t, reason: collision with root package name */
    private View f8910t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f8911u;

    /* renamed from: v, reason: collision with root package name */
    private final ViewGroup f8912v;

    /* renamed from: c, reason: collision with root package name */
    private int f8893c = -1;

    /* renamed from: w, reason: collision with root package name */
    private final Runnable f8913w = new b();

    /* renamed from: b0.c$a */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f6 = f5 - 1.0f;
            return (f6 * f6 * f6 * f6 * f6) + 1.0f;
        }
    }

    /* renamed from: b0.c$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0550c.this.E(0);
        }
    }

    private C0550c(Context context, ViewGroup viewGroup, AbstractC0139c abstractC0139c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0139c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f8912v = viewGroup;
        this.f8909s = abstractC0139c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i5 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f8906p = i5;
        this.f8905o = i5;
        this.f8892b = viewConfiguration.getScaledTouchSlop();
        this.f8903m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f8904n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8908r = new OverScroller(context, f8890x);
    }

    private void A() {
        this.f8902l.computeCurrentVelocity(FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f8903m);
        n(e(this.f8902l.getXVelocity(this.f8893c), this.f8904n, this.f8903m), e(this.f8902l.getYVelocity(this.f8893c), this.f8904n, this.f8903m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [b0.c$c] */
    private void B(float f5, float f6, int i5) {
        boolean c5 = c(f5, f6, i5, 1);
        boolean z5 = c5;
        if (c(f6, f5, i5, 4)) {
            z5 = (c5 ? 1 : 0) | 4;
        }
        boolean z6 = z5;
        if (c(f5, f6, i5, 2)) {
            z6 = (z5 ? 1 : 0) | 2;
        }
        ?? r02 = z6;
        if (c(f6, f5, i5, 8)) {
            r02 = (z6 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f8899i;
            iArr[i5] = iArr[i5] | r02;
            this.f8909s.f(r02, i5);
        }
    }

    private void C(float f5, float f6, int i5) {
        q(i5);
        float[] fArr = this.f8894d;
        this.f8896f[i5] = f5;
        fArr[i5] = f5;
        float[] fArr2 = this.f8895e;
        this.f8897g[i5] = f6;
        fArr2[i5] = f6;
        this.f8898h[i5] = t((int) f5, (int) f6);
        this.f8901k |= 1 << i5;
    }

    private void D(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i5 = 0; i5 < pointerCount; i5++) {
            int pointerId = motionEvent.getPointerId(i5);
            if (x(pointerId)) {
                float x5 = motionEvent.getX(i5);
                float y5 = motionEvent.getY(i5);
                this.f8896f[pointerId] = x5;
                this.f8897g[pointerId] = y5;
            }
        }
    }

    private boolean c(float f5, float f6, int i5, int i6) {
        float abs = Math.abs(f5);
        float abs2 = Math.abs(f6);
        if ((this.f8898h[i5] & i6) == i6 && (this.f8907q & i6) != 0 && (this.f8900j[i5] & i6) != i6 && (this.f8899i[i5] & i6) != i6) {
            int i7 = this.f8892b;
            if (abs > i7 || abs2 > i7) {
                if (abs < abs2 * 0.5f && this.f8909s.g(i6)) {
                    int[] iArr = this.f8900j;
                    iArr[i5] = iArr[i5] | i6;
                    return false;
                }
                if ((this.f8899i[i5] & i6) == 0 && abs > this.f8892b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean d(View view, float f5, float f6) {
        if (view == null) {
            return false;
        }
        boolean z5 = this.f8909s.d(view) > 0;
        boolean z6 = this.f8909s.e(view) > 0;
        if (!z5 || !z6) {
            return z5 ? Math.abs(f5) > ((float) this.f8892b) : z6 && Math.abs(f6) > ((float) this.f8892b);
        }
        float f7 = (f5 * f5) + (f6 * f6);
        int i5 = this.f8892b;
        return f7 > ((float) (i5 * i5));
    }

    private float e(float f5, float f6, float f7) {
        float abs = Math.abs(f5);
        if (abs < f6) {
            return 0.0f;
        }
        return abs > f7 ? f5 > 0.0f ? f7 : -f7 : f5;
    }

    private int f(int i5, int i6, int i7) {
        int abs = Math.abs(i5);
        if (abs < i6) {
            return 0;
        }
        return abs > i7 ? i5 > 0 ? i7 : -i7 : i5;
    }

    private void g() {
        float[] fArr = this.f8894d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f8895e, 0.0f);
        Arrays.fill(this.f8896f, 0.0f);
        Arrays.fill(this.f8897g, 0.0f);
        Arrays.fill(this.f8898h, 0);
        Arrays.fill(this.f8899i, 0);
        Arrays.fill(this.f8900j, 0);
        this.f8901k = 0;
    }

    private void h(int i5) {
        if (this.f8894d == null || !w(i5)) {
            return;
        }
        this.f8894d[i5] = 0.0f;
        this.f8895e[i5] = 0.0f;
        this.f8896f[i5] = 0.0f;
        this.f8897g[i5] = 0.0f;
        this.f8898h[i5] = 0;
        this.f8899i[i5] = 0;
        this.f8900j[i5] = 0;
        this.f8901k = (~(1 << i5)) & this.f8901k;
    }

    private int i(int i5, int i6, int i7) {
        if (i5 == 0) {
            return 0;
        }
        int width = this.f8912v.getWidth();
        float f5 = width / 2;
        float o5 = f5 + (o(Math.min(1.0f, Math.abs(i5) / width)) * f5);
        int abs = Math.abs(i6);
        return Math.min(abs > 0 ? Math.round(Math.abs(o5 / abs) * 1000.0f) * 4 : (int) (((Math.abs(i5) / i7) + 1.0f) * 256.0f), 600);
    }

    private int j(View view, int i5, int i6, int i7, int i8) {
        float f5;
        float f6;
        float f7;
        float f8;
        int f9 = f(i7, (int) this.f8904n, (int) this.f8903m);
        int f10 = f(i8, (int) this.f8904n, (int) this.f8903m);
        int abs = Math.abs(i5);
        int abs2 = Math.abs(i6);
        int abs3 = Math.abs(f9);
        int abs4 = Math.abs(f10);
        int i9 = abs3 + abs4;
        int i10 = abs + abs2;
        if (f9 != 0) {
            f5 = abs3;
            f6 = i9;
        } else {
            f5 = abs;
            f6 = i10;
        }
        float f11 = f5 / f6;
        if (f10 != 0) {
            f7 = abs4;
            f8 = i9;
        } else {
            f7 = abs2;
            f8 = i10;
        }
        return (int) ((i(i5, f9, this.f8909s.d(view)) * f11) + (i(i6, f10, this.f8909s.e(view)) * (f7 / f8)));
    }

    public static C0550c l(ViewGroup viewGroup, float f5, AbstractC0139c abstractC0139c) {
        C0550c m5 = m(viewGroup, abstractC0139c);
        m5.f8892b = (int) (m5.f8892b * (1.0f / f5));
        return m5;
    }

    public static C0550c m(ViewGroup viewGroup, AbstractC0139c abstractC0139c) {
        return new C0550c(viewGroup.getContext(), viewGroup, abstractC0139c);
    }

    private void n(float f5, float f6) {
        this.f8911u = true;
        this.f8909s.l(this.f8910t, f5, f6);
        this.f8911u = false;
        if (this.f8891a == 1) {
            E(0);
        }
    }

    private float o(float f5) {
        return (float) Math.sin((f5 - 0.5f) * 0.47123894f);
    }

    private void p(int i5, int i6, int i7, int i8) {
        int left = this.f8910t.getLeft();
        int top = this.f8910t.getTop();
        if (i7 != 0) {
            i5 = this.f8909s.a(this.f8910t, i5, i7);
            X.Y(this.f8910t, i5 - left);
        }
        int i9 = i5;
        if (i8 != 0) {
            i6 = this.f8909s.b(this.f8910t, i6, i8);
            X.Z(this.f8910t, i6 - top);
        }
        int i10 = i6;
        if (i7 == 0 && i8 == 0) {
            return;
        }
        this.f8909s.k(this.f8910t, i9, i10, i9 - left, i10 - top);
    }

    private void q(int i5) {
        float[] fArr = this.f8894d;
        if (fArr == null || fArr.length <= i5) {
            int i6 = i5 + 1;
            float[] fArr2 = new float[i6];
            float[] fArr3 = new float[i6];
            float[] fArr4 = new float[i6];
            float[] fArr5 = new float[i6];
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f8895e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f8896f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f8897g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f8898h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f8899i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f8900j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f8894d = fArr2;
            this.f8895e = fArr3;
            this.f8896f = fArr4;
            this.f8897g = fArr5;
            this.f8898h = iArr;
            this.f8899i = iArr2;
            this.f8900j = iArr3;
        }
    }

    private boolean s(int i5, int i6, int i7, int i8) {
        int left = this.f8910t.getLeft();
        int top = this.f8910t.getTop();
        int i9 = i5 - left;
        int i10 = i6 - top;
        if (i9 == 0 && i10 == 0) {
            this.f8908r.abortAnimation();
            E(0);
            return false;
        }
        this.f8908r.startScroll(left, top, i9, i10, j(this.f8910t, i9, i10, i7, i8));
        E(2);
        return true;
    }

    private int t(int i5, int i6) {
        int i7 = i5 < this.f8912v.getLeft() + this.f8905o ? 1 : 0;
        if (i6 < this.f8912v.getTop() + this.f8905o) {
            i7 |= 4;
        }
        if (i5 > this.f8912v.getRight() - this.f8905o) {
            i7 |= 2;
        }
        return i6 > this.f8912v.getBottom() - this.f8905o ? i7 | 8 : i7;
    }

    private boolean x(int i5) {
        if (w(i5)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i5 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    void E(int i5) {
        this.f8912v.removeCallbacks(this.f8913w);
        if (this.f8891a != i5) {
            this.f8891a = i5;
            this.f8909s.j(i5);
            if (this.f8891a == 0) {
                this.f8910t = null;
            }
        }
    }

    public boolean F(int i5, int i6) {
        if (this.f8911u) {
            return s(i5, i6, (int) this.f8902l.getXVelocity(this.f8893c), (int) this.f8902l.getYVelocity(this.f8893c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e0, code lost:
    
        if (r12 != r11) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean G(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.C0550c.G(android.view.MotionEvent):boolean");
    }

    public boolean H(View view, int i5, int i6) {
        this.f8910t = view;
        this.f8893c = -1;
        boolean s5 = s(i5, i6, 0, 0);
        if (!s5 && this.f8891a == 0 && this.f8910t != null) {
            this.f8910t = null;
        }
        return s5;
    }

    boolean I(View view, int i5) {
        if (view == this.f8910t && this.f8893c == i5) {
            return true;
        }
        if (view == null || !this.f8909s.m(view, i5)) {
            return false;
        }
        this.f8893c = i5;
        b(view, i5);
        return true;
    }

    public void a() {
        this.f8893c = -1;
        g();
        VelocityTracker velocityTracker = this.f8902l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8902l = null;
        }
    }

    public void b(View view, int i5) {
        if (view.getParent() == this.f8912v) {
            this.f8910t = view;
            this.f8893c = i5;
            this.f8909s.i(view, i5);
            E(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f8912v + ")");
    }

    public boolean k(boolean z5) {
        if (this.f8891a == 2) {
            boolean computeScrollOffset = this.f8908r.computeScrollOffset();
            int currX = this.f8908r.getCurrX();
            int currY = this.f8908r.getCurrY();
            int left = currX - this.f8910t.getLeft();
            int top = currY - this.f8910t.getTop();
            if (left != 0) {
                X.Y(this.f8910t, left);
            }
            if (top != 0) {
                X.Z(this.f8910t, top);
            }
            if (left != 0 || top != 0) {
                this.f8909s.k(this.f8910t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f8908r.getFinalX() && currY == this.f8908r.getFinalY()) {
                this.f8908r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z5) {
                    this.f8912v.post(this.f8913w);
                } else {
                    E(0);
                }
            }
        }
        return this.f8891a == 2;
    }

    public View r(int i5, int i6) {
        for (int childCount = this.f8912v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f8912v.getChildAt(this.f8909s.c(childCount));
            if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && i6 >= childAt.getTop() && i6 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int u() {
        return this.f8892b;
    }

    public boolean v(int i5, int i6) {
        return y(this.f8910t, i5, i6);
    }

    public boolean w(int i5) {
        return ((1 << i5) & this.f8901k) != 0;
    }

    public boolean y(View view, int i5, int i6) {
        return view != null && i5 >= view.getLeft() && i5 < view.getRight() && i6 >= view.getTop() && i6 < view.getBottom();
    }

    public void z(MotionEvent motionEvent) {
        int i5;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f8902l == null) {
            this.f8902l = VelocityTracker.obtain();
        }
        this.f8902l.addMovement(motionEvent);
        int i6 = 0;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View r5 = r((int) x5, (int) y5);
            C(x5, y5, pointerId);
            I(r5, pointerId);
            int i7 = this.f8898h[pointerId];
            int i8 = this.f8907q;
            if ((i7 & i8) != 0) {
                this.f8909s.h(i7 & i8, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f8891a == 1) {
                A();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f8891a == 1) {
                if (x(this.f8893c)) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f8893c);
                    float x6 = motionEvent.getX(findPointerIndex);
                    float y6 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f8896f;
                    int i9 = this.f8893c;
                    int i10 = (int) (x6 - fArr[i9]);
                    int i11 = (int) (y6 - this.f8897g[i9]);
                    p(this.f8910t.getLeft() + i10, this.f8910t.getTop() + i11, i10, i11);
                    D(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i6 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i6);
                if (x(pointerId2)) {
                    float x7 = motionEvent.getX(i6);
                    float y7 = motionEvent.getY(i6);
                    float f5 = x7 - this.f8894d[pointerId2];
                    float f6 = y7 - this.f8895e[pointerId2];
                    B(f5, f6, pointerId2);
                    if (this.f8891a != 1) {
                        View r6 = r((int) x7, (int) y7);
                        if (d(r6, f5, f6) && I(r6, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i6++;
            }
            D(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f8891a == 1) {
                n(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x8 = motionEvent.getX(actionIndex);
            float y8 = motionEvent.getY(actionIndex);
            C(x8, y8, pointerId3);
            if (this.f8891a != 0) {
                if (v((int) x8, (int) y8)) {
                    I(this.f8910t, pointerId3);
                    return;
                }
                return;
            } else {
                I(r((int) x8, (int) y8), pointerId3);
                int i12 = this.f8898h[pointerId3];
                int i13 = this.f8907q;
                if ((i12 & i13) != 0) {
                    this.f8909s.h(i12 & i13, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f8891a == 1 && pointerId4 == this.f8893c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i6 >= pointerCount2) {
                    i5 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i6);
                if (pointerId5 != this.f8893c) {
                    View r7 = r((int) motionEvent.getX(i6), (int) motionEvent.getY(i6));
                    View view = this.f8910t;
                    if (r7 == view && I(view, pointerId5)) {
                        i5 = this.f8893c;
                        break;
                    }
                }
                i6++;
            }
            if (i5 == -1) {
                A();
            }
        }
        h(pointerId4);
    }

    /* renamed from: b0.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0139c {
        public abstract int a(View view, int i5, int i6);

        public abstract int b(View view, int i5, int i6);

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public boolean g(int i5) {
            return false;
        }

        public abstract void j(int i5);

        public abstract void k(View view, int i5, int i6, int i7, int i8);

        public abstract void l(View view, float f5, float f6);

        public abstract boolean m(View view, int i5);

        public int c(int i5) {
            return i5;
        }

        public void f(int i5, int i6) {
        }

        public void h(int i5, int i6) {
        }

        public void i(View view, int i5) {
        }
    }
}
