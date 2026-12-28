package com.google.android.material.bottomsheet;

import M4.g;
import M4.k;
import W.X;
import X.I;
import X.L;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import b0.C0550c;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.material.internal.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import w4.AbstractC2443a;
import w4.AbstractC2445c;
import w4.h;
import w4.i;
import w4.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c {

    /* renamed from: i0, reason: collision with root package name */
    private static final int f17009i0 = i.f23512e;

    /* renamed from: A, reason: collision with root package name */
    private boolean f17010A;

    /* renamed from: B, reason: collision with root package name */
    private final f f17011B;

    /* renamed from: C, reason: collision with root package name */
    private ValueAnimator f17012C;

    /* renamed from: D, reason: collision with root package name */
    int f17013D;

    /* renamed from: E, reason: collision with root package name */
    int f17014E;

    /* renamed from: F, reason: collision with root package name */
    int f17015F;

    /* renamed from: G, reason: collision with root package name */
    float f17016G;

    /* renamed from: H, reason: collision with root package name */
    int f17017H;

    /* renamed from: I, reason: collision with root package name */
    float f17018I;

    /* renamed from: J, reason: collision with root package name */
    boolean f17019J;

    /* renamed from: K, reason: collision with root package name */
    private boolean f17020K;

    /* renamed from: L, reason: collision with root package name */
    private boolean f17021L;

    /* renamed from: M, reason: collision with root package name */
    int f17022M;

    /* renamed from: N, reason: collision with root package name */
    int f17023N;

    /* renamed from: O, reason: collision with root package name */
    C0550c f17024O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f17025P;

    /* renamed from: Q, reason: collision with root package name */
    private int f17026Q;

    /* renamed from: R, reason: collision with root package name */
    private boolean f17027R;

    /* renamed from: S, reason: collision with root package name */
    private float f17028S;

    /* renamed from: T, reason: collision with root package name */
    private int f17029T;

    /* renamed from: U, reason: collision with root package name */
    int f17030U;

    /* renamed from: V, reason: collision with root package name */
    int f17031V;

    /* renamed from: W, reason: collision with root package name */
    WeakReference f17032W;

    /* renamed from: X, reason: collision with root package name */
    WeakReference f17033X;

    /* renamed from: Y, reason: collision with root package name */
    WeakReference f17034Y;

    /* renamed from: Z, reason: collision with root package name */
    private final ArrayList f17035Z;

    /* renamed from: a, reason: collision with root package name */
    private int f17036a;

    /* renamed from: a0, reason: collision with root package name */
    private VelocityTracker f17037a0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f17038b;

    /* renamed from: b0, reason: collision with root package name */
    H4.b f17039b0;

    /* renamed from: c, reason: collision with root package name */
    private boolean f17040c;

    /* renamed from: c0, reason: collision with root package name */
    int f17041c0;

    /* renamed from: d, reason: collision with root package name */
    private float f17042d;

    /* renamed from: d0, reason: collision with root package name */
    private int f17043d0;

    /* renamed from: e, reason: collision with root package name */
    private int f17044e;

    /* renamed from: e0, reason: collision with root package name */
    boolean f17045e0;

    /* renamed from: f, reason: collision with root package name */
    private int f17046f;

    /* renamed from: f0, reason: collision with root package name */
    private Map f17047f0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f17048g;

    /* renamed from: g0, reason: collision with root package name */
    final SparseIntArray f17049g0;

    /* renamed from: h, reason: collision with root package name */
    private int f17050h;

    /* renamed from: h0, reason: collision with root package name */
    private final C0550c.AbstractC0139c f17051h0;

    /* renamed from: i, reason: collision with root package name */
    private int f17052i;

    /* renamed from: j, reason: collision with root package name */
    private g f17053j;

    /* renamed from: k, reason: collision with root package name */
    private ColorStateList f17054k;

    /* renamed from: l, reason: collision with root package name */
    private int f17055l;

    /* renamed from: m, reason: collision with root package name */
    private int f17056m;

    /* renamed from: n, reason: collision with root package name */
    private int f17057n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f17058o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f17059p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f17060q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f17061r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f17062s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f17063t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f17064u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f17065v;

    /* renamed from: w, reason: collision with root package name */
    private int f17066w;

    /* renamed from: x, reason: collision with root package name */
    private int f17067x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f17068y;

    /* renamed from: z, reason: collision with root package name */
    private k f17069z;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f17075a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17076b;

        a(View view, int i5) {
            this.f17075a = view;
            this.f17076b = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.V0(this.f17075a, this.f17076b, false);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f17053j != null) {
                BottomSheetBehavior.this.f17053j.V(floatValue);
            }
        }
    }

    class c implements v.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f17079a;

        c(boolean z5) {
            this.f17079a = z5;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
        @Override // com.google.android.material.internal.v.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public W.C0398x0 a(android.view.View r11, W.C0398x0 r12, com.google.android.material.internal.v.d r13) {
            /*
                r10 = this;
                int r0 = W.C0398x0.o.d()
                M.b r0 = r12.f(r0)
                int r1 = W.C0398x0.o.c()
                M.b r1 = r12.f(r1)
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r3 = r0.f1270b
                com.google.android.material.bottomsheet.BottomSheetBehavior.P(r2, r3)
                boolean r2 = com.google.android.material.internal.v.h(r11)
                int r3 = r11.getPaddingBottom()
                int r4 = r11.getPaddingLeft()
                int r5 = r11.getPaddingRight()
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.Q(r6)
                if (r6 == 0) goto L41
                com.google.android.material.bottomsheet.BottomSheetBehavior r3 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = r12.h()
                com.google.android.material.bottomsheet.BottomSheetBehavior.S(r3, r6)
                int r3 = r13.f17684d
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.R(r6)
                int r3 = r3 + r6
            L41:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.T(r6)
                if (r6 == 0) goto L53
                if (r2 == 0) goto L4e
                int r4 = r13.f17683c
                goto L50
            L4e:
                int r4 = r13.f17681a
            L50:
                int r6 = r0.f1269a
                int r4 = r4 + r6
            L53:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.U(r6)
                if (r6 == 0) goto L66
                if (r2 == 0) goto L60
                int r13 = r13.f17681a
                goto L62
            L60:
                int r13 = r13.f17683c
            L62:
                int r2 = r0.f1271c
                int r5 = r13 + r2
            L66:
                android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.V(r2)
                r6 = 0
                r7 = 1
                if (r2 == 0) goto L80
                int r2 = r13.leftMargin
                int r8 = r0.f1269a
                if (r2 == r8) goto L80
                r13.leftMargin = r8
                r2 = 1
                goto L81
            L80:
                r2 = 0
            L81:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.W(r8)
                if (r8 == 0) goto L92
                int r8 = r13.rightMargin
                int r9 = r0.f1271c
                if (r8 == r9) goto L92
                r13.rightMargin = r9
                r2 = 1
            L92:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.F(r8)
                if (r8 == 0) goto La3
                int r8 = r13.topMargin
                int r0 = r0.f1270b
                if (r8 == r0) goto La3
                r13.topMargin = r0
                goto La4
            La3:
                r7 = r2
            La4:
                if (r7 == 0) goto La9
                r11.setLayoutParams(r13)
            La9:
                int r13 = r11.getPaddingTop()
                r11.setPadding(r4, r13, r5, r3)
                boolean r11 = r10.f17079a
                if (r11 == 0) goto Lbb
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r13 = r1.f1272d
                com.google.android.material.bottomsheet.BottomSheetBehavior.G(r11, r13)
            Lbb:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.Q(r11)
                if (r11 != 0) goto Lc9
                boolean r11 = r10.f17079a
                if (r11 == 0) goto Lc8
                goto Lc9
            Lc8:
                return r12
            Lc9:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                com.google.android.material.bottomsheet.BottomSheetBehavior.H(r11, r6)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.c.a(android.view.View, W.x0, com.google.android.material.internal.v$d):W.x0");
        }
    }

    class d extends C0550c.AbstractC0139c {

        /* renamed from: a, reason: collision with root package name */
        private long f17081a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f17031V + bottomSheetBehavior.m0()) / 2;
        }

        @Override // b0.C0550c.AbstractC0139c
        public int a(View view, int i5, int i6) {
            return view.getLeft();
        }

        @Override // b0.C0550c.AbstractC0139c
        public int b(View view, int i5, int i6) {
            return P.a.b(i5, BottomSheetBehavior.this.m0(), e(view));
        }

        @Override // b0.C0550c.AbstractC0139c
        public int e(View view) {
            return BottomSheetBehavior.this.e0() ? BottomSheetBehavior.this.f17031V : BottomSheetBehavior.this.f17017H;
        }

        @Override // b0.C0550c.AbstractC0139c
        public void j(int i5) {
            if (i5 == 1 && BottomSheetBehavior.this.f17021L) {
                BottomSheetBehavior.this.O0(1);
            }
        }

        @Override // b0.C0550c.AbstractC0139c
        public void k(View view, int i5, int i6, int i7, int i8) {
            BottomSheetBehavior.this.j0(i6);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        
            if (r7.f17082b.Q0(r3, (r9 * 100.0f) / r10.f17031V) != false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
        
            if (r9 > r7.f17082b.f17015F) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
        
            if (java.lang.Math.abs(r8.getTop() - r7.f17082b.m0()) < java.lang.Math.abs(r8.getTop() - r7.f17082b.f17015F)) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
        
            if (r7.f17082b.T0() == false) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f2, code lost:
        
            if (java.lang.Math.abs(r9 - r7.f17082b.f17014E) < java.lang.Math.abs(r9 - r7.f17082b.f17017H)) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x010e, code lost:
        
            if (r7.f17082b.T0() != false) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0128, code lost:
        
            if (r7.f17082b.T0() == false) goto L63;
         */
        @Override // b0.C0550c.AbstractC0139c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void l(android.view.View r8, float r9, float r10) {
            /*
                Method dump skipped, instructions count: 309
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.d.l(android.view.View, float, float):void");
        }

        @Override // b0.C0550c.AbstractC0139c
        public boolean m(View view, int i5) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i6 = bottomSheetBehavior.f17022M;
            if (i6 == 1 || bottomSheetBehavior.f17045e0) {
                return false;
            }
            if (i6 == 3 && bottomSheetBehavior.f17041c0 == i5) {
                WeakReference weakReference = bottomSheetBehavior.f17034Y;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f17081a = System.currentTimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.f17032W;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class e implements L {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17083a;

        e(int i5) {
            this.f17083a = i5;
        }

        @Override // X.L
        public boolean a(View view, L.a aVar) {
            BottomSheetBehavior.this.N0(this.f17083a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f17036a = 0;
        this.f17038b = true;
        this.f17040c = false;
        this.f17055l = -1;
        this.f17056m = -1;
        this.f17011B = new f(this, null);
        this.f17016G = 0.5f;
        this.f17018I = -1.0f;
        this.f17021L = true;
        this.f17022M = 4;
        this.f17023N = 4;
        this.f17028S = 0.1f;
        this.f17035Z = new ArrayList();
        this.f17043d0 = -1;
        this.f17049g0 = new SparseIntArray();
        this.f17051h0 = new d();
    }

    private void P0(View view) {
        boolean z5 = (Build.VERSION.SDK_INT < 29 || r0() || this.f17048g) ? false : true;
        if (this.f17059p || this.f17060q || this.f17061r || this.f17063t || this.f17064u || this.f17065v || z5) {
            v.b(view, new c(z5));
        }
    }

    private boolean R0() {
        if (this.f17024O != null) {
            return this.f17021L || this.f17022M == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0(View view, int i5, boolean z5) {
        int n02 = n0(i5);
        C0550c c0550c = this.f17024O;
        if (c0550c == null || (!z5 ? c0550c.H(view, view.getLeft(), n02) : c0550c.F(view.getLeft(), n02))) {
            O0(i5);
            return;
        }
        O0(2);
        Y0(i5, true);
        this.f17011B.c(i5);
    }

    private void W0() {
        WeakReference weakReference = this.f17032W;
        if (weakReference != null) {
            X0((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.f17033X;
        if (weakReference2 != null) {
            X0((View) weakReference2.get(), 1);
        }
    }

    private int X(View view, int i5, int i6) {
        return X.c(view, view.getResources().getString(i5), g0(i6));
    }

    private void X0(View view, int i5) {
        if (view == null) {
            return;
        }
        f0(view, i5);
        if (!this.f17038b && this.f17022M != 6) {
            this.f17049g0.put(i5, X(view, h.f23482a, 6));
        }
        if (this.f17019J && t0() && this.f17022M != 5) {
            w0(view, I.a.f3369y, 5);
        }
        int i6 = this.f17022M;
        if (i6 == 3) {
            w0(view, I.a.f3368x, this.f17038b ? 4 : 6);
            return;
        }
        if (i6 == 4) {
            w0(view, I.a.f3367w, this.f17038b ? 3 : 6);
        } else {
            if (i6 != 6) {
                return;
            }
            w0(view, I.a.f3368x, 4);
            w0(view, I.a.f3367w, 3);
        }
    }

    private void Y() {
        int c02 = c0();
        if (this.f17038b) {
            this.f17017H = Math.max(this.f17031V - c02, this.f17014E);
        } else {
            this.f17017H = this.f17031V - c02;
        }
    }

    private void Y0(int i5, boolean z5) {
        boolean q02;
        ValueAnimator valueAnimator;
        if (i5 == 2 || this.f17010A == (q02 = q0()) || this.f17053j == null) {
            return;
        }
        this.f17010A = q02;
        if (!z5 || (valueAnimator = this.f17012C) == null) {
            ValueAnimator valueAnimator2 = this.f17012C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f17012C.cancel();
            }
            this.f17053j.V(this.f17010A ? b0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f17012C.reverse();
        } else {
            this.f17012C.setFloatValues(this.f17053j.w(), q02 ? b0() : 1.0f);
            this.f17012C.start();
        }
    }

    private float Z(float f5, RoundedCorner roundedCorner) {
        int radius;
        if (roundedCorner != null) {
            radius = roundedCorner.getRadius();
            float f6 = radius;
            if (f6 > 0.0f && f5 > 0.0f) {
                return f6 / f5;
            }
        }
        return 0.0f;
    }

    private void Z0(boolean z5) {
        Map map;
        WeakReference weakReference = this.f17032W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z5) {
                if (this.f17047f0 != null) {
                    return;
                } else {
                    this.f17047f0 = new HashMap(childCount);
                }
            }
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = coordinatorLayout.getChildAt(i5);
                if (childAt != this.f17032W.get()) {
                    if (z5) {
                        this.f17047f0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f17040c) {
                            X.x0(childAt, 4);
                        }
                    } else if (this.f17040c && (map = this.f17047f0) != null && map.containsKey(childAt)) {
                        X.x0(childAt, ((Integer) this.f17047f0.get(childAt)).intValue());
                    }
                }
            }
            if (!z5) {
                this.f17047f0 = null;
            } else if (this.f17040c) {
                ((View) this.f17032W.get()).sendAccessibilityEvent(8);
            }
        }
    }

    private void a0() {
        this.f17015F = (int) (this.f17031V * (1.0f - this.f17016G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(boolean z5) {
        View view;
        if (this.f17032W != null) {
            Y();
            if (this.f17022M != 4 || (view = (View) this.f17032W.get()) == null) {
                return;
            }
            if (z5) {
                N0(4);
            } else {
                view.requestLayout();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r0 = r0.getRootWindowInsets();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private float b0() {
        /*
            r4 = this;
            M4.g r0 = r4.f17053j
            if (r0 == 0) goto L4b
            java.lang.ref.WeakReference r0 = r4.f17032W
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L4b
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L4b
            java.lang.ref.WeakReference r0 = r4.f17032W
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r1 = r4.p0()
            if (r1 == 0) goto L4b
            android.view.WindowInsets r0 = com.dts.freefireth.AbstractC0763a.a(r0)
            if (r0 == 0) goto L4b
            M4.g r1 = r4.f17053j
            float r1 = r1.D()
            r2 = 0
            android.view.RoundedCorner r2 = y4.AbstractC2515a.a(r0, r2)
            float r1 = r4.Z(r1, r2)
            M4.g r2 = r4.f17053j
            float r2 = r2.E()
            r3 = 1
            android.view.RoundedCorner r0 = y4.AbstractC2515a.a(r0, r3)
            float r0 = r4.Z(r2, r0)
            float r0 = java.lang.Math.max(r1, r0)
            return r0
        L4b:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.b0():float");
    }

    private int c0() {
        int i5;
        return this.f17048g ? Math.min(Math.max(this.f17050h, this.f17031V - ((this.f17030U * 9) / 16)), this.f17029T) + this.f17066w : (this.f17058o || this.f17059p || (i5 = this.f17057n) <= 0) ? this.f17046f + this.f17066w : Math.max(this.f17046f, i5 + this.f17052i);
    }

    private float d0(int i5) {
        float f5;
        float f6;
        int i6 = this.f17017H;
        if (i5 > i6 || i6 == m0()) {
            int i7 = this.f17017H;
            f5 = i7 - i5;
            f6 = this.f17031V - i7;
        } else {
            int i8 = this.f17017H;
            f5 = i8 - i5;
            f6 = i8 - m0();
        }
        return f5 / f6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e0() {
        return s0() && t0();
    }

    private void f0(View view, int i5) {
        if (view == null) {
            return;
        }
        X.i0(view, 524288);
        X.i0(view, 262144);
        X.i0(view, 1048576);
        int i6 = this.f17049g0.get(i5, -1);
        if (i6 != -1) {
            X.i0(view, i6);
            this.f17049g0.delete(i5);
        }
    }

    private L g0(int i5) {
        return new e(i5);
    }

    private void h0(Context context) {
        if (this.f17069z == null) {
            return;
        }
        g gVar = new g(this.f17069z);
        this.f17053j = gVar;
        gVar.K(context);
        ColorStateList colorStateList = this.f17054k;
        if (colorStateList != null) {
            this.f17053j.U(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f17053j.setTint(typedValue.data);
    }

    private void i0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(b0(), 1.0f);
        this.f17012C = ofFloat;
        ofFloat.setDuration(500L);
        this.f17012C.addUpdateListener(new b());
    }

    private int l0(int i5, int i6, int i7, int i8) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, i6, i8);
        if (i7 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i7), 1073741824);
        }
        if (size != 0) {
            i7 = Math.min(size, i7);
        }
        return View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE);
    }

    private int n0(int i5) {
        if (i5 == 3) {
            return m0();
        }
        if (i5 == 4) {
            return this.f17017H;
        }
        if (i5 == 5) {
            return this.f17031V;
        }
        if (i5 == 6) {
            return this.f17015F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i5);
    }

    private float o0() {
        VelocityTracker velocityTracker = this.f17037a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f17042d);
        return this.f17037a0.getYVelocity(this.f17041c0);
    }

    private boolean p0() {
        WeakReference weakReference = this.f17032W;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f17032W.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    private boolean q0() {
        if (this.f17022M == 3) {
            return this.f17068y || p0();
        }
        return false;
    }

    private boolean u0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && X.S(view);
    }

    private void w0(View view, I.a aVar, int i5) {
        X.k0(view, aVar, null, g0(i5));
    }

    private void x0() {
        this.f17041c0 = -1;
        this.f17043d0 = -1;
        VelocityTracker velocityTracker = this.f17037a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f17037a0 = null;
        }
    }

    private void y0(SavedState savedState) {
        int i5 = this.f17036a;
        if (i5 == 0) {
            return;
        }
        if (i5 == -1 || (i5 & 1) == 1) {
            this.f17046f = savedState.f17071d;
        }
        if (i5 == -1 || (i5 & 2) == 2) {
            this.f17038b = savedState.f17072e;
        }
        if (i5 == -1 || (i5 & 4) == 4) {
            this.f17019J = savedState.f17073f;
        }
        if (i5 == -1 || (i5 & 8) == 8) {
            this.f17020K = savedState.f17074g;
        }
    }

    private void z0(View view, Runnable runnable) {
        if (u0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i5, int i6) {
        this.f17026Q = 0;
        this.f17027R = false;
        return (i5 & 2) != 0;
    }

    public void A0(boolean z5) {
        this.f17021L = z5;
    }

    public void B0(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f17013D = i5;
        Y0(this.f17022M, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0035, code lost:
    
        if (r4.getTop() <= r2.f17015F) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a9, code lost:
    
        r0 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f17014E) < java.lang.Math.abs(r3 - r2.f17017H)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
    
        if (T0() != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.f17017H)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a7, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f17015F) < java.lang.Math.abs(r3 - r2.f17017H)) goto L51;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void C(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.m0()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.O0(r0)
            return
        Lf:
            boolean r3 = r2.v0()
            if (r3 == 0) goto L24
            java.lang.ref.WeakReference r3 = r2.f17034Y
            if (r3 == 0) goto L23
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L23
            boolean r3 = r2.f17027R
            if (r3 != 0) goto L24
        L23:
            return
        L24:
            int r3 = r2.f17026Q
            r5 = 6
            if (r3 <= 0) goto L39
            boolean r3 = r2.f17038b
            if (r3 == 0) goto L2f
            goto Laa
        L2f:
            int r3 = r4.getTop()
            int r6 = r2.f17015F
            if (r3 <= r6) goto Laa
            goto La9
        L39:
            boolean r3 = r2.f17019J
            if (r3 == 0) goto L49
            float r3 = r2.o0()
            boolean r3 = r2.S0(r4, r3)
            if (r3 == 0) goto L49
            r0 = 5
            goto Laa
        L49:
            int r3 = r2.f17026Q
            r6 = 4
            if (r3 != 0) goto L8e
            int r3 = r4.getTop()
            boolean r1 = r2.f17038b
            if (r1 == 0) goto L68
            int r5 = r2.f17014E
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f17017H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L92
            goto Laa
        L68:
            int r1 = r2.f17015F
            if (r3 >= r1) goto L7e
            int r1 = r2.f17017H
            int r1 = r3 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r3 >= r1) goto L77
            goto Laa
        L77:
            boolean r3 = r2.T0()
            if (r3 == 0) goto La9
            goto L92
        L7e:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f17017H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
            goto La9
        L8e:
            boolean r3 = r2.f17038b
            if (r3 == 0) goto L94
        L92:
            r0 = 4
            goto Laa
        L94:
            int r3 = r4.getTop()
            int r0 = r2.f17015F
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f17017H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
        La9:
            r0 = 6
        Laa:
            r3 = 0
            r2.V0(r4, r0, r3)
            r2.f17027R = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.C(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    public void C0(boolean z5) {
        if (this.f17038b == z5) {
            return;
        }
        this.f17038b = z5;
        if (this.f17032W != null) {
            Y();
        }
        O0((this.f17038b && this.f17022M == 6) ? 3 : this.f17022M);
        Y0(this.f17022M, true);
        W0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f17022M == 1 && actionMasked == 0) {
            return true;
        }
        if (R0()) {
            this.f17024O.z(motionEvent);
        }
        if (actionMasked == 0) {
            x0();
        }
        if (this.f17037a0 == null) {
            this.f17037a0 = VelocityTracker.obtain();
        }
        this.f17037a0.addMovement(motionEvent);
        if (R0() && actionMasked == 2 && !this.f17025P && Math.abs(this.f17043d0 - motionEvent.getY()) > this.f17024O.u()) {
            this.f17024O.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f17025P;
    }

    public void D0(boolean z5) {
        this.f17058o = z5;
    }

    public void E0(float f5) {
        if (f5 <= 0.0f || f5 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f17016G = f5;
        if (this.f17032W != null) {
            a0();
        }
    }

    public void F0(boolean z5) {
        if (this.f17019J != z5) {
            this.f17019J = z5;
            if (!z5 && this.f17022M == 5) {
                N0(4);
            }
            W0();
        }
    }

    public void G0(int i5) {
        this.f17056m = i5;
    }

    public void H0(int i5) {
        this.f17055l = i5;
    }

    public void I0(int i5) {
        J0(i5, false);
    }

    public final void J0(int i5, boolean z5) {
        if (i5 == -1) {
            if (this.f17048g) {
                return;
            } else {
                this.f17048g = true;
            }
        } else {
            if (!this.f17048g && this.f17046f == i5) {
                return;
            }
            this.f17048g = false;
            this.f17046f = Math.max(0, i5);
        }
        a1(z5);
    }

    public void K0(int i5) {
        this.f17036a = i5;
    }

    public void L0(int i5) {
        this.f17044e = i5;
    }

    public void M0(boolean z5) {
        this.f17020K = z5;
    }

    public void N0(int i5) {
        if (i5 == 1 || i5 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i5 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.f17019J && i5 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i5);
            return;
        }
        int i6 = (i5 == 6 && this.f17038b && n0(i5) <= this.f17014E) ? 3 : i5;
        WeakReference weakReference = this.f17032W;
        if (weakReference == null || weakReference.get() == null) {
            O0(i5);
        } else {
            View view = (View) this.f17032W.get();
            z0(view, new a(view, i6));
        }
    }

    void O0(int i5) {
        if (this.f17022M == i5) {
            return;
        }
        this.f17022M = i5;
        if (i5 == 4 || i5 == 3 || i5 == 6 || (this.f17019J && i5 == 5)) {
            this.f17023N = i5;
        }
        WeakReference weakReference = this.f17032W;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i5 == 3) {
            Z0(true);
        } else if (i5 == 6 || i5 == 5 || i5 == 4) {
            Z0(false);
        }
        Y0(i5, true);
        if (this.f17035Z.size() <= 0) {
            W0();
        } else {
            android.support.v4.media.session.b.a(this.f17035Z.get(0));
            throw null;
        }
    }

    public boolean Q0(long j5, float f5) {
        return false;
    }

    boolean S0(View view, float f5) {
        if (this.f17020K) {
            return true;
        }
        if (t0() && view.getTop() >= this.f17017H) {
            return Math.abs((((float) view.getTop()) + (f5 * this.f17028S)) - ((float) this.f17017H)) / ((float) c0()) > 0.5f;
        }
        return false;
    }

    public boolean T0() {
        return false;
    }

    public boolean U0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f17032W = null;
        this.f17024O = null;
        this.f17039b0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f17032W = null;
        this.f17024O = null;
        this.f17039b0 = null;
    }

    void j0(int i5) {
        if (((View) this.f17032W.get()) == null || this.f17035Z.isEmpty()) {
            return;
        }
        d0(i5);
        if (this.f17035Z.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f17035Z.get(0));
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i5;
        C0550c c0550c;
        if (!view.isShown() || !this.f17021L) {
            this.f17025P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            x0();
        }
        if (this.f17037a0 == null) {
            this.f17037a0 = VelocityTracker.obtain();
        }
        this.f17037a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x5 = (int) motionEvent.getX();
            this.f17043d0 = (int) motionEvent.getY();
            if (this.f17022M != 2) {
                WeakReference weakReference = this.f17034Y;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.B(view2, x5, this.f17043d0)) {
                    this.f17041c0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f17045e0 = true;
                }
            }
            this.f17025P = this.f17041c0 == -1 && !coordinatorLayout.B(view, x5, this.f17043d0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f17045e0 = false;
            this.f17041c0 = -1;
            if (this.f17025P) {
                this.f17025P = false;
                return false;
            }
        }
        if (!this.f17025P && (c0550c = this.f17024O) != null && c0550c.G(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.f17034Y;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.f17025P || this.f17022M == 1 || coordinatorLayout.B(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f17024O == null || (i5 = this.f17043d0) == -1 || Math.abs(((float) i5) - motionEvent.getY()) <= ((float) this.f17024O.u())) ? false : true;
    }

    View k0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (X.U(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View k02 = k0(viewGroup.getChildAt(i5));
                if (k02 != null) {
                    return k02;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i5) {
        if (X.z(coordinatorLayout) && !X.z(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f17032W == null) {
            this.f17050h = coordinatorLayout.getResources().getDimensionPixelSize(AbstractC2445c.f23364b);
            P0(view);
            X.H0(view, new com.google.android.material.bottomsheet.a(view));
            this.f17032W = new WeakReference(view);
            this.f17039b0 = new H4.b(view);
            g gVar = this.f17053j;
            if (gVar != null) {
                X.s0(view, gVar);
                g gVar2 = this.f17053j;
                float f5 = this.f17018I;
                if (f5 == -1.0f) {
                    f5 = X.w(view);
                }
                gVar2.T(f5);
            } else {
                ColorStateList colorStateList = this.f17054k;
                if (colorStateList != null) {
                    X.t0(view, colorStateList);
                }
            }
            W0();
            if (X.A(view) == 0) {
                X.x0(view, 1);
            }
        }
        if (this.f17024O == null) {
            this.f17024O = C0550c.m(coordinatorLayout, this.f17051h0);
        }
        int top = view.getTop();
        coordinatorLayout.I(view, i5);
        this.f17030U = coordinatorLayout.getWidth();
        this.f17031V = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f17029T = height;
        int i6 = this.f17031V;
        int i7 = i6 - height;
        int i8 = this.f17067x;
        if (i7 < i8) {
            if (this.f17062s) {
                int i9 = this.f17056m;
                if (i9 != -1) {
                    i6 = Math.min(i6, i9);
                }
                this.f17029T = i6;
            } else {
                int i10 = i6 - i8;
                int i11 = this.f17056m;
                if (i11 != -1) {
                    i10 = Math.min(i10, i11);
                }
                this.f17029T = i10;
            }
        }
        this.f17014E = Math.max(0, this.f17031V - this.f17029T);
        a0();
        Y();
        int i12 = this.f17022M;
        if (i12 == 3) {
            X.Z(view, m0());
        } else if (i12 == 6) {
            X.Z(view, this.f17015F);
        } else if (this.f17019J && i12 == 5) {
            X.Z(view, this.f17031V);
        } else if (i12 == 4) {
            X.Z(view, this.f17017H);
        } else if (i12 == 1 || i12 == 2) {
            X.Z(view, top - view.getTop());
        }
        Y0(this.f17022M, false);
        this.f17034Y = new WeakReference(k0(view));
        if (this.f17035Z.size() <= 0) {
            return true;
        }
        android.support.v4.media.session.b.a(this.f17035Z.get(0));
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(l0(i5, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, this.f17055l, marginLayoutParams.width), l0(i7, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i8, this.f17056m, marginLayoutParams.height));
        return true;
    }

    public int m0() {
        if (this.f17038b) {
            return this.f17014E;
        }
        return Math.max(this.f17013D, this.f17062s ? 0 : this.f17067x);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f5, float f6) {
        WeakReference weakReference;
        return v0() && (weakReference = this.f17034Y) != null && view2 == weakReference.get() && (this.f17022M != 3 || super.o(coordinatorLayout, view, view2, f5, f6));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i5, int i6, int[] iArr, int i7) {
        if (i7 == 1) {
            return;
        }
        WeakReference weakReference = this.f17034Y;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!v0() || view2 == view3) {
            int top = view.getTop();
            int i8 = top - i6;
            if (i6 > 0) {
                if (i8 < m0()) {
                    int m02 = top - m0();
                    iArr[1] = m02;
                    X.Z(view, -m02);
                    O0(3);
                } else {
                    if (!this.f17021L) {
                        return;
                    }
                    iArr[1] = i6;
                    X.Z(view, -i6);
                    O0(1);
                }
            } else if (i6 < 0 && !view2.canScrollVertically(-1)) {
                if (i8 > this.f17017H && !e0()) {
                    int i9 = top - this.f17017H;
                    iArr[1] = i9;
                    X.Z(view, -i9);
                    O0(4);
                } else {
                    if (!this.f17021L) {
                        return;
                    }
                    iArr[1] = i6;
                    X.Z(view, -i6);
                    O0(1);
                }
            }
            j0(view.getTop());
            this.f17026Q = i6;
            this.f17027R = true;
        }
    }

    public boolean r0() {
        return this.f17058o;
    }

    public boolean s0() {
        return this.f17019J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
    }

    public boolean t0() {
        return true;
    }

    public boolean v0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.x(coordinatorLayout, view, savedState.i());
        y0(savedState);
        int i5 = savedState.f17070c;
        if (i5 == 1 || i5 == 2) {
            this.f17022M = 4;
            this.f17023N = 4;
        } else {
            this.f17022M = i5;
            this.f17023N = i5;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.y(coordinatorLayout, view), this);
    }

    private class f {

        /* renamed from: a, reason: collision with root package name */
        private int f17085a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f17086b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f17087c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f17086b = false;
                C0550c c0550c = BottomSheetBehavior.this.f17024O;
                if (c0550c != null && c0550c.k(true)) {
                    f fVar = f.this;
                    fVar.c(fVar.f17085a);
                    return;
                }
                f fVar2 = f.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f17022M == 2) {
                    bottomSheetBehavior.O0(fVar2.f17085a);
                }
            }
        }

        private f() {
            this.f17087c = new a();
        }

        void c(int i5) {
            WeakReference weakReference = BottomSheetBehavior.this.f17032W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f17085a = i5;
            if (this.f17086b) {
                return;
            }
            X.g0((View) BottomSheetBehavior.this.f17032W.get(), this.f17087c);
            this.f17086b = true;
        }

        /* synthetic */ f(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        final int f17070c;

        /* renamed from: d, reason: collision with root package name */
        int f17071d;

        /* renamed from: e, reason: collision with root package name */
        boolean f17072e;

        /* renamed from: f, reason: collision with root package name */
        boolean f17073f;

        /* renamed from: g, reason: collision with root package name */
        boolean f17074g;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i5) {
                return new SavedState[i5];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f17070c = parcel.readInt();
            this.f17071d = parcel.readInt();
            this.f17072e = parcel.readInt() == 1;
            this.f17073f = parcel.readInt() == 1;
            this.f17074g = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f17070c);
            parcel.writeInt(this.f17071d);
            parcel.writeInt(this.f17072e ? 1 : 0);
            parcel.writeInt(this.f17073f ? 1 : 0);
            parcel.writeInt(this.f17074g ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f17070c = bottomSheetBehavior.f17022M;
            this.f17071d = bottomSheetBehavior.f17046f;
            this.f17072e = bottomSheetBehavior.f17038b;
            this.f17073f = bottomSheetBehavior.f17019J;
            this.f17074g = bottomSheetBehavior.f17020K;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i5;
        this.f17036a = 0;
        this.f17038b = true;
        this.f17040c = false;
        this.f17055l = -1;
        this.f17056m = -1;
        this.f17011B = new f(this, null);
        this.f17016G = 0.5f;
        this.f17018I = -1.0f;
        this.f17021L = true;
        this.f17022M = 4;
        this.f17023N = 4;
        this.f17028S = 0.1f;
        this.f17035Z = new ArrayList();
        this.f17043d0 = -1;
        this.f17049g0 = new SparseIntArray();
        this.f17051h0 = new d();
        this.f17052i = context.getResources().getDimensionPixelSize(AbstractC2445c.f23358W);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f23581J);
        if (obtainStyledAttributes.hasValue(j.f23605N)) {
            this.f17054k = J4.c.a(context, obtainStyledAttributes, j.f23605N);
        }
        if (obtainStyledAttributes.hasValue(j.f23713f0)) {
            this.f17069z = k.e(context, attributeSet, AbstractC2443a.f23306c, f17009i0).m();
        }
        h0(context);
        i0();
        this.f17018I = obtainStyledAttributes.getDimension(j.f23599M, -1.0f);
        if (obtainStyledAttributes.hasValue(j.f23587K)) {
            H0(obtainStyledAttributes.getDimensionPixelSize(j.f23587K, -1));
        }
        if (obtainStyledAttributes.hasValue(j.f23593L)) {
            G0(obtainStyledAttributes.getDimensionPixelSize(j.f23593L, -1));
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(j.f23641T);
        if (peekValue != null && (i5 = peekValue.data) == -1) {
            I0(i5);
        } else {
            I0(obtainStyledAttributes.getDimensionPixelSize(j.f23641T, -1));
        }
        F0(obtainStyledAttributes.getBoolean(j.f23635S, false));
        D0(obtainStyledAttributes.getBoolean(j.f23665X, false));
        C0(obtainStyledAttributes.getBoolean(j.f23623Q, true));
        M0(obtainStyledAttributes.getBoolean(j.f23659W, false));
        A0(obtainStyledAttributes.getBoolean(j.f23611O, true));
        K0(obtainStyledAttributes.getInt(j.f23647U, 0));
        E0(obtainStyledAttributes.getFloat(j.f23629R, 0.5f));
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(j.f23617P);
        if (peekValue2 != null && peekValue2.type == 16) {
            B0(peekValue2.data);
        } else {
            B0(obtainStyledAttributes.getDimensionPixelOffset(j.f23617P, 0));
        }
        L0(obtainStyledAttributes.getInt(j.f23653V, 500));
        this.f17059p = obtainStyledAttributes.getBoolean(j.f23689b0, false);
        this.f17060q = obtainStyledAttributes.getBoolean(j.f23695c0, false);
        this.f17061r = obtainStyledAttributes.getBoolean(j.f23701d0, false);
        this.f17062s = obtainStyledAttributes.getBoolean(j.f23707e0, true);
        this.f17063t = obtainStyledAttributes.getBoolean(j.f23671Y, false);
        this.f17064u = obtainStyledAttributes.getBoolean(j.f23677Z, false);
        this.f17065v = obtainStyledAttributes.getBoolean(j.f23683a0, false);
        this.f17068y = obtainStyledAttributes.getBoolean(j.f23719g0, true);
        obtainStyledAttributes.recycle();
        this.f17042d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
