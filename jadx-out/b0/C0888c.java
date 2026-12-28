package b0;

/* renamed from: b0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0888c {

    /* renamed from: x, reason: collision with root package name */
    private static final android.view.animation.Interpolator f11856x = new b0.C0888c.a();

    /* renamed from: a, reason: collision with root package name */
    private int f11857a;

    /* renamed from: b, reason: collision with root package name */
    private int f11858b;

    /* renamed from: d, reason: collision with root package name */
    private float[] f11860d;

    /* renamed from: e, reason: collision with root package name */
    private float[] f11861e;

    /* renamed from: f, reason: collision with root package name */
    private float[] f11862f;

    /* renamed from: g, reason: collision with root package name */
    private float[] f11863g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f11864h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f11865i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f11866j;

    /* renamed from: k, reason: collision with root package name */
    private int f11867k;

    /* renamed from: l, reason: collision with root package name */
    private android.view.VelocityTracker f11868l;

    /* renamed from: m, reason: collision with root package name */
    private float f11869m;

    /* renamed from: n, reason: collision with root package name */
    private float f11870n;

    /* renamed from: o, reason: collision with root package name */
    private int f11871o;

    /* renamed from: p, reason: collision with root package name */
    private final int f11872p;

    /* renamed from: q, reason: collision with root package name */
    private int f11873q;

    /* renamed from: r, reason: collision with root package name */
    private android.widget.OverScroller f11874r;

    /* renamed from: s, reason: collision with root package name */
    private final b0.C0888c.AbstractC0203c f11875s;

    /* renamed from: t, reason: collision with root package name */
    private android.view.View f11876t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f11877u;

    /* renamed from: v, reason: collision with root package name */
    private final android.view.ViewGroup f11878v;

    /* renamed from: c, reason: collision with root package name */
    private int f11859c = -1;

    /* renamed from: w, reason: collision with root package name */
    private final java.lang.Runnable f11879w = new b0.C0888c.b();

    /* renamed from: b0.c$a */
    class a implements android.view.animation.Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f9) {
            float f10 = f9 - 1.0f;
            return (f10 * f10 * f10 * f10 * f10) + 1.0f;
        }
    }

    /* renamed from: b0.c$b */
    class b implements java.lang.Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.C0888c.this.E(0);
        }
    }

    private C0888c(android.content.Context context, android.view.ViewGroup viewGroup, b0.C0888c.AbstractC0203c abstractC0203c) {
        if (viewGroup == null) {
            throw new java.lang.IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0203c == null) {
            throw new java.lang.IllegalArgumentException("Callback may not be null");
        }
        this.f11878v = viewGroup;
        this.f11875s = abstractC0203c;
        android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(context);
        int i9 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f11872p = i9;
        this.f11871o = i9;
        this.f11858b = viewConfiguration.getScaledTouchSlop();
        this.f11869m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f11870n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f11874r = new android.widget.OverScroller(context, f11856x);
    }

    private void A() {
        this.f11868l.computeCurrentVelocity(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f11869m);
        n(e(this.f11868l.getXVelocity(this.f11859c), this.f11870n, this.f11869m), e(this.f11868l.getYVelocity(this.f11859c), this.f11870n, this.f11869m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [b0.c$c] */
    private void B(float f9, float f10, int i9) {
        boolean c9 = c(f9, f10, i9, 1);
        boolean z9 = c9;
        if (c(f10, f9, i9, 4)) {
            z9 = (c9 ? 1 : 0) | 4;
        }
        boolean z10 = z9;
        if (c(f9, f10, i9, 2)) {
            z10 = (z9 ? 1 : 0) | 2;
        }
        ?? r02 = z10;
        if (c(f10, f9, i9, 8)) {
            r02 = (z10 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f11865i;
            iArr[i9] = iArr[i9] | r02;
            this.f11875s.f(r02, i9);
        }
    }

    private void C(float f9, float f10, int i9) {
        q(i9);
        float[] fArr = this.f11860d;
        this.f11862f[i9] = f9;
        fArr[i9] = f9;
        float[] fArr2 = this.f11861e;
        this.f11863g[i9] = f10;
        fArr2[i9] = f10;
        this.f11864h[i9] = t((int) f9, (int) f10);
        this.f11867k |= 1 << i9;
    }

    private void D(android.view.MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i9 = 0; i9 < pointerCount; i9++) {
            int pointerId = motionEvent.getPointerId(i9);
            if (x(pointerId)) {
                float x9 = motionEvent.getX(i9);
                float y9 = motionEvent.getY(i9);
                this.f11862f[pointerId] = x9;
                this.f11863g[pointerId] = y9;
            }
        }
    }

    private boolean c(float f9, float f10, int i9, int i10) {
        float abs = java.lang.Math.abs(f9);
        float abs2 = java.lang.Math.abs(f10);
        if ((this.f11864h[i9] & i10) == i10 && (this.f11873q & i10) != 0 && (this.f11866j[i9] & i10) != i10 && (this.f11865i[i9] & i10) != i10) {
            int i11 = this.f11858b;
            if (abs > i11 || abs2 > i11) {
                if (abs < abs2 * 0.5f && this.f11875s.g(i10)) {
                    int[] iArr = this.f11866j;
                    iArr[i9] = iArr[i9] | i10;
                    return false;
                }
                if ((this.f11865i[i9] & i10) == 0 && abs > this.f11858b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean d(android.view.View view, float f9, float f10) {
        if (view == null) {
            return false;
        }
        boolean z9 = this.f11875s.d(view) > 0;
        boolean z10 = this.f11875s.e(view) > 0;
        if (!z9 || !z10) {
            return z9 ? java.lang.Math.abs(f9) > ((float) this.f11858b) : z10 && java.lang.Math.abs(f10) > ((float) this.f11858b);
        }
        float f11 = (f9 * f9) + (f10 * f10);
        int i9 = this.f11858b;
        return f11 > ((float) (i9 * i9));
    }

    private float e(float f9, float f10, float f11) {
        float abs = java.lang.Math.abs(f9);
        if (abs < f10) {
            return 0.0f;
        }
        return abs > f11 ? f9 > 0.0f ? f11 : -f11 : f9;
    }

    private int f(int i9, int i10, int i11) {
        int abs = java.lang.Math.abs(i9);
        if (abs < i10) {
            return 0;
        }
        return abs > i11 ? i9 > 0 ? i11 : -i11 : i9;
    }

    private void g() {
        float[] fArr = this.f11860d;
        if (fArr == null) {
            return;
        }
        java.util.Arrays.fill(fArr, 0.0f);
        java.util.Arrays.fill(this.f11861e, 0.0f);
        java.util.Arrays.fill(this.f11862f, 0.0f);
        java.util.Arrays.fill(this.f11863g, 0.0f);
        java.util.Arrays.fill(this.f11864h, 0);
        java.util.Arrays.fill(this.f11865i, 0);
        java.util.Arrays.fill(this.f11866j, 0);
        this.f11867k = 0;
    }

    private void h(int i9) {
        if (this.f11860d == null || !w(i9)) {
            return;
        }
        this.f11860d[i9] = 0.0f;
        this.f11861e[i9] = 0.0f;
        this.f11862f[i9] = 0.0f;
        this.f11863g[i9] = 0.0f;
        this.f11864h[i9] = 0;
        this.f11865i[i9] = 0;
        this.f11866j[i9] = 0;
        this.f11867k = (~(1 << i9)) & this.f11867k;
    }

    private int i(int i9, int i10, int i11) {
        if (i9 == 0) {
            return 0;
        }
        int width = this.f11878v.getWidth();
        float f9 = width / 2;
        float o9 = f9 + (o(java.lang.Math.min(1.0f, java.lang.Math.abs(i9) / width)) * f9);
        int abs = java.lang.Math.abs(i10);
        return java.lang.Math.min(abs > 0 ? java.lang.Math.round(java.lang.Math.abs(o9 / abs) * 1000.0f) * 4 : (int) (((java.lang.Math.abs(i9) / i11) + 1.0f) * 256.0f), 600);
    }

    private int j(android.view.View view, int i9, int i10, int i11, int i12) {
        float f9;
        float f10;
        float f11;
        float f12;
        int f13 = f(i11, (int) this.f11870n, (int) this.f11869m);
        int f14 = f(i12, (int) this.f11870n, (int) this.f11869m);
        int abs = java.lang.Math.abs(i9);
        int abs2 = java.lang.Math.abs(i10);
        int abs3 = java.lang.Math.abs(f13);
        int abs4 = java.lang.Math.abs(f14);
        int i13 = abs3 + abs4;
        int i14 = abs + abs2;
        if (f13 != 0) {
            f9 = abs3;
            f10 = i13;
        } else {
            f9 = abs;
            f10 = i14;
        }
        float f15 = f9 / f10;
        if (f14 != 0) {
            f11 = abs4;
            f12 = i13;
        } else {
            f11 = abs2;
            f12 = i14;
        }
        return (int) ((i(i9, f13, this.f11875s.d(view)) * f15) + (i(i10, f14, this.f11875s.e(view)) * (f11 / f12)));
    }

    public static b0.C0888c l(android.view.ViewGroup viewGroup, float f9, b0.C0888c.AbstractC0203c abstractC0203c) {
        b0.C0888c m9 = m(viewGroup, abstractC0203c);
        m9.f11858b = (int) (m9.f11858b * (1.0f / f9));
        return m9;
    }

    public static b0.C0888c m(android.view.ViewGroup viewGroup, b0.C0888c.AbstractC0203c abstractC0203c) {
        return new b0.C0888c(viewGroup.getContext(), viewGroup, abstractC0203c);
    }

    private void n(float f9, float f10) {
        this.f11877u = true;
        this.f11875s.l(this.f11876t, f9, f10);
        this.f11877u = false;
        if (this.f11857a == 1) {
            E(0);
        }
    }

    private float o(float f9) {
        return (float) java.lang.Math.sin((f9 - 0.5f) * 0.47123894f);
    }

    private void p(int i9, int i10, int i11, int i12) {
        int left = this.f11876t.getLeft();
        int top = this.f11876t.getTop();
        if (i11 != 0) {
            i9 = this.f11875s.a(this.f11876t, i9, i11);
            W.X.Y(this.f11876t, i9 - left);
        }
        int i13 = i9;
        if (i12 != 0) {
            i10 = this.f11875s.b(this.f11876t, i10, i12);
            W.X.Z(this.f11876t, i10 - top);
        }
        int i14 = i10;
        if (i11 == 0 && i12 == 0) {
            return;
        }
        this.f11875s.k(this.f11876t, i13, i14, i13 - left, i14 - top);
    }

    private void q(int i9) {
        float[] fArr = this.f11860d;
        if (fArr == null || fArr.length <= i9) {
            int i10 = i9 + 1;
            float[] fArr2 = new float[i10];
            float[] fArr3 = new float[i10];
            float[] fArr4 = new float[i10];
            float[] fArr5 = new float[i10];
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            if (fArr != null) {
                java.lang.System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f11861e;
                java.lang.System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f11862f;
                java.lang.System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f11863g;
                java.lang.System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f11864h;
                java.lang.System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f11865i;
                java.lang.System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f11866j;
                java.lang.System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f11860d = fArr2;
            this.f11861e = fArr3;
            this.f11862f = fArr4;
            this.f11863g = fArr5;
            this.f11864h = iArr;
            this.f11865i = iArr2;
            this.f11866j = iArr3;
        }
    }

    private boolean s(int i9, int i10, int i11, int i12) {
        int left = this.f11876t.getLeft();
        int top = this.f11876t.getTop();
        int i13 = i9 - left;
        int i14 = i10 - top;
        if (i13 == 0 && i14 == 0) {
            this.f11874r.abortAnimation();
            E(0);
            return false;
        }
        this.f11874r.startScroll(left, top, i13, i14, j(this.f11876t, i13, i14, i11, i12));
        E(2);
        return true;
    }

    private int t(int i9, int i10) {
        int i11 = i9 < this.f11878v.getLeft() + this.f11871o ? 1 : 0;
        if (i10 < this.f11878v.getTop() + this.f11871o) {
            i11 |= 4;
        }
        if (i9 > this.f11878v.getRight() - this.f11871o) {
            i11 |= 2;
        }
        return i10 > this.f11878v.getBottom() - this.f11871o ? i11 | 8 : i11;
    }

    private boolean x(int i9) {
        if (w(i9)) {
            return true;
        }
        android.util.Log.e("ViewDragHelper", "Ignoring pointerId=" + i9 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    void E(int i9) {
        this.f11878v.removeCallbacks(this.f11879w);
        if (this.f11857a != i9) {
            this.f11857a = i9;
            this.f11875s.j(i9);
            if (this.f11857a == 0) {
                this.f11876t = null;
            }
        }
    }

    public boolean F(int i9, int i10) {
        if (this.f11877u) {
            return s(i9, i10, (int) this.f11868l.getXVelocity(this.f11859c), (int) this.f11868l.getYVelocity(this.f11859c));
        }
        throw new java.lang.IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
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
        throw new UnsupportedOperationException("Method not decompiled: b0.C0888c.G(android.view.MotionEvent):boolean");
    }

    public boolean H(android.view.View view, int i9, int i10) {
        this.f11876t = view;
        this.f11859c = -1;
        boolean s9 = s(i9, i10, 0, 0);
        if (!s9 && this.f11857a == 0 && this.f11876t != null) {
            this.f11876t = null;
        }
        return s9;
    }

    boolean I(android.view.View view, int i9) {
        if (view == this.f11876t && this.f11859c == i9) {
            return true;
        }
        if (view == null || !this.f11875s.m(view, i9)) {
            return false;
        }
        this.f11859c = i9;
        b(view, i9);
        return true;
    }

    public void a() {
        this.f11859c = -1;
        g();
        android.view.VelocityTracker velocityTracker = this.f11868l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f11868l = null;
        }
    }

    public void b(android.view.View view, int i9) {
        if (view.getParent() == this.f11878v) {
            this.f11876t = view;
            this.f11859c = i9;
            this.f11875s.i(view, i9);
            E(1);
            return;
        }
        throw new java.lang.IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f11878v + ")");
    }

    public boolean k(boolean z9) {
        if (this.f11857a == 2) {
            boolean computeScrollOffset = this.f11874r.computeScrollOffset();
            int currX = this.f11874r.getCurrX();
            int currY = this.f11874r.getCurrY();
            int left = currX - this.f11876t.getLeft();
            int top = currY - this.f11876t.getTop();
            if (left != 0) {
                W.X.Y(this.f11876t, left);
            }
            if (top != 0) {
                W.X.Z(this.f11876t, top);
            }
            if (left != 0 || top != 0) {
                this.f11875s.k(this.f11876t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f11874r.getFinalX() && currY == this.f11874r.getFinalY()) {
                this.f11874r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z9) {
                    this.f11878v.post(this.f11879w);
                } else {
                    E(0);
                }
            }
        }
        return this.f11857a == 2;
    }

    public android.view.View r(int i9, int i10) {
        for (int childCount = this.f11878v.getChildCount() - 1; childCount >= 0; childCount--) {
            android.view.View childAt = this.f11878v.getChildAt(this.f11875s.c(childCount));
            if (i9 >= childAt.getLeft() && i9 < childAt.getRight() && i10 >= childAt.getTop() && i10 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int u() {
        return this.f11858b;
    }

    public boolean v(int i9, int i10) {
        return y(this.f11876t, i9, i10);
    }

    public boolean w(int i9) {
        return ((1 << i9) & this.f11867k) != 0;
    }

    public boolean y(android.view.View view, int i9, int i10) {
        return view != null && i9 >= view.getLeft() && i9 < view.getRight() && i10 >= view.getTop() && i10 < view.getBottom();
    }

    public void z(android.view.MotionEvent motionEvent) {
        int i9;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f11868l == null) {
            this.f11868l = android.view.VelocityTracker.obtain();
        }
        this.f11868l.addMovement(motionEvent);
        int i10 = 0;
        if (actionMasked == 0) {
            float x9 = motionEvent.getX();
            float y9 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            android.view.View r9 = r((int) x9, (int) y9);
            C(x9, y9, pointerId);
            I(r9, pointerId);
            int i11 = this.f11864h[pointerId];
            int i12 = this.f11873q;
            if ((i11 & i12) != 0) {
                this.f11875s.h(i11 & i12, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f11857a == 1) {
                A();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f11857a == 1) {
                if (x(this.f11859c)) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f11859c);
                    float x10 = motionEvent.getX(findPointerIndex);
                    float y10 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f11862f;
                    int i13 = this.f11859c;
                    int i14 = (int) (x10 - fArr[i13]);
                    int i15 = (int) (y10 - this.f11863g[i13]);
                    p(this.f11876t.getLeft() + i14, this.f11876t.getTop() + i15, i14, i15);
                    D(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i10 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i10);
                if (x(pointerId2)) {
                    float x11 = motionEvent.getX(i10);
                    float y11 = motionEvent.getY(i10);
                    float f9 = x11 - this.f11860d[pointerId2];
                    float f10 = y11 - this.f11861e[pointerId2];
                    B(f9, f10, pointerId2);
                    if (this.f11857a != 1) {
                        android.view.View r10 = r((int) x11, (int) y11);
                        if (d(r10, f9, f10) && I(r10, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i10++;
            }
            D(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f11857a == 1) {
                n(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x12 = motionEvent.getX(actionIndex);
            float y12 = motionEvent.getY(actionIndex);
            C(x12, y12, pointerId3);
            if (this.f11857a != 0) {
                if (v((int) x12, (int) y12)) {
                    I(this.f11876t, pointerId3);
                    return;
                }
                return;
            } else {
                I(r((int) x12, (int) y12), pointerId3);
                int i16 = this.f11864h[pointerId3];
                int i17 = this.f11873q;
                if ((i16 & i17) != 0) {
                    this.f11875s.h(i16 & i17, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f11857a == 1 && pointerId4 == this.f11859c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i10 >= pointerCount2) {
                    i9 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i10);
                if (pointerId5 != this.f11859c) {
                    android.view.View r11 = r((int) motionEvent.getX(i10), (int) motionEvent.getY(i10));
                    android.view.View view = this.f11876t;
                    if (r11 == view && I(view, pointerId5)) {
                        i9 = this.f11859c;
                        break;
                    }
                }
                i10++;
            }
            if (i9 == -1) {
                A();
            }
        }
        h(pointerId4);
    }

    /* renamed from: b0.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0203c {
        public abstract int a(android.view.View view, int i9, int i10);

        public abstract int b(android.view.View view, int i9, int i10);

        public int d(android.view.View view) {
            return 0;
        }

        public int e(android.view.View view) {
            return 0;
        }

        public boolean g(int i9) {
            return false;
        }

        public abstract void j(int i9);

        public abstract void k(android.view.View view, int i9, int i10, int i11, int i12);

        public abstract void l(android.view.View view, float f9, float f10);

        public abstract boolean m(android.view.View view, int i9);

        public int c(int i9) {
            return i9;
        }

        public void f(int i9, int i10) {
        }

        public void h(int i9, int i10) {
        }

        public void i(android.view.View view, int i9) {
        }
    }
}
