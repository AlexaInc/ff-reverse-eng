package androidx.recyclerview.widget;

import W.AbstractC0353a0;
import W.C;
import W.C0352a;
import W.X;
import X.AbstractC0402b;
import X.I;
import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.l;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.q;
import com.appff.haptic.base.Utils;
import j$.util.DesugarCollections;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RecyclerView extends ViewGroup implements W.B {

    /* renamed from: Z1, reason: collision with root package name */
    private static final int[] f7763Z1 = {R.attr.nestedScrollingEnabled};

    /* renamed from: a2, reason: collision with root package name */
    static final boolean f7764a2;

    /* renamed from: b2, reason: collision with root package name */
    static final boolean f7765b2;

    /* renamed from: c2, reason: collision with root package name */
    static final boolean f7766c2;

    /* renamed from: d2, reason: collision with root package name */
    static final boolean f7767d2;

    /* renamed from: e2, reason: collision with root package name */
    private static final boolean f7768e2;

    /* renamed from: f2, reason: collision with root package name */
    private static final boolean f7769f2;

    /* renamed from: g2, reason: collision with root package name */
    private static final Class[] f7770g2;

    /* renamed from: h2, reason: collision with root package name */
    static final Interpolator f7771h2;

    /* renamed from: A1, reason: collision with root package name */
    private q f7772A1;

    /* renamed from: B1, reason: collision with root package name */
    private final int f7773B1;

    /* renamed from: C1, reason: collision with root package name */
    private final int f7774C1;

    /* renamed from: D1, reason: collision with root package name */
    private float f7775D1;

    /* renamed from: E1, reason: collision with root package name */
    private float f7776E1;

    /* renamed from: F1, reason: collision with root package name */
    private boolean f7777F1;

    /* renamed from: G1, reason: collision with root package name */
    final A f7778G1;

    /* renamed from: H1, reason: collision with root package name */
    androidx.recyclerview.widget.e f7779H1;

    /* renamed from: I1, reason: collision with root package name */
    e.b f7780I1;

    /* renamed from: J1, reason: collision with root package name */
    final y f7781J1;

    /* renamed from: K1, reason: collision with root package name */
    private s f7782K1;

    /* renamed from: L1, reason: collision with root package name */
    private List f7783L1;

    /* renamed from: M1, reason: collision with root package name */
    boolean f7784M1;

    /* renamed from: N1, reason: collision with root package name */
    boolean f7785N1;

    /* renamed from: O1, reason: collision with root package name */
    private l.a f7786O1;

    /* renamed from: P1, reason: collision with root package name */
    boolean f7787P1;

    /* renamed from: Q1, reason: collision with root package name */
    androidx.recyclerview.widget.l f7788Q1;

    /* renamed from: R1, reason: collision with root package name */
    private final int[] f7789R1;

    /* renamed from: S1, reason: collision with root package name */
    private C f7790S1;

    /* renamed from: T1, reason: collision with root package name */
    private final int[] f7791T1;

    /* renamed from: U1, reason: collision with root package name */
    private final int[] f7792U1;

    /* renamed from: V1, reason: collision with root package name */
    final int[] f7793V1;

    /* renamed from: W0, reason: collision with root package name */
    boolean f7794W0;

    /* renamed from: W1, reason: collision with root package name */
    final List f7795W1;

    /* renamed from: X0, reason: collision with root package name */
    boolean f7796X0;

    /* renamed from: X1, reason: collision with root package name */
    private Runnable f7797X1;

    /* renamed from: Y0, reason: collision with root package name */
    boolean f7798Y0;

    /* renamed from: Y1, reason: collision with root package name */
    private final q.b f7799Y1;

    /* renamed from: Z0, reason: collision with root package name */
    boolean f7800Z0;

    /* renamed from: a, reason: collision with root package name */
    private final w f7801a;

    /* renamed from: a1, reason: collision with root package name */
    private int f7802a1;

    /* renamed from: b, reason: collision with root package name */
    final u f7803b;

    /* renamed from: b1, reason: collision with root package name */
    boolean f7804b1;

    /* renamed from: c, reason: collision with root package name */
    private SavedState f7805c;

    /* renamed from: c1, reason: collision with root package name */
    boolean f7806c1;

    /* renamed from: d, reason: collision with root package name */
    a f7807d;

    /* renamed from: d1, reason: collision with root package name */
    private boolean f7808d1;

    /* renamed from: e, reason: collision with root package name */
    b f7809e;

    /* renamed from: e1, reason: collision with root package name */
    private int f7810e1;

    /* renamed from: f, reason: collision with root package name */
    final androidx.recyclerview.widget.q f7811f;

    /* renamed from: f1, reason: collision with root package name */
    boolean f7812f1;

    /* renamed from: g, reason: collision with root package name */
    boolean f7813g;

    /* renamed from: g1, reason: collision with root package name */
    private final AccessibilityManager f7814g1;

    /* renamed from: h, reason: collision with root package name */
    final Runnable f7815h;

    /* renamed from: h1, reason: collision with root package name */
    private List f7816h1;

    /* renamed from: i, reason: collision with root package name */
    final Rect f7817i;

    /* renamed from: i1, reason: collision with root package name */
    boolean f7818i1;

    /* renamed from: j, reason: collision with root package name */
    private final Rect f7819j;

    /* renamed from: j1, reason: collision with root package name */
    boolean f7820j1;

    /* renamed from: k, reason: collision with root package name */
    final RectF f7821k;

    /* renamed from: k1, reason: collision with root package name */
    private int f7822k1;

    /* renamed from: l, reason: collision with root package name */
    g f7823l;

    /* renamed from: l1, reason: collision with root package name */
    private int f7824l1;

    /* renamed from: m1, reason: collision with root package name */
    private k f7825m1;

    /* renamed from: n1, reason: collision with root package name */
    private EdgeEffect f7826n1;

    /* renamed from: o1, reason: collision with root package name */
    private EdgeEffect f7827o1;

    /* renamed from: p1, reason: collision with root package name */
    private EdgeEffect f7828p1;

    /* renamed from: q1, reason: collision with root package name */
    private EdgeEffect f7829q1;

    /* renamed from: r1, reason: collision with root package name */
    l f7830r1;

    /* renamed from: s1, reason: collision with root package name */
    private int f7831s1;

    /* renamed from: t1, reason: collision with root package name */
    private int f7832t1;

    /* renamed from: u1, reason: collision with root package name */
    private VelocityTracker f7833u1;

    /* renamed from: v, reason: collision with root package name */
    o f7834v;

    /* renamed from: v1, reason: collision with root package name */
    private int f7835v1;

    /* renamed from: w, reason: collision with root package name */
    final ArrayList f7836w;

    /* renamed from: w1, reason: collision with root package name */
    private int f7837w1;

    /* renamed from: x, reason: collision with root package name */
    private final ArrayList f7838x;

    /* renamed from: x1, reason: collision with root package name */
    private int f7839x1;

    /* renamed from: y, reason: collision with root package name */
    private r f7840y;

    /* renamed from: y1, reason: collision with root package name */
    private int f7841y1;

    /* renamed from: z1, reason: collision with root package name */
    private int f7842z1;

    class A implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private int f7843a;

        /* renamed from: b, reason: collision with root package name */
        private int f7844b;

        /* renamed from: c, reason: collision with root package name */
        OverScroller f7845c;

        /* renamed from: d, reason: collision with root package name */
        Interpolator f7846d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f7847e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f7848f;

        A() {
            Interpolator interpolator = RecyclerView.f7771h2;
            this.f7846d = interpolator;
            this.f7847e = false;
            this.f7848f = false;
            this.f7845c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i5, int i6, int i7, int i8) {
            int i9;
            int abs = Math.abs(i5);
            int abs2 = Math.abs(i6);
            boolean z5 = abs > abs2;
            int sqrt = (int) Math.sqrt((i7 * i7) + (i8 * i8));
            int sqrt2 = (int) Math.sqrt((i5 * i5) + (i6 * i6));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z5 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i10 = width / 2;
            float f5 = width;
            float f6 = i10;
            float b5 = f6 + (b(Math.min(1.0f, (sqrt2 * 1.0f) / f5)) * f6);
            if (sqrt > 0) {
                i9 = Math.round(Math.abs(b5 / sqrt) * 1000.0f) * 4;
            } else {
                if (!z5) {
                    abs = abs2;
                }
                i9 = (int) (((abs / f5) + 1.0f) * 300.0f);
            }
            return Math.min(i9, 2000);
        }

        private float b(float f5) {
            return (float) Math.sin((f5 - 0.5f) * 0.47123894f);
        }

        private void d() {
            RecyclerView.this.removeCallbacks(this);
            X.g0(RecyclerView.this, this);
        }

        public void c(int i5, int i6) {
            RecyclerView.this.setScrollState(2);
            this.f7844b = 0;
            this.f7843a = 0;
            Interpolator interpolator = this.f7846d;
            Interpolator interpolator2 = RecyclerView.f7771h2;
            if (interpolator != interpolator2) {
                this.f7846d = interpolator2;
                this.f7845c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f7845c.fling(0, 0, i5, i6, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            e();
        }

        void e() {
            if (this.f7847e) {
                this.f7848f = true;
            } else {
                d();
            }
        }

        public void f(int i5, int i6, int i7, Interpolator interpolator) {
            if (i7 == Integer.MIN_VALUE) {
                i7 = a(i5, i6, 0, 0);
            }
            int i8 = i7;
            if (interpolator == null) {
                interpolator = RecyclerView.f7771h2;
            }
            if (this.f7846d != interpolator) {
                this.f7846d = interpolator;
                this.f7845c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f7844b = 0;
            this.f7843a = 0;
            RecyclerView.this.setScrollState(2);
            this.f7845c.startScroll(0, 0, i5, i6, i8);
            if (Build.VERSION.SDK_INT < 23) {
                this.f7845c.computeScrollOffset();
            }
            e();
        }

        public void g() {
            RecyclerView.this.removeCallbacks(this);
            this.f7845c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i5;
            int i6;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f7834v == null) {
                g();
                return;
            }
            this.f7848f = false;
            this.f7847e = true;
            recyclerView.u();
            OverScroller overScroller = this.f7845c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i7 = currX - this.f7843a;
                int i8 = currY - this.f7844b;
                this.f7843a = currX;
                this.f7844b = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f7793V1;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.F(i7, i8, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f7793V1;
                    i7 -= iArr2[0];
                    i8 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.t(i7, i8);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f7823l != null) {
                    int[] iArr3 = recyclerView3.f7793V1;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.f1(i7, i8, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f7793V1;
                    int i9 = iArr4[0];
                    int i10 = iArr4[1];
                    i7 -= i9;
                    i8 -= i10;
                    x xVar = recyclerView4.f7834v.f7894g;
                    if (xVar != null && !xVar.g() && xVar.h()) {
                        int b5 = RecyclerView.this.f7781J1.b();
                        if (b5 == 0) {
                            xVar.r();
                        } else if (xVar.f() >= b5) {
                            xVar.p(b5 - 1);
                            xVar.j(i9, i10);
                        } else {
                            xVar.j(i9, i10);
                        }
                    }
                    i6 = i10;
                    i5 = i9;
                } else {
                    i5 = 0;
                    i6 = 0;
                }
                int i11 = i7;
                int i12 = i8;
                if (!RecyclerView.this.f7836w.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f7793V1;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.G(i5, i6, i11, i12, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f7793V1;
                int i13 = i11 - iArr6[0];
                int i14 = i12 - iArr6[1];
                if (i5 != 0 || i6 != 0) {
                    recyclerView6.I(i5, i6);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z5 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i13 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i14 != 0));
                x xVar2 = RecyclerView.this.f7834v.f7894g;
                if ((xVar2 == null || !xVar2.g()) && z5) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i15 = i13 < 0 ? -currVelocity : i13 > 0 ? currVelocity : 0;
                        if (i14 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i14 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.a(i15, currVelocity);
                    }
                    if (RecyclerView.f7767d2) {
                        RecyclerView.this.f7780I1.b();
                    }
                } else {
                    e();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.e eVar = recyclerView7.f7779H1;
                    if (eVar != null) {
                        eVar.f(recyclerView7, i5, i6);
                    }
                }
            }
            x xVar3 = RecyclerView.this.f7834v.f7894g;
            if (xVar3 != null && xVar3.g()) {
                xVar3.j(0, 0);
            }
            this.f7847e = false;
            if (this.f7848f) {
                d();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.s1(1);
            }
        }
    }

    public static abstract class B {

        /* renamed from: s, reason: collision with root package name */
        private static final List f7850s = Collections.EMPTY_LIST;

        /* renamed from: a, reason: collision with root package name */
        public final View f7851a;

        /* renamed from: b, reason: collision with root package name */
        WeakReference f7852b;

        /* renamed from: j, reason: collision with root package name */
        int f7860j;

        /* renamed from: r, reason: collision with root package name */
        RecyclerView f7868r;

        /* renamed from: c, reason: collision with root package name */
        int f7853c = -1;

        /* renamed from: d, reason: collision with root package name */
        int f7854d = -1;

        /* renamed from: e, reason: collision with root package name */
        long f7855e = -1;

        /* renamed from: f, reason: collision with root package name */
        int f7856f = -1;

        /* renamed from: g, reason: collision with root package name */
        int f7857g = -1;

        /* renamed from: h, reason: collision with root package name */
        B f7858h = null;

        /* renamed from: i, reason: collision with root package name */
        B f7859i = null;

        /* renamed from: k, reason: collision with root package name */
        List f7861k = null;

        /* renamed from: l, reason: collision with root package name */
        List f7862l = null;

        /* renamed from: m, reason: collision with root package name */
        private int f7863m = 0;

        /* renamed from: n, reason: collision with root package name */
        u f7864n = null;

        /* renamed from: o, reason: collision with root package name */
        boolean f7865o = false;

        /* renamed from: p, reason: collision with root package name */
        private int f7866p = 0;

        /* renamed from: q, reason: collision with root package name */
        int f7867q = -1;

        public B(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f7851a = view;
        }

        private void g() {
            if (this.f7861k == null) {
                ArrayList arrayList = new ArrayList();
                this.f7861k = arrayList;
                this.f7862l = DesugarCollections.unmodifiableList(arrayList);
            }
        }

        void A(int i5, boolean z5) {
            if (this.f7854d == -1) {
                this.f7854d = this.f7853c;
            }
            if (this.f7857g == -1) {
                this.f7857g = this.f7853c;
            }
            if (z5) {
                this.f7857g += i5;
            }
            this.f7853c += i5;
            if (this.f7851a.getLayoutParams() != null) {
                ((p) this.f7851a.getLayoutParams()).f7914c = true;
            }
        }

        void B(RecyclerView recyclerView) {
            int i5 = this.f7867q;
            if (i5 != -1) {
                this.f7866p = i5;
            } else {
                this.f7866p = X.A(this.f7851a);
            }
            recyclerView.i1(this, 4);
        }

        void C(RecyclerView recyclerView) {
            recyclerView.i1(this, this.f7866p);
            this.f7866p = 0;
        }

        void D() {
            this.f7860j = 0;
            this.f7853c = -1;
            this.f7854d = -1;
            this.f7855e = -1L;
            this.f7857g = -1;
            this.f7863m = 0;
            this.f7858h = null;
            this.f7859i = null;
            d();
            this.f7866p = 0;
            this.f7867q = -1;
            RecyclerView.r(this);
        }

        void E() {
            if (this.f7854d == -1) {
                this.f7854d = this.f7853c;
            }
        }

        void F(int i5, int i6) {
            this.f7860j = (i5 & i6) | (this.f7860j & (~i6));
        }

        public final void G(boolean z5) {
            int i5 = this.f7863m;
            int i6 = z5 ? i5 - 1 : i5 + 1;
            this.f7863m = i6;
            if (i6 < 0) {
                this.f7863m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z5 && i6 == 1) {
                this.f7860j |= 16;
            } else if (z5 && i6 == 0) {
                this.f7860j &= -17;
            }
        }

        void H(u uVar, boolean z5) {
            this.f7864n = uVar;
            this.f7865o = z5;
        }

        boolean I() {
            return (this.f7860j & 16) != 0;
        }

        boolean J() {
            return (this.f7860j & 128) != 0;
        }

        void K() {
            this.f7864n.J(this);
        }

        boolean L() {
            return (this.f7860j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(1024);
            } else if ((1024 & this.f7860j) == 0) {
                g();
                this.f7861k.add(obj);
            }
        }

        void b(int i5) {
            this.f7860j = i5 | this.f7860j;
        }

        void c() {
            this.f7854d = -1;
            this.f7857g = -1;
        }

        void d() {
            List list = this.f7861k;
            if (list != null) {
                list.clear();
            }
            this.f7860j &= -1025;
        }

        void e() {
            this.f7860j &= -33;
        }

        void f() {
            this.f7860j &= -257;
        }

        boolean h() {
            return (this.f7860j & 16) == 0 && X.Q(this.f7851a);
        }

        void i(int i5, int i6, boolean z5) {
            b(8);
            A(i6, z5);
            this.f7853c = i5;
        }

        public final int j() {
            RecyclerView recyclerView = this.f7868r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.b0(this);
        }

        public final long k() {
            return this.f7855e;
        }

        public final int l() {
            return this.f7856f;
        }

        public final int m() {
            int i5 = this.f7857g;
            return i5 == -1 ? this.f7853c : i5;
        }

        public final int n() {
            return this.f7854d;
        }

        List o() {
            if ((this.f7860j & 1024) != 0) {
                return f7850s;
            }
            List list = this.f7861k;
            return (list == null || list.size() == 0) ? f7850s : this.f7862l;
        }

        boolean p(int i5) {
            return (i5 & this.f7860j) != 0;
        }

        boolean q() {
            return (this.f7860j & 512) != 0 || t();
        }

        boolean r() {
            return (this.f7851a.getParent() == null || this.f7851a.getParent() == this.f7868r) ? false : true;
        }

        boolean s() {
            return (this.f7860j & 1) != 0;
        }

        boolean t() {
            return (this.f7860j & 4) != 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f7853c + " id=" + this.f7855e + ", oldPos=" + this.f7854d + ", pLpos:" + this.f7857g);
            if (w()) {
                sb.append(" scrap ");
                sb.append(this.f7865o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (t()) {
                sb.append(" invalid");
            }
            if (!s()) {
                sb.append(" unbound");
            }
            if (z()) {
                sb.append(" update");
            }
            if (v()) {
                sb.append(" removed");
            }
            if (J()) {
                sb.append(" ignored");
            }
            if (x()) {
                sb.append(" tmpDetached");
            }
            if (!u()) {
                sb.append(" not recyclable(" + this.f7863m + ")");
            }
            if (q()) {
                sb.append(" undefined adapter position");
            }
            if (this.f7851a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final boolean u() {
            return (this.f7860j & 16) == 0 && !X.Q(this.f7851a);
        }

        boolean v() {
            return (this.f7860j & 8) != 0;
        }

        boolean w() {
            return this.f7864n != null;
        }

        boolean x() {
            return (this.f7860j & 256) != 0;
        }

        boolean y() {
            return (this.f7860j & 2) != 0;
        }

        boolean z() {
            return (this.f7860j & 2) != 0;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a, reason: case insensitive filesystem */
    class RunnableC0530a implements Runnable {
        RunnableC0530a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f7800Z0 || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f7794W0) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f7806c1) {
                recyclerView2.f7804b1 = true;
            } else {
                recyclerView2.u();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b, reason: case insensitive filesystem */
    class RunnableC0531b implements Runnable {
        RunnableC0531b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = RecyclerView.this.f7830r1;
            if (lVar != null) {
                lVar.u();
            }
            RecyclerView.this.f7787P1 = false;
        }
    }

    static class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f6 = f5 - 1.0f;
            return (f6 * f6 * f6 * f6 * f6) + 1.0f;
        }
    }

    class d implements q.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.q.b
        public void a(B b5) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f7834v.q1(b5.f7851a, recyclerView.f7803b);
        }

        @Override // androidx.recyclerview.widget.q.b
        public void b(B b5, l.b bVar, l.b bVar2) {
            RecyclerView.this.l(b5, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.q.b
        public void c(B b5, l.b bVar, l.b bVar2) {
            RecyclerView.this.f7803b.J(b5);
            RecyclerView.this.n(b5, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.q.b
        public void d(B b5, l.b bVar, l.b bVar2) {
            b5.G(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f7818i1) {
                if (recyclerView.f7830r1.b(b5, b5, bVar, bVar2)) {
                    RecyclerView.this.L0();
                }
            } else if (recyclerView.f7830r1.d(b5, bVar, bVar2)) {
                RecyclerView.this.L0();
            }
        }
    }

    class e implements b.InterfaceC0115b {
        e() {
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public View a(int i5) {
            return RecyclerView.this.getChildAt(i5);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public void b(View view) {
            B f02 = RecyclerView.f0(view);
            if (f02 != null) {
                f02.B(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public void d() {
            int c5 = c();
            for (int i5 = 0; i5 < c5; i5++) {
                View a5 = a(i5);
                RecyclerView.this.z(a5);
                a5.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public int e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public B f(View view) {
            return RecyclerView.f0(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public void g(int i5) {
            B f02;
            View a5 = a(i5);
            if (a5 != null && (f02 = RecyclerView.f0(a5)) != null) {
                if (f02.x() && !f02.J()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + f02 + RecyclerView.this.P());
                }
                f02.b(256);
            }
            RecyclerView.this.detachViewFromParent(i5);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public void h(View view) {
            B f02 = RecyclerView.f0(view);
            if (f02 != null) {
                f02.C(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public void i(View view, int i5) {
            RecyclerView.this.addView(view, i5);
            RecyclerView.this.y(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public void j(int i5) {
            View childAt = RecyclerView.this.getChildAt(i5);
            if (childAt != null) {
                RecyclerView.this.z(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i5);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0115b
        public void k(View view, int i5, ViewGroup.LayoutParams layoutParams) {
            B f02 = RecyclerView.f0(view);
            if (f02 != null) {
                if (!f02.x() && !f02.J()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + f02 + RecyclerView.this.P());
                }
                f02.f();
            }
            RecyclerView.this.attachViewToParent(view, i5, layoutParams);
        }
    }

    class f implements a.InterfaceC0114a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0114a
        public void a(int i5, int i6) {
            RecyclerView.this.B0(i5, i6);
            RecyclerView.this.f7784M1 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0114a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0114a
        public void c(int i5, int i6, Object obj) {
            RecyclerView.this.v1(i5, i6, obj);
            RecyclerView.this.f7785N1 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0114a
        public void d(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0114a
        public B e(int i5) {
            B Z4 = RecyclerView.this.Z(i5, true);
            if (Z4 == null || RecyclerView.this.f7809e.n(Z4.f7851a)) {
                return null;
            }
            return Z4;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0114a
        public void f(int i5, int i6) {
            RecyclerView.this.C0(i5, i6, false);
            RecyclerView.this.f7784M1 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0114a
        public void g(int i5, int i6) {
            RecyclerView.this.A0(i5, i6);
            RecyclerView.this.f7784M1 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0114a
        public void h(int i5, int i6) {
            RecyclerView.this.C0(i5, i6, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f7784M1 = true;
            recyclerView.f7781J1.f7949d += i6;
        }

        void i(a.b bVar) {
            int i5 = bVar.f8027a;
            if (i5 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f7834v.V0(recyclerView, bVar.f8028b, bVar.f8030d);
                return;
            }
            if (i5 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f7834v.Y0(recyclerView2, bVar.f8028b, bVar.f8030d);
            } else if (i5 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f7834v.a1(recyclerView3, bVar.f8028b, bVar.f8030d, bVar.f8029c);
            } else {
                if (i5 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f7834v.X0(recyclerView4, bVar.f8028b, bVar.f8030d, 1);
            }
        }
    }

    public static abstract class g {

        /* renamed from: a, reason: collision with root package name */
        private final h f7875a = new h();

        /* renamed from: b, reason: collision with root package name */
        private boolean f7876b = false;

        public final void a(B b5, int i5) {
            b5.f7853c = i5;
            if (g()) {
                b5.f7855e = d(i5);
            }
            b5.F(1, 519);
            R.u.a("RV OnBindView");
            k(b5, i5, b5.o());
            b5.d();
            ViewGroup.LayoutParams layoutParams = b5.f7851a.getLayoutParams();
            if (layoutParams instanceof p) {
                ((p) layoutParams).f7914c = true;
            }
            R.u.b();
        }

        public final B b(ViewGroup viewGroup, int i5) {
            try {
                R.u.a("RV CreateView");
                B l5 = l(viewGroup, i5);
                if (l5.f7851a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                l5.f7856f = i5;
                return l5;
            } finally {
                R.u.b();
            }
        }

        public abstract int c();

        public long d(int i5) {
            return -1L;
        }

        public int e(int i5) {
            return 0;
        }

        public final boolean f() {
            return this.f7875a.a();
        }

        public final boolean g() {
            return this.f7876b;
        }

        public final void h() {
            this.f7875a.b();
        }

        public void i(RecyclerView recyclerView) {
        }

        public abstract void j(B b5, int i5);

        public void k(B b5, int i5, List list) {
            j(b5, i5);
        }

        public abstract B l(ViewGroup viewGroup, int i5);

        public void m(RecyclerView recyclerView) {
        }

        public boolean n(B b5) {
            return false;
        }

        public void o(B b5) {
        }

        public void p(B b5) {
        }

        public void q(B b5) {
        }

        public void r(i iVar) {
            this.f7875a.registerObserver(iVar);
        }

        public void s(boolean z5) {
            if (f()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f7876b = z5;
        }

        public void t(i iVar) {
            this.f7875a.unregisterObserver(iVar);
        }
    }

    static class h extends Observable {
        h() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).a();
            }
        }
    }

    public static abstract class i {
        public abstract void a();
    }

    public interface j {
    }

    public static class k {
        protected EdgeEffect a(RecyclerView recyclerView, int i5) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class l {

        /* renamed from: a, reason: collision with root package name */
        private a f7877a = null;

        /* renamed from: b, reason: collision with root package name */
        private ArrayList f7878b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private long f7879c = 120;

        /* renamed from: d, reason: collision with root package name */
        private long f7880d = 120;

        /* renamed from: e, reason: collision with root package name */
        private long f7881e = 250;

        /* renamed from: f, reason: collision with root package name */
        private long f7882f = 250;

        interface a {
            void a(B b5);
        }

        public static class b {

            /* renamed from: a, reason: collision with root package name */
            public int f7883a;

            /* renamed from: b, reason: collision with root package name */
            public int f7884b;

            /* renamed from: c, reason: collision with root package name */
            public int f7885c;

            /* renamed from: d, reason: collision with root package name */
            public int f7886d;

            public b a(B b5) {
                return b(b5, 0);
            }

            public b b(B b5, int i5) {
                View view = b5.f7851a;
                this.f7883a = view.getLeft();
                this.f7884b = view.getTop();
                this.f7885c = view.getRight();
                this.f7886d = view.getBottom();
                return this;
            }
        }

        static int e(B b5) {
            int i5 = b5.f7860j;
            int i6 = i5 & 14;
            if (b5.t()) {
                return 4;
            }
            if ((i5 & 4) == 0) {
                int n5 = b5.n();
                int j5 = b5.j();
                if (n5 != -1 && j5 != -1 && n5 != j5) {
                    return i6 | 2048;
                }
            }
            return i6;
        }

        public abstract boolean a(B b5, b bVar, b bVar2);

        public abstract boolean b(B b5, B b6, b bVar, b bVar2);

        public abstract boolean c(B b5, b bVar, b bVar2);

        public abstract boolean d(B b5, b bVar, b bVar2);

        public abstract boolean f(B b5);

        public boolean g(B b5, List list) {
            return f(b5);
        }

        public final void h(B b5) {
            r(b5);
            a aVar = this.f7877a;
            if (aVar != null) {
                aVar.a(b5);
            }
        }

        public final void i() {
            if (this.f7878b.size() <= 0) {
                this.f7878b.clear();
            } else {
                android.support.v4.media.session.b.a(this.f7878b.get(0));
                throw null;
            }
        }

        public abstract void j(B b5);

        public abstract void k();

        public long l() {
            return this.f7879c;
        }

        public long m() {
            return this.f7882f;
        }

        public long n() {
            return this.f7881e;
        }

        public long o() {
            return this.f7880d;
        }

        public abstract boolean p();

        public b q() {
            return new b();
        }

        public void r(B b5) {
        }

        public b s(y yVar, B b5) {
            return q().a(b5);
        }

        public b t(y yVar, B b5, int i5, List list) {
            return q().a(b5);
        }

        public abstract void u();

        void v(a aVar) {
            this.f7877a = aVar;
        }
    }

    private class m implements l.a {
        m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l.a
        public void a(B b5) {
            b5.G(true);
            if (b5.f7858h != null && b5.f7859i == null) {
                b5.f7858h = null;
            }
            b5.f7859i = null;
            if (b5.I() || RecyclerView.this.U0(b5.f7851a) || !b5.x()) {
                return;
            }
            RecyclerView.this.removeDetachedView(b5.f7851a, false);
        }
    }

    public static abstract class n {
        public void d(Rect rect, int i5, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, y yVar) {
            d(rect, ((p) view.getLayoutParams()).a(), recyclerView);
        }

        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        public void g(Canvas canvas, RecyclerView recyclerView, y yVar) {
            f(canvas, recyclerView);
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void i(Canvas canvas, RecyclerView recyclerView, y yVar) {
            h(canvas, recyclerView);
        }
    }

    public static abstract class o {

        /* renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.b f7888a;

        /* renamed from: b, reason: collision with root package name */
        RecyclerView f7889b;

        /* renamed from: c, reason: collision with root package name */
        private final p.b f7890c;

        /* renamed from: d, reason: collision with root package name */
        private final p.b f7891d;

        /* renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.p f7892e;

        /* renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.p f7893f;

        /* renamed from: g, reason: collision with root package name */
        x f7894g;

        /* renamed from: h, reason: collision with root package name */
        boolean f7895h;

        /* renamed from: i, reason: collision with root package name */
        boolean f7896i;

        /* renamed from: j, reason: collision with root package name */
        boolean f7897j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f7898k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f7899l;

        /* renamed from: m, reason: collision with root package name */
        int f7900m;

        /* renamed from: n, reason: collision with root package name */
        boolean f7901n;

        /* renamed from: o, reason: collision with root package name */
        private int f7902o;

        /* renamed from: p, reason: collision with root package name */
        private int f7903p;

        /* renamed from: q, reason: collision with root package name */
        private int f7904q;

        /* renamed from: r, reason: collision with root package name */
        private int f7905r;

        class a implements p.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.p.b
            public View a(int i5) {
                return o.this.N(i5);
            }

            @Override // androidx.recyclerview.widget.p.b
            public int b(View view) {
                return o.this.V(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.p.b
            public int c() {
                return o.this.i0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int d() {
                return o.this.s0() - o.this.j0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int e(View view) {
                return o.this.Y(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).rightMargin;
            }
        }

        class b implements p.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.p.b
            public View a(int i5) {
                return o.this.N(i5);
            }

            @Override // androidx.recyclerview.widget.p.b
            public int b(View view) {
                return o.this.Z(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.p.b
            public int c() {
                return o.this.k0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int d() {
                return o.this.b0() - o.this.h0();
            }

            @Override // androidx.recyclerview.widget.p.b
            public int e(View view) {
                return o.this.T(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).bottomMargin;
            }
        }

        public interface c {
            void a(int i5, int i6);
        }

        public static class d {

            /* renamed from: a, reason: collision with root package name */
            public int f7908a;

            /* renamed from: b, reason: collision with root package name */
            public int f7909b;

            /* renamed from: c, reason: collision with root package name */
            public boolean f7910c;

            /* renamed from: d, reason: collision with root package name */
            public boolean f7911d;
        }

        public o() {
            a aVar = new a();
            this.f7890c = aVar;
            b bVar = new b();
            this.f7891d = bVar;
            this.f7892e = new androidx.recyclerview.widget.p(aVar);
            this.f7893f = new androidx.recyclerview.widget.p(bVar);
            this.f7895h = false;
            this.f7896i = false;
            this.f7897j = false;
            this.f7898k = true;
            this.f7899l = true;
        }

        private static boolean A0(int i5, int i6, int i7) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            if (i7 > 0 && i5 != i7) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i5;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i5;
            }
            return true;
        }

        private void D(int i5, View view) {
            this.f7888a.d(i5);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        
            if (r5 == 1073741824) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int P(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1e
                if (r7 < 0) goto L13
            L10:
                r5 = 1073741824(0x40000000, float:2.0)
                goto L31
            L13:
                if (r7 != r1) goto L1b
                if (r5 == r2) goto L23
                if (r5 == 0) goto L1b
                if (r5 == r3) goto L23
            L1b:
                r5 = 0
                r7 = 0
                goto L31
            L1e:
                if (r7 < 0) goto L21
                goto L10
            L21:
                if (r7 != r1) goto L25
            L23:
                r7 = r4
                goto L31
            L25:
                if (r7 != r0) goto L1b
                if (r5 == r2) goto L2e
                if (r5 != r3) goto L2c
                goto L2e
            L2c:
                r5 = 0
                goto L23
            L2e:
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L23
            L31:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.o.P(int, int, int, int, boolean):int");
        }

        private int[] Q(View view, Rect rect) {
            int i02 = i0();
            int k02 = k0();
            int s02 = s0() - j0();
            int b02 = b0() - h0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i5 = left - i02;
            int min = Math.min(0, i5);
            int i6 = top - k02;
            int min2 = Math.min(0, i6);
            int i7 = width - s02;
            int max = Math.max(0, i7);
            int max2 = Math.max(0, height - b02);
            if (d0() != 1) {
                if (min == 0) {
                    min = Math.min(i5, max);
                }
                max = min;
            } else if (max == 0) {
                max = Math.max(min, i7);
            }
            if (min2 == 0) {
                min2 = Math.min(i6, max2);
            }
            return new int[]{max, min2};
        }

        private void k(View view, int i5, boolean z5) {
            B f02 = RecyclerView.f0(view);
            if (z5 || f02.v()) {
                this.f7889b.f7811f.b(f02);
            } else {
                this.f7889b.f7811f.p(f02);
            }
            p pVar = (p) view.getLayoutParams();
            if (f02.L() || f02.w()) {
                if (f02.w()) {
                    f02.K();
                } else {
                    f02.e();
                }
                this.f7888a.c(view, i5, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f7889b) {
                int m5 = this.f7888a.m(view);
                if (i5 == -1) {
                    i5 = this.f7888a.g();
                }
                if (m5 == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f7889b.indexOfChild(view) + this.f7889b.P());
                }
                if (m5 != i5) {
                    this.f7889b.f7834v.F0(m5, i5);
                }
            } else {
                this.f7888a.a(view, i5, false);
                pVar.f7914c = true;
                x xVar = this.f7894g;
                if (xVar != null && xVar.h()) {
                    this.f7894g.k(view);
                }
            }
            if (pVar.f7915d) {
                f02.f7851a.invalidate();
                pVar.f7915d = false;
            }
        }

        public static d m0(Context context, AttributeSet attributeSet, int i5, int i6) {
            d dVar = new d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B0.c.f88f, i5, i6);
            dVar.f7908a = obtainStyledAttributes.getInt(B0.c.f89g, 1);
            dVar.f7909b = obtainStyledAttributes.getInt(B0.c.f99q, 1);
            dVar.f7910c = obtainStyledAttributes.getBoolean(B0.c.f98p, false);
            dVar.f7911d = obtainStyledAttributes.getBoolean(B0.c.f100r, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        public static int s(int i5, int i6, int i7) {
            int mode = View.MeasureSpec.getMode(i5);
            int size = View.MeasureSpec.getSize(i5);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i6, i7) : size : Math.min(size, Math.max(i6, i7));
        }

        private boolean x0(RecyclerView recyclerView, int i5, int i6) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int i02 = i0();
            int k02 = k0();
            int s02 = s0() - j0();
            int b02 = b0() - h0();
            Rect rect = this.f7889b.f7817i;
            U(focusedChild, rect);
            return rect.left - i5 < s02 && rect.right - i5 > i02 && rect.top - i6 < b02 && rect.bottom - i6 > k02;
        }

        private void z1(u uVar, int i5, View view) {
            B f02 = RecyclerView.f0(view);
            if (f02.J()) {
                return;
            }
            if (f02.t() && !f02.v() && !this.f7889b.f7823l.g()) {
                u1(i5);
                uVar.C(f02);
            } else {
                C(i5);
                uVar.D(view);
                this.f7889b.f7811f.k(f02);
            }
        }

        public abstract int A(y yVar);

        public abstract int A1(int i5, u uVar, y yVar);

        public void B(u uVar) {
            for (int O5 = O() - 1; O5 >= 0; O5--) {
                z1(uVar, O5, N(O5));
            }
        }

        public boolean B0() {
            x xVar = this.f7894g;
            return xVar != null && xVar.h();
        }

        public abstract void B1(int i5);

        public void C(int i5) {
            D(i5, N(i5));
        }

        public boolean C0(View view, boolean z5, boolean z6) {
            boolean z7 = this.f7892e.b(view, 24579) && this.f7893f.b(view, 24579);
            return z5 ? z7 : !z7;
        }

        public abstract int C1(int i5, u uVar, y yVar);

        public void D0(View view, int i5, int i6, int i7, int i8) {
            p pVar = (p) view.getLayoutParams();
            Rect rect = pVar.f7913b;
            view.layout(i5 + rect.left + ((ViewGroup.MarginLayoutParams) pVar).leftMargin, i6 + rect.top + ((ViewGroup.MarginLayoutParams) pVar).topMargin, (i7 - rect.right) - ((ViewGroup.MarginLayoutParams) pVar).rightMargin, (i8 - rect.bottom) - ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
        }

        void D1(RecyclerView recyclerView) {
            E1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        void E(RecyclerView recyclerView) {
            this.f7896i = true;
            K0(recyclerView);
        }

        public void E0(View view, int i5, int i6) {
            p pVar = (p) view.getLayoutParams();
            Rect j02 = this.f7889b.j0(view);
            int i7 = i5 + j02.left + j02.right;
            int i8 = i6 + j02.top + j02.bottom;
            int P5 = P(s0(), t0(), i0() + j0() + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + i7, ((ViewGroup.MarginLayoutParams) pVar).width, p());
            int P6 = P(b0(), c0(), k0() + h0() + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + i8, ((ViewGroup.MarginLayoutParams) pVar).height, q());
            if (J1(view, P5, P6, pVar)) {
                view.measure(P5, P6);
            }
        }

        void E1(int i5, int i6) {
            this.f7904q = View.MeasureSpec.getSize(i5);
            int mode = View.MeasureSpec.getMode(i5);
            this.f7902o = mode;
            if (mode == 0 && !RecyclerView.f7765b2) {
                this.f7904q = 0;
            }
            this.f7905r = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i6);
            this.f7903p = mode2;
            if (mode2 != 0 || RecyclerView.f7765b2) {
                return;
            }
            this.f7905r = 0;
        }

        void F(RecyclerView recyclerView, u uVar) {
            this.f7896i = false;
            M0(recyclerView, uVar);
        }

        public void F0(int i5, int i6) {
            View N5 = N(i5);
            if (N5 != null) {
                C(i5);
                m(N5, i6);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i5 + this.f7889b.toString());
            }
        }

        public void F1(int i5, int i6) {
            this.f7889b.setMeasuredDimension(i5, i6);
        }

        public View G(View view) {
            View R5;
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView == null || (R5 = recyclerView.R(view)) == null || this.f7888a.n(R5)) {
                return null;
            }
            return R5;
        }

        public void G0(int i5) {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView != null) {
                recyclerView.y0(i5);
            }
        }

        public void G1(Rect rect, int i5, int i6) {
            F1(s(i5, rect.width() + i0() + j0(), g0()), s(i6, rect.height() + k0() + h0(), f0()));
        }

        public View H(int i5) {
            int O5 = O();
            for (int i6 = 0; i6 < O5; i6++) {
                View N5 = N(i6);
                B f02 = RecyclerView.f0(N5);
                if (f02 != null && f02.m() == i5 && !f02.J() && (this.f7889b.f7781J1.e() || !f02.v())) {
                    return N5;
                }
            }
            return null;
        }

        public void H0(int i5) {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView != null) {
                recyclerView.z0(i5);
            }
        }

        void H1(int i5, int i6) {
            int O5 = O();
            if (O5 == 0) {
                this.f7889b.w(i5, i6);
                return;
            }
            int i7 = Integer.MIN_VALUE;
            int i8 = Integer.MIN_VALUE;
            int i9 = Integer.MAX_VALUE;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < O5; i11++) {
                View N5 = N(i11);
                Rect rect = this.f7889b.f7817i;
                U(N5, rect);
                int i12 = rect.left;
                if (i12 < i9) {
                    i9 = i12;
                }
                int i13 = rect.right;
                if (i13 > i7) {
                    i7 = i13;
                }
                int i14 = rect.top;
                if (i14 < i10) {
                    i10 = i14;
                }
                int i15 = rect.bottom;
                if (i15 > i8) {
                    i8 = i15;
                }
            }
            this.f7889b.f7817i.set(i9, i10, i7, i8);
            G1(this.f7889b.f7817i, i5, i6);
        }

        public abstract p I();

        public void I0(g gVar, g gVar2) {
        }

        void I1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f7889b = null;
                this.f7888a = null;
                this.f7904q = 0;
                this.f7905r = 0;
            } else {
                this.f7889b = recyclerView;
                this.f7888a = recyclerView.f7809e;
                this.f7904q = recyclerView.getWidth();
                this.f7905r = recyclerView.getHeight();
            }
            this.f7902o = 1073741824;
            this.f7903p = 1073741824;
        }

        public p J(Context context, AttributeSet attributeSet) {
            return new p(context, attributeSet);
        }

        public boolean J0(RecyclerView recyclerView, ArrayList arrayList, int i5, int i6) {
            return false;
        }

        boolean J1(View view, int i5, int i6, p pVar) {
            return (!view.isLayoutRequested() && this.f7898k && A0(view.getWidth(), i5, ((ViewGroup.MarginLayoutParams) pVar).width) && A0(view.getHeight(), i6, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public p K(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof p ? new p((p) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new p((ViewGroup.MarginLayoutParams) layoutParams) : new p(layoutParams);
        }

        public void K0(RecyclerView recyclerView) {
        }

        boolean K1() {
            return false;
        }

        public int L() {
            return -1;
        }

        public void L0(RecyclerView recyclerView) {
        }

        boolean L1(View view, int i5, int i6, p pVar) {
            return (this.f7898k && A0(view.getMeasuredWidth(), i5, ((ViewGroup.MarginLayoutParams) pVar).width) && A0(view.getMeasuredHeight(), i6, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public int M(View view) {
            return ((p) view.getLayoutParams()).f7913b.bottom;
        }

        public void M0(RecyclerView recyclerView, u uVar) {
            L0(recyclerView);
        }

        public abstract void M1(RecyclerView recyclerView, y yVar, int i5);

        public View N(int i5) {
            androidx.recyclerview.widget.b bVar = this.f7888a;
            if (bVar != null) {
                return bVar.f(i5);
            }
            return null;
        }

        public abstract View N0(View view, int i5, u uVar, y yVar);

        public void N1(x xVar) {
            x xVar2 = this.f7894g;
            if (xVar2 != null && xVar != xVar2 && xVar2.h()) {
                this.f7894g.r();
            }
            this.f7894g = xVar;
            xVar.q(this.f7889b, this);
        }

        public int O() {
            androidx.recyclerview.widget.b bVar = this.f7888a;
            if (bVar != null) {
                return bVar.g();
            }
            return 0;
        }

        public void O0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f7889b;
            P0(recyclerView.f7803b, recyclerView.f7781J1, accessibilityEvent);
        }

        void O1() {
            x xVar = this.f7894g;
            if (xVar != null) {
                xVar.r();
            }
        }

        public void P0(u uVar, y yVar, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z5 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f7889b.canScrollVertically(-1) && !this.f7889b.canScrollHorizontally(-1) && !this.f7889b.canScrollHorizontally(1)) {
                z5 = false;
            }
            accessibilityEvent.setScrollable(z5);
            g gVar = this.f7889b.f7823l;
            if (gVar != null) {
                accessibilityEvent.setItemCount(gVar.c());
            }
        }

        public boolean P1() {
            return false;
        }

        void Q0(I i5) {
            RecyclerView recyclerView = this.f7889b;
            R0(recyclerView.f7803b, recyclerView.f7781J1, i5);
        }

        public boolean R() {
            RecyclerView recyclerView = this.f7889b;
            return recyclerView != null && recyclerView.f7813g;
        }

        public void R0(u uVar, y yVar, I i5) {
            if (this.f7889b.canScrollVertically(-1) || this.f7889b.canScrollHorizontally(-1)) {
                i5.a(8192);
                i5.C0(true);
            }
            if (this.f7889b.canScrollVertically(1) || this.f7889b.canScrollHorizontally(1)) {
                i5.a(Utils.CONTINUOUS_EVENT);
                i5.C0(true);
            }
            i5.m0(I.e.a(o0(uVar, yVar), S(uVar, yVar), z0(uVar, yVar), p0(uVar, yVar)));
        }

        public int S(u uVar, y yVar) {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView == null || recyclerView.f7823l == null || !p()) {
                return 1;
            }
            return this.f7889b.f7823l.c();
        }

        void S0(View view, I i5) {
            B f02 = RecyclerView.f0(view);
            if (f02 == null || f02.v() || this.f7888a.n(f02.f7851a)) {
                return;
            }
            RecyclerView recyclerView = this.f7889b;
            T0(recyclerView.f7803b, recyclerView.f7781J1, view, i5);
        }

        public int T(View view) {
            return view.getBottom() + M(view);
        }

        public void T0(u uVar, y yVar, View view, I i5) {
            i5.n0(I.f.a(q() ? l0(view) : 0, 1, p() ? l0(view) : 0, 1, false, false));
        }

        public void U(View view, Rect rect) {
            RecyclerView.g0(view, rect);
        }

        public View U0(View view, int i5) {
            return null;
        }

        public int V(View view) {
            return view.getLeft() - e0(view);
        }

        public void V0(RecyclerView recyclerView, int i5, int i6) {
        }

        public int W(View view) {
            Rect rect = ((p) view.getLayoutParams()).f7913b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void W0(RecyclerView recyclerView) {
        }

        public int X(View view) {
            Rect rect = ((p) view.getLayoutParams()).f7913b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void X0(RecyclerView recyclerView, int i5, int i6, int i7) {
        }

        public int Y(View view) {
            return view.getRight() + n0(view);
        }

        public void Y0(RecyclerView recyclerView, int i5, int i6) {
        }

        public int Z(View view) {
            return view.getTop() - q0(view);
        }

        public void Z0(RecyclerView recyclerView, int i5, int i6) {
        }

        public View a0() {
            View focusedChild;
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f7888a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void a1(RecyclerView recyclerView, int i5, int i6, Object obj) {
            Z0(recyclerView, i5, i6);
        }

        public int b0() {
            return this.f7905r;
        }

        public abstract void b1(u uVar, y yVar);

        public int c0() {
            return this.f7903p;
        }

        public void c1(y yVar) {
        }

        public int d0() {
            return X.C(this.f7889b);
        }

        public void d1(u uVar, y yVar, int i5, int i6) {
            this.f7889b.w(i5, i6);
        }

        public int e() {
            RecyclerView recyclerView = this.f7889b;
            g adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.c();
            }
            return 0;
        }

        public int e0(View view) {
            return ((p) view.getLayoutParams()).f7913b.left;
        }

        public boolean e1(RecyclerView recyclerView, View view, View view2) {
            return B0() || recyclerView.t0();
        }

        public int f0() {
            return X.D(this.f7889b);
        }

        public boolean f1(RecyclerView recyclerView, y yVar, View view, View view2) {
            return e1(recyclerView, view, view2);
        }

        public void g(View view) {
            h(view, -1);
        }

        public int g0() {
            return X.E(this.f7889b);
        }

        public void g1(Parcelable parcelable) {
        }

        public void h(View view, int i5) {
            k(view, i5, true);
        }

        public int h0() {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public Parcelable h1() {
            return null;
        }

        public void i(View view) {
            j(view, -1);
        }

        public int i0() {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void i1(int i5) {
        }

        public void j(View view, int i5) {
            k(view, i5, false);
        }

        public int j0() {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        void j1(x xVar) {
            if (this.f7894g == xVar) {
                this.f7894g = null;
            }
        }

        public int k0() {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        boolean k1(int i5, Bundle bundle) {
            RecyclerView recyclerView = this.f7889b;
            return l1(recyclerView.f7803b, recyclerView.f7781J1, i5, bundle);
        }

        public void l(String str) {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView != null) {
                recyclerView.o(str);
            }
        }

        public int l0(View view) {
            return ((p) view.getLayoutParams()).a();
        }

        public boolean l1(u uVar, y yVar, int i5, Bundle bundle) {
            int b02;
            int s02;
            int i6;
            int i7;
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView == null) {
                return false;
            }
            if (i5 == 4096) {
                b02 = recyclerView.canScrollVertically(1) ? (b0() - k0()) - h0() : 0;
                if (this.f7889b.canScrollHorizontally(1)) {
                    s02 = (s0() - i0()) - j0();
                    i6 = b02;
                    i7 = s02;
                }
                i6 = b02;
                i7 = 0;
            } else if (i5 != 8192) {
                i7 = 0;
                i6 = 0;
            } else {
                b02 = recyclerView.canScrollVertically(-1) ? -((b0() - k0()) - h0()) : 0;
                if (this.f7889b.canScrollHorizontally(-1)) {
                    s02 = -((s0() - i0()) - j0());
                    i6 = b02;
                    i7 = s02;
                }
                i6 = b02;
                i7 = 0;
            }
            if (i6 == 0 && i7 == 0) {
                return false;
            }
            this.f7889b.n1(i7, i6, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void m(View view, int i5) {
            n(view, i5, (p) view.getLayoutParams());
        }

        boolean m1(View view, int i5, Bundle bundle) {
            RecyclerView recyclerView = this.f7889b;
            return n1(recyclerView.f7803b, recyclerView.f7781J1, view, i5, bundle);
        }

        public void n(View view, int i5, p pVar) {
            B f02 = RecyclerView.f0(view);
            if (f02.v()) {
                this.f7889b.f7811f.b(f02);
            } else {
                this.f7889b.f7811f.p(f02);
            }
            this.f7888a.c(view, i5, pVar, f02.v());
        }

        public int n0(View view) {
            return ((p) view.getLayoutParams()).f7913b.right;
        }

        public boolean n1(u uVar, y yVar, View view, int i5, Bundle bundle) {
            return false;
        }

        public void o(View view, Rect rect) {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.j0(view));
            }
        }

        public int o0(u uVar, y yVar) {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView == null || recyclerView.f7823l == null || !q()) {
                return 1;
            }
            return this.f7889b.f7823l.c();
        }

        public void o1(u uVar) {
            for (int O5 = O() - 1; O5 >= 0; O5--) {
                if (!RecyclerView.f0(N(O5)).J()) {
                    r1(O5, uVar);
                }
            }
        }

        public abstract boolean p();

        public int p0(u uVar, y yVar) {
            return 0;
        }

        void p1(u uVar) {
            int j5 = uVar.j();
            for (int i5 = j5 - 1; i5 >= 0; i5--) {
                View n5 = uVar.n(i5);
                B f02 = RecyclerView.f0(n5);
                if (!f02.J()) {
                    f02.G(false);
                    if (f02.x()) {
                        this.f7889b.removeDetachedView(n5, false);
                    }
                    l lVar = this.f7889b.f7830r1;
                    if (lVar != null) {
                        lVar.j(f02);
                    }
                    f02.G(true);
                    uVar.y(n5);
                }
            }
            uVar.e();
            if (j5 > 0) {
                this.f7889b.invalidate();
            }
        }

        public abstract boolean q();

        public int q0(View view) {
            return ((p) view.getLayoutParams()).f7913b.top;
        }

        public void q1(View view, u uVar) {
            t1(view);
            uVar.B(view);
        }

        public boolean r(p pVar) {
            return pVar != null;
        }

        public void r0(View view, boolean z5, Rect rect) {
            Matrix matrix;
            if (z5) {
                Rect rect2 = ((p) view.getLayoutParams()).f7913b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f7889b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f7889b.f7821k;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void r1(int i5, u uVar) {
            View N5 = N(i5);
            u1(i5);
            uVar.B(N5);
        }

        public int s0() {
            return this.f7904q;
        }

        public boolean s1(Runnable runnable) {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void t(int i5, int i6, y yVar, c cVar) {
        }

        public int t0() {
            return this.f7902o;
        }

        public void t1(View view) {
            this.f7888a.p(view);
        }

        public void u(int i5, c cVar) {
        }

        boolean u0() {
            int O5 = O();
            for (int i5 = 0; i5 < O5; i5++) {
                ViewGroup.LayoutParams layoutParams = N(i5).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void u1(int i5) {
            if (N(i5) != null) {
                this.f7888a.q(i5);
            }
        }

        public abstract int v(y yVar);

        public boolean v0() {
            return this.f7896i;
        }

        public boolean v1(RecyclerView recyclerView, View view, Rect rect, boolean z5) {
            return w1(recyclerView, view, rect, z5, false);
        }

        public abstract int w(y yVar);

        public abstract boolean w0();

        public boolean w1(RecyclerView recyclerView, View view, Rect rect, boolean z5, boolean z6) {
            int[] Q5 = Q(view, rect);
            int i5 = Q5[0];
            int i6 = Q5[1];
            if ((z6 && !x0(recyclerView, i5, i6)) || (i5 == 0 && i6 == 0)) {
                return false;
            }
            if (z5) {
                recyclerView.scrollBy(i5, i6);
            } else {
                recyclerView.k1(i5, i6);
            }
            return true;
        }

        public abstract int x(y yVar);

        public void x1() {
            RecyclerView recyclerView = this.f7889b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public abstract int y(y yVar);

        public final boolean y0() {
            return this.f7899l;
        }

        public void y1() {
            this.f7895h = true;
        }

        public abstract int z(y yVar);

        public boolean z0(u uVar, y yVar) {
            return false;
        }
    }

    public static abstract class q {
        public abstract boolean a(int i5, int i6);
    }

    public interface r {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z5);
    }

    public static abstract class s {
        public void a(RecyclerView recyclerView, int i5) {
        }

        public abstract void b(RecyclerView recyclerView, int i5, int i6);
    }

    public static class t {

        /* renamed from: a, reason: collision with root package name */
        SparseArray f7916a = new SparseArray();

        /* renamed from: b, reason: collision with root package name */
        private int f7917b = 0;

        static class a {

            /* renamed from: a, reason: collision with root package name */
            final ArrayList f7918a = new ArrayList();

            /* renamed from: b, reason: collision with root package name */
            int f7919b = 5;

            /* renamed from: c, reason: collision with root package name */
            long f7920c = 0;

            /* renamed from: d, reason: collision with root package name */
            long f7921d = 0;

            a() {
            }
        }

        private a g(int i5) {
            a aVar = (a) this.f7916a.get(i5);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f7916a.put(i5, aVar2);
            return aVar2;
        }

        void a() {
            this.f7917b++;
        }

        public void b() {
            for (int i5 = 0; i5 < this.f7916a.size(); i5++) {
                ((a) this.f7916a.valueAt(i5)).f7918a.clear();
            }
        }

        void c() {
            this.f7917b--;
        }

        void d(int i5, long j5) {
            a g5 = g(i5);
            g5.f7921d = j(g5.f7921d, j5);
        }

        void e(int i5, long j5) {
            a g5 = g(i5);
            g5.f7920c = j(g5.f7920c, j5);
        }

        public B f(int i5) {
            a aVar = (a) this.f7916a.get(i5);
            if (aVar == null || aVar.f7918a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.f7918a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((B) arrayList.get(size)).r()) {
                    return (B) arrayList.remove(size);
                }
            }
            return null;
        }

        void h(g gVar, g gVar2, boolean z5) {
            if (gVar != null) {
                c();
            }
            if (!z5 && this.f7917b == 0) {
                b();
            }
            if (gVar2 != null) {
                a();
            }
        }

        public void i(B b5) {
            int l5 = b5.l();
            ArrayList arrayList = g(l5).f7918a;
            if (((a) this.f7916a.get(l5)).f7919b <= arrayList.size()) {
                return;
            }
            b5.D();
            arrayList.add(b5);
        }

        long j(long j5, long j6) {
            return j5 == 0 ? j6 : ((j5 / 4) * 3) + (j6 / 4);
        }

        boolean k(int i5, long j5, long j6) {
            long j7 = g(i5).f7921d;
            return j7 == 0 || j5 + j7 < j6;
        }

        boolean l(int i5, long j5, long j6) {
            long j7 = g(i5).f7920c;
            return j7 == 0 || j5 + j7 < j6;
        }
    }

    public final class u {

        /* renamed from: a, reason: collision with root package name */
        final ArrayList f7922a;

        /* renamed from: b, reason: collision with root package name */
        ArrayList f7923b;

        /* renamed from: c, reason: collision with root package name */
        final ArrayList f7924c;

        /* renamed from: d, reason: collision with root package name */
        private final List f7925d;

        /* renamed from: e, reason: collision with root package name */
        private int f7926e;

        /* renamed from: f, reason: collision with root package name */
        int f7927f;

        /* renamed from: g, reason: collision with root package name */
        t f7928g;

        public u() {
            ArrayList arrayList = new ArrayList();
            this.f7922a = arrayList;
            this.f7923b = null;
            this.f7924c = new ArrayList();
            this.f7925d = DesugarCollections.unmodifiableList(arrayList);
            this.f7926e = 2;
            this.f7927f = 2;
        }

        private boolean H(B b5, int i5, int i6, long j5) {
            b5.f7868r = RecyclerView.this;
            int l5 = b5.l();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j5 != Long.MAX_VALUE && !this.f7928g.k(l5, nanoTime, j5)) {
                return false;
            }
            RecyclerView.this.f7823l.a(b5, i5);
            this.f7928g.d(b5.l(), RecyclerView.this.getNanoTime() - nanoTime);
            b(b5);
            if (!RecyclerView.this.f7781J1.e()) {
                return true;
            }
            b5.f7857g = i6;
            return true;
        }

        private void b(B b5) {
            if (RecyclerView.this.s0()) {
                View view = b5.f7851a;
                if (X.A(view) == 0) {
                    X.x0(view, 1);
                }
                androidx.recyclerview.widget.l lVar = RecyclerView.this.f7788Q1;
                if (lVar == null) {
                    return;
                }
                C0352a n5 = lVar.n();
                if (n5 instanceof l.a) {
                    ((l.a) n5).o(view);
                }
                X.o0(view, n5);
            }
        }

        private void q(ViewGroup viewGroup, boolean z5) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z5) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(B b5) {
            View view = b5.f7851a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        void A(int i5) {
            a((B) this.f7924c.get(i5), true);
            this.f7924c.remove(i5);
        }

        public void B(View view) {
            B f02 = RecyclerView.f0(view);
            if (f02.x()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (f02.w()) {
                f02.K();
            } else if (f02.L()) {
                f02.e();
            }
            C(f02);
            if (RecyclerView.this.f7830r1 == null || f02.u()) {
                return;
            }
            RecyclerView.this.f7830r1.j(f02);
        }

        void C(B b5) {
            boolean z5;
            boolean z6 = true;
            if (b5.w() || b5.f7851a.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(b5.w());
                sb.append(" isAttached:");
                sb.append(b5.f7851a.getParent() != null);
                sb.append(RecyclerView.this.P());
                throw new IllegalArgumentException(sb.toString());
            }
            if (b5.x()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + b5 + RecyclerView.this.P());
            }
            if (b5.J()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.P());
            }
            boolean h5 = b5.h();
            g gVar = RecyclerView.this.f7823l;
            if ((gVar != null && h5 && gVar.n(b5)) || b5.u()) {
                if (this.f7927f <= 0 || b5.p(526)) {
                    z5 = false;
                } else {
                    int size = this.f7924c.size();
                    if (size >= this.f7927f && size > 0) {
                        A(0);
                        size--;
                    }
                    if (RecyclerView.f7767d2 && size > 0 && !RecyclerView.this.f7780I1.d(b5.f7853c)) {
                        int i5 = size - 1;
                        while (i5 >= 0) {
                            if (!RecyclerView.this.f7780I1.d(((B) this.f7924c.get(i5)).f7853c)) {
                                break;
                            } else {
                                i5--;
                            }
                        }
                        size = i5 + 1;
                    }
                    this.f7924c.add(size, b5);
                    z5 = true;
                }
                if (!z5) {
                    a(b5, true);
                    r1 = z5;
                    RecyclerView.this.f7811f.q(b5);
                    if (r1 && !z6 && h5) {
                        b5.f7868r = null;
                        return;
                    }
                    return;
                }
                r1 = z5;
            }
            z6 = false;
            RecyclerView.this.f7811f.q(b5);
            if (r1) {
            }
        }

        void D(View view) {
            B f02 = RecyclerView.f0(view);
            if (!f02.p(12) && f02.y() && !RecyclerView.this.p(f02)) {
                if (this.f7923b == null) {
                    this.f7923b = new ArrayList();
                }
                f02.H(this, true);
                this.f7923b.add(f02);
                return;
            }
            if (!f02.t() || f02.v() || RecyclerView.this.f7823l.g()) {
                f02.H(this, false);
                this.f7922a.add(f02);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.P());
            }
        }

        void E(t tVar) {
            t tVar2 = this.f7928g;
            if (tVar2 != null) {
                tVar2.c();
            }
            this.f7928g = tVar;
            if (tVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f7928g.a();
        }

        void F(z zVar) {
        }

        public void G(int i5) {
            this.f7926e = i5;
            K();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01cb A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        androidx.recyclerview.widget.RecyclerView.B I(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 522
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.u.I(int, boolean, long):androidx.recyclerview.widget.RecyclerView$B");
        }

        void J(B b5) {
            if (b5.f7865o) {
                this.f7923b.remove(b5);
            } else {
                this.f7922a.remove(b5);
            }
            b5.f7864n = null;
            b5.f7865o = false;
            b5.e();
        }

        void K() {
            o oVar = RecyclerView.this.f7834v;
            this.f7927f = this.f7926e + (oVar != null ? oVar.f7900m : 0);
            for (int size = this.f7924c.size() - 1; size >= 0 && this.f7924c.size() > this.f7927f; size--) {
                A(size);
            }
        }

        boolean L(B b5) {
            if (b5.v()) {
                return RecyclerView.this.f7781J1.e();
            }
            int i5 = b5.f7853c;
            if (i5 >= 0 && i5 < RecyclerView.this.f7823l.c()) {
                if (RecyclerView.this.f7781J1.e() || RecyclerView.this.f7823l.e(b5.f7853c) == b5.l()) {
                    return !RecyclerView.this.f7823l.g() || b5.k() == RecyclerView.this.f7823l.d(b5.f7853c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + b5 + RecyclerView.this.P());
        }

        void M(int i5, int i6) {
            int i7;
            int i8 = i6 + i5;
            for (int size = this.f7924c.size() - 1; size >= 0; size--) {
                B b5 = (B) this.f7924c.get(size);
                if (b5 != null && (i7 = b5.f7853c) >= i5 && i7 < i8) {
                    b5.b(2);
                    A(size);
                }
            }
        }

        void a(B b5, boolean z5) {
            RecyclerView.r(b5);
            View view = b5.f7851a;
            androidx.recyclerview.widget.l lVar = RecyclerView.this.f7788Q1;
            if (lVar != null) {
                C0352a n5 = lVar.n();
                X.o0(view, n5 instanceof l.a ? ((l.a) n5).n(view) : null);
            }
            if (z5) {
                g(b5);
            }
            b5.f7868r = null;
            i().i(b5);
        }

        public void c() {
            this.f7922a.clear();
            z();
        }

        void d() {
            int size = this.f7924c.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((B) this.f7924c.get(i5)).c();
            }
            int size2 = this.f7922a.size();
            for (int i6 = 0; i6 < size2; i6++) {
                ((B) this.f7922a.get(i6)).c();
            }
            ArrayList arrayList = this.f7923b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i7 = 0; i7 < size3; i7++) {
                    ((B) this.f7923b.get(i7)).c();
                }
            }
        }

        void e() {
            this.f7922a.clear();
            ArrayList arrayList = this.f7923b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i5) {
            if (i5 >= 0 && i5 < RecyclerView.this.f7781J1.b()) {
                return !RecyclerView.this.f7781J1.e() ? i5 : RecyclerView.this.f7807d.m(i5);
            }
            throw new IndexOutOfBoundsException("invalid position " + i5 + ". State item count is " + RecyclerView.this.f7781J1.b() + RecyclerView.this.P());
        }

        void g(B b5) {
            RecyclerView.this.getClass();
            g gVar = RecyclerView.this.f7823l;
            if (gVar != null) {
                gVar.q(b5);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f7781J1 != null) {
                recyclerView.f7811f.q(b5);
            }
        }

        B h(int i5) {
            int size;
            int m5;
            ArrayList arrayList = this.f7923b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i6 = 0; i6 < size; i6++) {
                    B b5 = (B) this.f7923b.get(i6);
                    if (!b5.L() && b5.m() == i5) {
                        b5.b(32);
                        return b5;
                    }
                }
                if (RecyclerView.this.f7823l.g() && (m5 = RecyclerView.this.f7807d.m(i5)) > 0 && m5 < RecyclerView.this.f7823l.c()) {
                    long d5 = RecyclerView.this.f7823l.d(m5);
                    for (int i7 = 0; i7 < size; i7++) {
                        B b6 = (B) this.f7923b.get(i7);
                        if (!b6.L() && b6.k() == d5) {
                            b6.b(32);
                            return b6;
                        }
                    }
                }
            }
            return null;
        }

        t i() {
            if (this.f7928g == null) {
                this.f7928g = new t();
            }
            return this.f7928g;
        }

        int j() {
            return this.f7922a.size();
        }

        public List k() {
            return this.f7925d;
        }

        B l(long j5, int i5, boolean z5) {
            for (int size = this.f7922a.size() - 1; size >= 0; size--) {
                B b5 = (B) this.f7922a.get(size);
                if (b5.k() == j5 && !b5.L()) {
                    if (i5 == b5.l()) {
                        b5.b(32);
                        if (b5.v() && !RecyclerView.this.f7781J1.e()) {
                            b5.F(2, 14);
                        }
                        return b5;
                    }
                    if (!z5) {
                        this.f7922a.remove(size);
                        RecyclerView.this.removeDetachedView(b5.f7851a, false);
                        y(b5.f7851a);
                    }
                }
            }
            int size2 = this.f7924c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                B b6 = (B) this.f7924c.get(size2);
                if (b6.k() == j5 && !b6.r()) {
                    if (i5 == b6.l()) {
                        if (!z5) {
                            this.f7924c.remove(size2);
                        }
                        return b6;
                    }
                    if (!z5) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        B m(int i5, boolean z5) {
            View e5;
            int size = this.f7922a.size();
            for (int i6 = 0; i6 < size; i6++) {
                B b5 = (B) this.f7922a.get(i6);
                if (!b5.L() && b5.m() == i5 && !b5.t() && (RecyclerView.this.f7781J1.f7953h || !b5.v())) {
                    b5.b(32);
                    return b5;
                }
            }
            if (z5 || (e5 = RecyclerView.this.f7809e.e(i5)) == null) {
                int size2 = this.f7924c.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    B b6 = (B) this.f7924c.get(i7);
                    if (!b6.t() && b6.m() == i5 && !b6.r()) {
                        if (!z5) {
                            this.f7924c.remove(i7);
                        }
                        return b6;
                    }
                }
                return null;
            }
            B f02 = RecyclerView.f0(e5);
            RecyclerView.this.f7809e.s(e5);
            int m5 = RecyclerView.this.f7809e.m(e5);
            if (m5 != -1) {
                RecyclerView.this.f7809e.d(m5);
                D(e5);
                f02.b(8224);
                return f02;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + f02 + RecyclerView.this.P());
        }

        View n(int i5) {
            return ((B) this.f7922a.get(i5)).f7851a;
        }

        public View o(int i5) {
            return p(i5, false);
        }

        View p(int i5, boolean z5) {
            return I(i5, z5, Long.MAX_VALUE).f7851a;
        }

        void s() {
            int size = this.f7924c.size();
            for (int i5 = 0; i5 < size; i5++) {
                p pVar = (p) ((B) this.f7924c.get(i5)).f7851a.getLayoutParams();
                if (pVar != null) {
                    pVar.f7914c = true;
                }
            }
        }

        void t() {
            int size = this.f7924c.size();
            for (int i5 = 0; i5 < size; i5++) {
                B b5 = (B) this.f7924c.get(i5);
                if (b5 != null) {
                    b5.b(6);
                    b5.a(null);
                }
            }
            g gVar = RecyclerView.this.f7823l;
            if (gVar == null || !gVar.g()) {
                z();
            }
        }

        void u(int i5, int i6) {
            int size = this.f7924c.size();
            for (int i7 = 0; i7 < size; i7++) {
                B b5 = (B) this.f7924c.get(i7);
                if (b5 != null && b5.f7853c >= i5) {
                    b5.A(i6, true);
                }
            }
        }

        void v(int i5, int i6) {
            int i7;
            int i8;
            int i9;
            int i10;
            if (i5 < i6) {
                i7 = -1;
                i9 = i5;
                i8 = i6;
            } else {
                i7 = 1;
                i8 = i5;
                i9 = i6;
            }
            int size = this.f7924c.size();
            for (int i11 = 0; i11 < size; i11++) {
                B b5 = (B) this.f7924c.get(i11);
                if (b5 != null && (i10 = b5.f7853c) >= i9 && i10 <= i8) {
                    if (i10 == i5) {
                        b5.A(i6 - i5, false);
                    } else {
                        b5.A(i7, false);
                    }
                }
            }
        }

        void w(int i5, int i6, boolean z5) {
            int i7 = i5 + i6;
            for (int size = this.f7924c.size() - 1; size >= 0; size--) {
                B b5 = (B) this.f7924c.get(size);
                if (b5 != null) {
                    int i8 = b5.f7853c;
                    if (i8 >= i7) {
                        b5.A(-i6, z5);
                    } else if (i8 >= i5) {
                        b5.b(8);
                        A(size);
                    }
                }
            }
        }

        void x(g gVar, g gVar2, boolean z5) {
            c();
            i().h(gVar, gVar2, z5);
        }

        void y(View view) {
            B f02 = RecyclerView.f0(view);
            f02.f7864n = null;
            f02.f7865o = false;
            f02.e();
            C(f02);
        }

        void z() {
            for (int size = this.f7924c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.f7924c.clear();
            if (RecyclerView.f7767d2) {
                RecyclerView.this.f7780I1.b();
            }
        }
    }

    public interface v {
    }

    private class w extends i {
        w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            RecyclerView.this.o(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f7781J1.f7952g = true;
            recyclerView.O0(true);
            if (RecyclerView.this.f7807d.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }
    }

    public static abstract class x {

        /* renamed from: b, reason: collision with root package name */
        private RecyclerView f7932b;

        /* renamed from: c, reason: collision with root package name */
        private o f7933c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f7934d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f7935e;

        /* renamed from: f, reason: collision with root package name */
        private View f7936f;

        /* renamed from: h, reason: collision with root package name */
        private boolean f7938h;

        /* renamed from: a, reason: collision with root package name */
        private int f7931a = -1;

        /* renamed from: g, reason: collision with root package name */
        private final a f7937g = new a(0, 0);

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private int f7939a;

            /* renamed from: b, reason: collision with root package name */
            private int f7940b;

            /* renamed from: c, reason: collision with root package name */
            private int f7941c;

            /* renamed from: d, reason: collision with root package name */
            private int f7942d;

            /* renamed from: e, reason: collision with root package name */
            private Interpolator f7943e;

            /* renamed from: f, reason: collision with root package name */
            private boolean f7944f;

            /* renamed from: g, reason: collision with root package name */
            private int f7945g;

            public a(int i5, int i6) {
                this(i5, i6, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f7943e != null && this.f7941c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f7941c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f7942d >= 0;
            }

            public void b(int i5) {
                this.f7942d = i5;
            }

            void c(RecyclerView recyclerView) {
                int i5 = this.f7942d;
                if (i5 >= 0) {
                    this.f7942d = -1;
                    recyclerView.v0(i5);
                    this.f7944f = false;
                } else {
                    if (!this.f7944f) {
                        this.f7945g = 0;
                        return;
                    }
                    e();
                    recyclerView.f7778G1.f(this.f7939a, this.f7940b, this.f7941c, this.f7943e);
                    int i6 = this.f7945g + 1;
                    this.f7945g = i6;
                    if (i6 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f7944f = false;
                }
            }

            public void d(int i5, int i6, int i7, Interpolator interpolator) {
                this.f7939a = i5;
                this.f7940b = i6;
                this.f7941c = i7;
                this.f7943e = interpolator;
                this.f7944f = true;
            }

            public a(int i5, int i6, int i7, Interpolator interpolator) {
                this.f7942d = -1;
                this.f7944f = false;
                this.f7945g = 0;
                this.f7939a = i5;
                this.f7940b = i6;
                this.f7941c = i7;
                this.f7943e = interpolator;
            }
        }

        public interface b {
            PointF c(int i5);
        }

        public PointF a(int i5) {
            Object e5 = e();
            if (e5 instanceof b) {
                return ((b) e5).c(i5);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i5) {
            return this.f7932b.f7834v.H(i5);
        }

        public int c() {
            return this.f7932b.f7834v.O();
        }

        public int d(View view) {
            return this.f7932b.d0(view);
        }

        public o e() {
            return this.f7933c;
        }

        public int f() {
            return this.f7931a;
        }

        public boolean g() {
            return this.f7934d;
        }

        public boolean h() {
            return this.f7935e;
        }

        protected void i(PointF pointF) {
            float f5 = pointF.x;
            float f6 = pointF.y;
            float sqrt = (float) Math.sqrt((f5 * f5) + (f6 * f6));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        void j(int i5, int i6) {
            PointF a5;
            RecyclerView recyclerView = this.f7932b;
            if (this.f7931a == -1 || recyclerView == null) {
                r();
            }
            if (this.f7934d && this.f7936f == null && this.f7933c != null && (a5 = a(this.f7931a)) != null) {
                float f5 = a5.x;
                if (f5 != 0.0f || a5.y != 0.0f) {
                    recyclerView.f1((int) Math.signum(f5), (int) Math.signum(a5.y), null);
                }
            }
            this.f7934d = false;
            View view = this.f7936f;
            if (view != null) {
                if (d(view) == this.f7931a) {
                    o(this.f7936f, recyclerView.f7781J1, this.f7937g);
                    this.f7937g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f7936f = null;
                }
            }
            if (this.f7935e) {
                l(i5, i6, recyclerView.f7781J1, this.f7937g);
                boolean a6 = this.f7937g.a();
                this.f7937g.c(recyclerView);
                if (a6 && this.f7935e) {
                    this.f7934d = true;
                    recyclerView.f7778G1.e();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f7936f = view;
            }
        }

        protected abstract void l(int i5, int i6, y yVar, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, y yVar, a aVar);

        public void p(int i5) {
            this.f7931a = i5;
        }

        void q(RecyclerView recyclerView, o oVar) {
            recyclerView.f7778G1.g();
            if (this.f7938h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f7932b = recyclerView;
            this.f7933c = oVar;
            int i5 = this.f7931a;
            if (i5 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f7781J1.f7946a = i5;
            this.f7935e = true;
            this.f7934d = true;
            this.f7936f = b(f());
            m();
            this.f7932b.f7778G1.e();
            this.f7938h = true;
        }

        protected final void r() {
            if (this.f7935e) {
                this.f7935e = false;
                n();
                this.f7932b.f7781J1.f7946a = -1;
                this.f7936f = null;
                this.f7931a = -1;
                this.f7934d = false;
                this.f7933c.j1(this);
                this.f7933c = null;
                this.f7932b = null;
            }
        }
    }

    public static class y {

        /* renamed from: b, reason: collision with root package name */
        private SparseArray f7947b;

        /* renamed from: m, reason: collision with root package name */
        int f7958m;

        /* renamed from: n, reason: collision with root package name */
        long f7959n;

        /* renamed from: o, reason: collision with root package name */
        int f7960o;

        /* renamed from: p, reason: collision with root package name */
        int f7961p;

        /* renamed from: q, reason: collision with root package name */
        int f7962q;

        /* renamed from: a, reason: collision with root package name */
        int f7946a = -1;

        /* renamed from: c, reason: collision with root package name */
        int f7948c = 0;

        /* renamed from: d, reason: collision with root package name */
        int f7949d = 0;

        /* renamed from: e, reason: collision with root package name */
        int f7950e = 1;

        /* renamed from: f, reason: collision with root package name */
        int f7951f = 0;

        /* renamed from: g, reason: collision with root package name */
        boolean f7952g = false;

        /* renamed from: h, reason: collision with root package name */
        boolean f7953h = false;

        /* renamed from: i, reason: collision with root package name */
        boolean f7954i = false;

        /* renamed from: j, reason: collision with root package name */
        boolean f7955j = false;

        /* renamed from: k, reason: collision with root package name */
        boolean f7956k = false;

        /* renamed from: l, reason: collision with root package name */
        boolean f7957l = false;

        void a(int i5) {
            if ((this.f7950e & i5) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i5) + " but it is " + Integer.toBinaryString(this.f7950e));
        }

        public int b() {
            return this.f7953h ? this.f7948c - this.f7949d : this.f7951f;
        }

        public int c() {
            return this.f7946a;
        }

        public boolean d() {
            return this.f7946a != -1;
        }

        public boolean e() {
            return this.f7953h;
        }

        void f(g gVar) {
            this.f7950e = 1;
            this.f7951f = gVar.c();
            this.f7953h = false;
            this.f7954i = false;
            this.f7955j = false;
        }

        public boolean g() {
            return this.f7957l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f7946a + ", mData=" + this.f7947b + ", mItemCount=" + this.f7951f + ", mIsMeasuring=" + this.f7955j + ", mPreviousLayoutItemCount=" + this.f7948c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f7949d + ", mStructureChanged=" + this.f7952g + ", mInPreLayout=" + this.f7953h + ", mRunSimpleAnimations=" + this.f7956k + ", mRunPredictiveAnimations=" + this.f7957l + '}';
        }
    }

    public static abstract class z {
    }

    static {
        int i5 = Build.VERSION.SDK_INT;
        f7764a2 = false;
        f7765b2 = i5 >= 23;
        f7766c2 = true;
        f7767d2 = true;
        f7768e2 = false;
        f7769f2 = false;
        Class cls = Integer.TYPE;
        f7770g2 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f7771h2 = new c();
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B0.a.f79a);
    }

    private void A() {
        int i5 = this.f7810e1;
        this.f7810e1 = 0;
        if (i5 == 0 || !s0()) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain();
        obtain.setEventType(2048);
        AbstractC0402b.b(obtain, i5);
        sendAccessibilityEventUnchecked(obtain);
    }

    private void C() {
        this.f7781J1.a(1);
        Q(this.f7781J1);
        this.f7781J1.f7955j = false;
        p1();
        this.f7811f.f();
        F0();
        N0();
        c1();
        y yVar = this.f7781J1;
        yVar.f7954i = yVar.f7956k && this.f7785N1;
        this.f7785N1 = false;
        this.f7784M1 = false;
        yVar.f7953h = yVar.f7957l;
        yVar.f7951f = this.f7823l.c();
        U(this.f7789R1);
        if (this.f7781J1.f7956k) {
            int g5 = this.f7809e.g();
            for (int i5 = 0; i5 < g5; i5++) {
                B f02 = f0(this.f7809e.f(i5));
                if (!f02.J() && (!f02.t() || this.f7823l.g())) {
                    this.f7811f.e(f02, this.f7830r1.t(this.f7781J1, f02, l.e(f02), f02.o()));
                    if (this.f7781J1.f7954i && f02.y() && !f02.v() && !f02.J() && !f02.t()) {
                        this.f7811f.c(c0(f02), f02);
                    }
                }
            }
        }
        if (this.f7781J1.f7957l) {
            d1();
            y yVar2 = this.f7781J1;
            boolean z5 = yVar2.f7952g;
            yVar2.f7952g = false;
            this.f7834v.b1(this.f7803b, yVar2);
            this.f7781J1.f7952g = z5;
            for (int i6 = 0; i6 < this.f7809e.g(); i6++) {
                B f03 = f0(this.f7809e.f(i6));
                if (!f03.J() && !this.f7811f.i(f03)) {
                    int e5 = l.e(f03);
                    boolean p5 = f03.p(8192);
                    if (!p5) {
                        e5 |= Utils.CONTINUOUS_EVENT;
                    }
                    l.b t5 = this.f7830r1.t(this.f7781J1, f03, e5, f03.o());
                    if (p5) {
                        Q0(f03, t5);
                    } else {
                        this.f7811f.a(f03, t5);
                    }
                }
            }
            s();
        } else {
            s();
        }
        G0();
        r1(false);
        this.f7781J1.f7950e = 2;
    }

    private void D() {
        p1();
        F0();
        this.f7781J1.a(6);
        this.f7807d.j();
        this.f7781J1.f7951f = this.f7823l.c();
        y yVar = this.f7781J1;
        yVar.f7949d = 0;
        yVar.f7953h = false;
        this.f7834v.b1(this.f7803b, yVar);
        y yVar2 = this.f7781J1;
        yVar2.f7952g = false;
        this.f7805c = null;
        yVar2.f7956k = yVar2.f7956k && this.f7830r1 != null;
        yVar2.f7950e = 4;
        G0();
        r1(false);
    }

    private void E() {
        RecyclerView recyclerView;
        this.f7781J1.a(4);
        p1();
        F0();
        y yVar = this.f7781J1;
        yVar.f7950e = 1;
        if (yVar.f7956k) {
            for (int g5 = this.f7809e.g() - 1; g5 >= 0; g5--) {
                B f02 = f0(this.f7809e.f(g5));
                if (!f02.J()) {
                    long c02 = c0(f02);
                    l.b s5 = this.f7830r1.s(this.f7781J1, f02);
                    B g6 = this.f7811f.g(c02);
                    if (g6 == null || g6.J()) {
                        this.f7811f.d(f02, s5);
                    } else {
                        boolean h5 = this.f7811f.h(g6);
                        boolean h6 = this.f7811f.h(f02);
                        if (h5 && g6 == f02) {
                            this.f7811f.d(f02, s5);
                        } else {
                            l.b n5 = this.f7811f.n(g6);
                            this.f7811f.d(f02, s5);
                            l.b m5 = this.f7811f.m(f02);
                            if (n5 == null) {
                                k0(c02, f02, g6);
                            } else {
                                m(g6, f02, n5, m5, h5, h6);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f7811f.o(recyclerView.f7799Y1);
        } else {
            recyclerView = this;
        }
        recyclerView.f7834v.p1(recyclerView.f7803b);
        y yVar2 = recyclerView.f7781J1;
        yVar2.f7948c = yVar2.f7951f;
        recyclerView.f7818i1 = false;
        recyclerView.f7820j1 = false;
        yVar2.f7956k = false;
        yVar2.f7957l = false;
        recyclerView.f7834v.f7895h = false;
        ArrayList arrayList = recyclerView.f7803b.f7923b;
        if (arrayList != null) {
            arrayList.clear();
        }
        o oVar = recyclerView.f7834v;
        if (oVar.f7901n) {
            oVar.f7900m = 0;
            oVar.f7901n = false;
            recyclerView.f7803b.K();
        }
        recyclerView.f7834v.c1(recyclerView.f7781J1);
        G0();
        r1(false);
        recyclerView.f7811f.f();
        int[] iArr = recyclerView.f7789R1;
        if (x(iArr[0], iArr[1])) {
            I(0, 0);
        }
        R0();
        a1();
    }

    private void I0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f7832t1) {
            int i5 = actionIndex == 0 ? 1 : 0;
            this.f7832t1 = motionEvent.getPointerId(i5);
            int x5 = (int) (motionEvent.getX(i5) + 0.5f);
            this.f7839x1 = x5;
            this.f7835v1 = x5;
            int y5 = (int) (motionEvent.getY(i5) + 0.5f);
            this.f7841y1 = y5;
            this.f7837w1 = y5;
        }
    }

    private boolean K(MotionEvent motionEvent) {
        r rVar = this.f7840y;
        if (rVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return T(motionEvent);
        }
        rVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f7840y = null;
        }
        return true;
    }

    private boolean M0() {
        return this.f7830r1 != null && this.f7834v.P1();
    }

    private void N0() {
        boolean z5;
        if (this.f7818i1) {
            this.f7807d.u();
            if (this.f7820j1) {
                this.f7834v.W0(this);
            }
        }
        if (M0()) {
            this.f7807d.s();
        } else {
            this.f7807d.j();
        }
        boolean z6 = this.f7784M1 || this.f7785N1;
        this.f7781J1.f7956k = this.f7800Z0 && this.f7830r1 != null && ((z5 = this.f7818i1) || z6 || this.f7834v.f7895h) && (!z5 || this.f7823l.g());
        y yVar = this.f7781J1;
        yVar.f7957l = yVar.f7956k && z6 && !this.f7818i1 && M0();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void P0(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.M()
            android.widget.EdgeEffect r3 = r6.f7826n1
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
            androidx.core.widget.d.c(r3, r4, r9)
        L1f:
            r9 = 1
            goto L3c
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L3b
            r6.N()
            android.widget.EdgeEffect r3 = r6.f7828p1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.d.c(r3, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L56
            r6.O()
            android.widget.EdgeEffect r9 = r6.f7827o1
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            androidx.core.widget.d.c(r9, r0, r7)
            goto L72
        L56:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L71
            r6.L()
            android.widget.EdgeEffect r9 = r6.f7829q1
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            androidx.core.widget.d.c(r9, r3, r0)
            goto L72
        L71:
            r1 = r9
        L72:
            if (r1 != 0) goto L7e
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L7e
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7d
            goto L7e
        L7d:
            return
        L7e:
            W.X.f0(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.P0(float, float, float, float):void");
    }

    private void R0() {
        View findViewById;
        if (!this.f7777F1 || this.f7823l == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f7769f2 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f7809e.n(focusedChild)) {
                    return;
                }
            } else if (this.f7809e.g() == 0) {
                requestFocus();
                return;
            }
        }
        View view = null;
        B Y5 = (this.f7781J1.f7959n == -1 || !this.f7823l.g()) ? null : Y(this.f7781J1.f7959n);
        if (Y5 != null && !this.f7809e.n(Y5.f7851a) && Y5.f7851a.hasFocusable()) {
            view = Y5.f7851a;
        } else if (this.f7809e.g() > 0) {
            view = W();
        }
        if (view != null) {
            int i5 = this.f7781J1.f7960o;
            if (i5 != -1 && (findViewById = view.findViewById(i5)) != null && findViewById.isFocusable()) {
                view = findViewById;
            }
            view.requestFocus();
        }
    }

    private void S0() {
        boolean z5;
        EdgeEffect edgeEffect = this.f7826n1;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z5 = this.f7826n1.isFinished();
        } else {
            z5 = false;
        }
        EdgeEffect edgeEffect2 = this.f7827o1;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z5 |= this.f7827o1.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f7828p1;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z5 |= this.f7828p1.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f7829q1;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z5 |= this.f7829q1.isFinished();
        }
        if (z5) {
            X.f0(this);
        }
    }

    private boolean T(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f7838x.size();
        for (int i5 = 0; i5 < size; i5++) {
            r rVar = (r) this.f7838x.get(i5);
            if (rVar.b(this, motionEvent) && action != 3) {
                this.f7840y = rVar;
                return true;
            }
        }
        return false;
    }

    private void U(int[] iArr) {
        int g5 = this.f7809e.g();
        if (g5 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MIN_VALUE;
        for (int i7 = 0; i7 < g5; i7++) {
            B f02 = f0(this.f7809e.f(i7));
            if (!f02.J()) {
                int m5 = f02.m();
                if (m5 < i5) {
                    i5 = m5;
                }
                if (m5 > i6) {
                    i6 = m5;
                }
            }
        }
        iArr[0] = i5;
        iArr[1] = i6;
    }

    static RecyclerView V(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            RecyclerView V5 = V(viewGroup.getChildAt(i5));
            if (V5 != null) {
                return V5;
            }
        }
        return null;
    }

    private View W() {
        B X5;
        y yVar = this.f7781J1;
        int i5 = yVar.f7958m;
        if (i5 == -1) {
            i5 = 0;
        }
        int b5 = yVar.b();
        for (int i6 = i5; i6 < b5; i6++) {
            B X6 = X(i6);
            if (X6 == null) {
                break;
            }
            if (X6.f7851a.hasFocusable()) {
                return X6.f7851a;
            }
        }
        int min = Math.min(b5, i5);
        do {
            min--;
            if (min < 0 || (X5 = X(min)) == null) {
                return null;
            }
        } while (!X5.f7851a.hasFocusable());
        return X5.f7851a;
    }

    private void Z0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f7817i.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof p) {
            p pVar = (p) layoutParams;
            if (!pVar.f7914c) {
                Rect rect = pVar.f7913b;
                Rect rect2 = this.f7817i;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f7817i);
            offsetRectIntoDescendantCoords(view, this.f7817i);
        }
        this.f7834v.w1(this, view, this.f7817i, !this.f7800Z0, view2 == null);
    }

    private void a1() {
        y yVar = this.f7781J1;
        yVar.f7959n = -1L;
        yVar.f7958m = -1;
        yVar.f7960o = -1;
    }

    private void b1() {
        VelocityTracker velocityTracker = this.f7833u1;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        s1(0);
        S0();
    }

    private void c1() {
        View focusedChild = (this.f7777F1 && hasFocus() && this.f7823l != null) ? getFocusedChild() : null;
        B S5 = focusedChild != null ? S(focusedChild) : null;
        if (S5 == null) {
            a1();
            return;
        }
        this.f7781J1.f7959n = this.f7823l.g() ? S5.k() : -1L;
        this.f7781J1.f7958m = this.f7818i1 ? -1 : S5.v() ? S5.f7854d : S5.j();
        this.f7781J1.f7960o = h0(S5.f7851a);
    }

    static B f0(View view) {
        if (view == null) {
            return null;
        }
        return ((p) view.getLayoutParams()).f7912a;
    }

    private void g(B b5) {
        View view = b5.f7851a;
        boolean z5 = view.getParent() == this;
        this.f7803b.J(e0(view));
        if (b5.x()) {
            this.f7809e.c(view, -1, view.getLayoutParams(), true);
        } else if (z5) {
            this.f7809e.k(view);
        } else {
            this.f7809e.b(view, true);
        }
    }

    static void g0(View view, Rect rect) {
        p pVar = (p) view.getLayoutParams();
        Rect rect2 = pVar.f7913b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
    }

    private C getScrollingChildHelper() {
        if (this.f7790S1 == null) {
            this.f7790S1 = new C(this);
        }
        return this.f7790S1;
    }

    private int h0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private void h1(g gVar, boolean z5, boolean z6) {
        g gVar2 = this.f7823l;
        if (gVar2 != null) {
            gVar2.t(this.f7801a);
            this.f7823l.m(this);
        }
        if (!z5 || z6) {
            T0();
        }
        this.f7807d.u();
        g gVar3 = this.f7823l;
        this.f7823l = gVar;
        if (gVar != null) {
            gVar.r(this.f7801a);
            gVar.i(this);
        }
        o oVar = this.f7834v;
        if (oVar != null) {
            oVar.I0(gVar3, this.f7823l);
        }
        this.f7803b.x(gVar3, this.f7823l, z5);
        this.f7781J1.f7952g = true;
    }

    private String i0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void k0(long j5, B b5, B b6) {
        int g5 = this.f7809e.g();
        for (int i5 = 0; i5 < g5; i5++) {
            B f02 = f0(this.f7809e.f(i5));
            if (f02 != b5 && c0(f02) == j5) {
                g gVar = this.f7823l;
                if (gVar == null || !gVar.g()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + f02 + " \n View Holder 2:" + b5 + P());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + f02 + " \n View Holder 2:" + b5 + P());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + b6 + " cannot be found but it is necessary for " + b5 + P());
    }

    private void m(B b5, B b6, l.b bVar, l.b bVar2, boolean z5, boolean z6) {
        b5.G(false);
        if (z5) {
            g(b5);
        }
        if (b5 != b6) {
            if (z6) {
                g(b6);
            }
            b5.f7858h = b6;
            g(b5);
            this.f7803b.J(b5);
            b6.G(false);
            b6.f7859i = b5;
        }
        if (this.f7830r1.b(b5, b6, bVar, bVar2)) {
            L0();
        }
    }

    private boolean m0() {
        int g5 = this.f7809e.g();
        for (int i5 = 0; i5 < g5; i5++) {
            B f02 = f0(this.f7809e.f(i5));
            if (f02 != null && !f02.J() && f02.y()) {
                return true;
            }
        }
        return false;
    }

    private void o0() {
        if (X.B(this) == 0) {
            X.z0(this, 8);
        }
    }

    private void p0() {
        this.f7809e = new b(new e());
    }

    private void q() {
        b1();
        setScrollState(0);
    }

    static void r(B b5) {
        WeakReference weakReference = b5.f7852b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == b5.f7851a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            b5.f7852b = null;
        }
    }

    private boolean u0(View view, View view2, int i5) {
        int i6;
        if (view2 == null || view2 == this || R(view2) == null) {
            return false;
        }
        if (view == null || R(view) == null) {
            return true;
        }
        this.f7817i.set(0, 0, view.getWidth(), view.getHeight());
        this.f7819j.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f7817i);
        offsetDescendantRectToMyCoords(view2, this.f7819j);
        char c5 = 65535;
        int i7 = this.f7834v.d0() == 1 ? -1 : 1;
        Rect rect = this.f7817i;
        int i8 = rect.left;
        Rect rect2 = this.f7819j;
        int i9 = rect2.left;
        if ((i8 < i9 || rect.right <= i9) && rect.right < rect2.right) {
            i6 = 1;
        } else {
            int i10 = rect.right;
            int i11 = rect2.right;
            i6 = ((i10 > i11 || i8 >= i11) && i8 > i9) ? -1 : 0;
        }
        int i12 = rect.top;
        int i13 = rect2.top;
        if ((i12 < i13 || rect.bottom <= i13) && rect.bottom < rect2.bottom) {
            c5 = 1;
        } else {
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            if ((i14 <= i15 && i12 < i15) || i12 <= i13) {
                c5 = 0;
            }
        }
        if (i5 == 1) {
            return c5 < 0 || (c5 == 0 && i6 * i7 <= 0);
        }
        if (i5 == 2) {
            return c5 > 0 || (c5 == 0 && i6 * i7 >= 0);
        }
        if (i5 == 17) {
            return i6 < 0;
        }
        if (i5 == 33) {
            return c5 < 0;
        }
        if (i5 == 66) {
            return i6 > 0;
        }
        if (i5 == 130) {
            return c5 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i5 + P());
    }

    private void u1() {
        this.f7778G1.g();
        o oVar = this.f7834v;
        if (oVar != null) {
            oVar.O1();
        }
    }

    private void v(Context context, String str, AttributeSet attributeSet, int i5, int i6) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            String i02 = i0(context, trim);
            try {
                Class<? extends U> asSubclass = Class.forName(i02, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(o.class);
                try {
                    constructor = asSubclass.getConstructor(f7770g2);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i5), Integer.valueOf(i6)};
                } catch (NoSuchMethodException e5) {
                    objArr = null;
                    try {
                        constructor = asSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e6) {
                        e6.initCause(e5);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + i02, e6);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((o) constructor.newInstance(objArr));
            } catch (ClassCastException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + i02, e7);
            } catch (ClassNotFoundException e8) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + i02, e8);
            } catch (IllegalAccessException e9) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + i02, e9);
            } catch (InstantiationException e10) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + i02, e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + i02, e11);
            }
        }
    }

    private boolean x(int i5, int i6) {
        U(this.f7789R1);
        int[] iArr = this.f7789R1;
        return (iArr[0] == i5 && iArr[1] == i6) ? false : true;
    }

    void A0(int i5, int i6) {
        int j5 = this.f7809e.j();
        for (int i7 = 0; i7 < j5; i7++) {
            B f02 = f0(this.f7809e.i(i7));
            if (f02 != null && !f02.J() && f02.f7853c >= i5) {
                f02.A(i6, false);
                this.f7781J1.f7952g = true;
            }
        }
        this.f7803b.u(i5, i6);
        requestLayout();
    }

    void B() {
        if (this.f7823l == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f7834v == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        y yVar = this.f7781J1;
        yVar.f7955j = false;
        if (yVar.f7950e == 1) {
            C();
            this.f7834v.D1(this);
            D();
        } else if (!this.f7807d.q() && this.f7834v.s0() == getWidth() && this.f7834v.b0() == getHeight()) {
            this.f7834v.D1(this);
        } else {
            this.f7834v.D1(this);
            D();
        }
        E();
    }

    void B0(int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int j5 = this.f7809e.j();
        if (i5 < i6) {
            i9 = -1;
            i8 = i5;
            i7 = i6;
        } else {
            i7 = i5;
            i8 = i6;
            i9 = 1;
        }
        for (int i11 = 0; i11 < j5; i11++) {
            B f02 = f0(this.f7809e.i(i11));
            if (f02 != null && (i10 = f02.f7853c) >= i8 && i10 <= i7) {
                if (i10 == i5) {
                    f02.A(i6 - i5, false);
                } else {
                    f02.A(i9, false);
                }
                this.f7781J1.f7952g = true;
            }
        }
        this.f7803b.v(i5, i6);
        requestLayout();
    }

    void C0(int i5, int i6, boolean z5) {
        int i7 = i5 + i6;
        int j5 = this.f7809e.j();
        for (int i8 = 0; i8 < j5; i8++) {
            B f02 = f0(this.f7809e.i(i8));
            if (f02 != null && !f02.J()) {
                int i9 = f02.f7853c;
                if (i9 >= i7) {
                    f02.A(-i6, z5);
                    this.f7781J1.f7952g = true;
                } else if (i9 >= i5) {
                    f02.i(i5 - 1, -i6, z5);
                    this.f7781J1.f7952g = true;
                }
            }
        }
        this.f7803b.w(i5, i6, z5);
        requestLayout();
    }

    public void D0(View view) {
    }

    public void E0(View view) {
    }

    public boolean F(int i5, int i6, int[] iArr, int[] iArr2, int i7) {
        return getScrollingChildHelper().d(i5, i6, iArr, iArr2, i7);
    }

    void F0() {
        this.f7822k1++;
    }

    public final void G(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        getScrollingChildHelper().e(i5, i6, i7, i8, iArr, i9, iArr2);
    }

    void G0() {
        H0(true);
    }

    void H(int i5) {
        o oVar = this.f7834v;
        if (oVar != null) {
            oVar.i1(i5);
        }
        J0(i5);
        s sVar = this.f7782K1;
        if (sVar != null) {
            sVar.a(this, i5);
        }
        List list = this.f7783L1;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((s) this.f7783L1.get(size)).a(this, i5);
            }
        }
    }

    void H0(boolean z5) {
        int i5 = this.f7822k1 - 1;
        this.f7822k1 = i5;
        if (i5 < 1) {
            this.f7822k1 = 0;
            if (z5) {
                A();
                J();
            }
        }
    }

    void I(int i5, int i6) {
        this.f7824l1++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i5, scrollY - i6);
        K0(i5, i6);
        s sVar = this.f7782K1;
        if (sVar != null) {
            sVar.b(this, i5, i6);
        }
        List list = this.f7783L1;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((s) this.f7783L1.get(size)).b(this, i5, i6);
            }
        }
        this.f7824l1--;
    }

    void J() {
        int i5;
        for (int size = this.f7795W1.size() - 1; size >= 0; size--) {
            B b5 = (B) this.f7795W1.get(size);
            if (b5.f7851a.getParent() == this && !b5.J() && (i5 = b5.f7867q) != -1) {
                X.x0(b5.f7851a, i5);
                b5.f7867q = -1;
            }
        }
        this.f7795W1.clear();
    }

    public void J0(int i5) {
    }

    public void K0(int i5, int i6) {
    }

    void L() {
        if (this.f7829q1 != null) {
            return;
        }
        EdgeEffect a5 = this.f7825m1.a(this, 3);
        this.f7829q1 = a5;
        if (this.f7813g) {
            a5.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a5.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void L0() {
        if (this.f7787P1 || !this.f7794W0) {
            return;
        }
        X.g0(this, this.f7797X1);
        this.f7787P1 = true;
    }

    void M() {
        if (this.f7826n1 != null) {
            return;
        }
        EdgeEffect a5 = this.f7825m1.a(this, 0);
        this.f7826n1 = a5;
        if (this.f7813g) {
            a5.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a5.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void N() {
        if (this.f7828p1 != null) {
            return;
        }
        EdgeEffect a5 = this.f7825m1.a(this, 2);
        this.f7828p1 = a5;
        if (this.f7813g) {
            a5.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a5.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void O() {
        if (this.f7827o1 != null) {
            return;
        }
        EdgeEffect a5 = this.f7825m1.a(this, 1);
        this.f7827o1 = a5;
        if (this.f7813g) {
            a5.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a5.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void O0(boolean z5) {
        this.f7820j1 = z5 | this.f7820j1;
        this.f7818i1 = true;
        x0();
    }

    String P() {
        return " " + super.toString() + ", adapter:" + this.f7823l + ", layout:" + this.f7834v + ", context:" + getContext();
    }

    final void Q(y yVar) {
        if (getScrollState() != 2) {
            yVar.f7961p = 0;
            yVar.f7962q = 0;
        } else {
            OverScroller overScroller = this.f7778G1.f7845c;
            yVar.f7961p = overScroller.getFinalX() - overScroller.getCurrX();
            yVar.f7962q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void Q0(B b5, l.b bVar) {
        b5.F(0, 8192);
        if (this.f7781J1.f7954i && b5.y() && !b5.v() && !b5.J()) {
            this.f7811f.c(c0(b5), b5);
        }
        this.f7811f.e(b5, bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View R(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L14
            if (r0 == r2) goto L14
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L14
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L14:
            if (r0 != r2) goto L17
            return r3
        L17:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.R(android.view.View):android.view.View");
    }

    public B S(View view) {
        View R5 = R(view);
        if (R5 == null) {
            return null;
        }
        return e0(R5);
    }

    void T0() {
        l lVar = this.f7830r1;
        if (lVar != null) {
            lVar.k();
        }
        o oVar = this.f7834v;
        if (oVar != null) {
            oVar.o1(this.f7803b);
            this.f7834v.p1(this.f7803b);
        }
        this.f7803b.c();
    }

    boolean U0(View view) {
        p1();
        boolean r5 = this.f7809e.r(view);
        if (r5) {
            B f02 = f0(view);
            this.f7803b.J(f02);
            this.f7803b.C(f02);
        }
        r1(!r5);
        return r5;
    }

    public void V0(n nVar) {
        o oVar = this.f7834v;
        if (oVar != null) {
            oVar.l("Cannot remove item decoration during a scroll  or layout");
        }
        this.f7836w.remove(nVar);
        if (this.f7836w.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        w0();
        requestLayout();
    }

    public void W0(r rVar) {
        this.f7838x.remove(rVar);
        if (this.f7840y == rVar) {
            this.f7840y = null;
        }
    }

    public B X(int i5) {
        B b5 = null;
        if (this.f7818i1) {
            return null;
        }
        int j5 = this.f7809e.j();
        for (int i6 = 0; i6 < j5; i6++) {
            B f02 = f0(this.f7809e.i(i6));
            if (f02 != null && !f02.v() && b0(f02) == i5) {
                if (!this.f7809e.n(f02.f7851a)) {
                    return f02;
                }
                b5 = f02;
            }
        }
        return b5;
    }

    public void X0(s sVar) {
        List list = this.f7783L1;
        if (list != null) {
            list.remove(sVar);
        }
    }

    public B Y(long j5) {
        g gVar = this.f7823l;
        B b5 = null;
        if (gVar != null && gVar.g()) {
            int j6 = this.f7809e.j();
            for (int i5 = 0; i5 < j6; i5++) {
                B f02 = f0(this.f7809e.i(i5));
                if (f02 != null && !f02.v() && f02.k() == j5) {
                    if (!this.f7809e.n(f02.f7851a)) {
                        return f02;
                    }
                    b5 = f02;
                }
            }
        }
        return b5;
    }

    void Y0() {
        B b5;
        int g5 = this.f7809e.g();
        for (int i5 = 0; i5 < g5; i5++) {
            View f5 = this.f7809e.f(i5);
            B e02 = e0(f5);
            if (e02 != null && (b5 = e02.f7859i) != null) {
                View view = b5.f7851a;
                int left = f5.getLeft();
                int top = f5.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.recyclerview.widget.RecyclerView.B Z(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.b r0 = r5.f7809e
            int r0 = r0.j()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.b r3 = r5.f7809e
            android.view.View r3 = r3.i(r2)
            androidx.recyclerview.widget.RecyclerView$B r3 = f0(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.v()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.f7853c
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.m()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.b r1 = r5.f7809e
            android.view.View r4 = r3.f7851a
            boolean r1 = r1.n(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.Z(int, boolean):androidx.recyclerview.widget.RecyclerView$B");
    }

    void a(int i5, int i6) {
        if (i5 < 0) {
            M();
            if (this.f7826n1.isFinished()) {
                this.f7826n1.onAbsorb(-i5);
            }
        } else if (i5 > 0) {
            N();
            if (this.f7828p1.isFinished()) {
                this.f7828p1.onAbsorb(i5);
            }
        }
        if (i6 < 0) {
            O();
            if (this.f7827o1.isFinished()) {
                this.f7827o1.onAbsorb(-i6);
            }
        } else if (i6 > 0) {
            L();
            if (this.f7829q1.isFinished()) {
                this.f7829q1.onAbsorb(i6);
            }
        }
        if (i5 == 0 && i6 == 0) {
            return;
        }
        X.f0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean a0(int i5, int i6) {
        o oVar = this.f7834v;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f7806c1) {
            return false;
        }
        int p5 = oVar.p();
        boolean q5 = this.f7834v.q();
        if (p5 == 0 || Math.abs(i5) < this.f7773B1) {
            i5 = 0;
        }
        if (!q5 || Math.abs(i6) < this.f7773B1) {
            i6 = 0;
        }
        if (i5 == 0 && i6 == 0) {
            return false;
        }
        float f5 = i5;
        float f6 = i6;
        if (!dispatchNestedPreFling(f5, f6)) {
            boolean z5 = p5 != 0 || q5;
            dispatchNestedFling(f5, f6, z5);
            q qVar = this.f7772A1;
            if (qVar != null && qVar.a(i5, i6)) {
                return true;
            }
            if (z5) {
                if (q5) {
                    p5 = (p5 == true ? 1 : 0) | 2;
                }
                q1(p5, 1);
                int i7 = this.f7774C1;
                int max = Math.max(-i7, Math.min(i5, i7));
                int i8 = this.f7774C1;
                this.f7778G1.c(max, Math.max(-i8, Math.min(i6, i8)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i5, int i6) {
        o oVar = this.f7834v;
        if (oVar == null || !oVar.J0(this, arrayList, i5, i6)) {
            super.addFocusables(arrayList, i5, i6);
        }
    }

    int b0(B b5) {
        if (b5.p(524) || !b5.s()) {
            return -1;
        }
        return this.f7807d.e(b5.f7853c);
    }

    long c0(B b5) {
        return this.f7823l.g() ? b5.k() : b5.f7853c;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof p) && this.f7834v.r((p) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        o oVar = this.f7834v;
        if (oVar != null && oVar.p()) {
            return this.f7834v.v(this.f7781J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        o oVar = this.f7834v;
        if (oVar != null && oVar.p()) {
            return this.f7834v.w(this.f7781J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        o oVar = this.f7834v;
        if (oVar != null && oVar.p()) {
            return this.f7834v.x(this.f7781J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        o oVar = this.f7834v;
        if (oVar != null && oVar.q()) {
            return this.f7834v.y(this.f7781J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        o oVar = this.f7834v;
        if (oVar != null && oVar.q()) {
            return this.f7834v.z(this.f7781J1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        o oVar = this.f7834v;
        if (oVar != null && oVar.q()) {
            return this.f7834v.A(this.f7781J1);
        }
        return 0;
    }

    public int d0(View view) {
        B f02 = f0(view);
        if (f02 != null) {
            return f02.m();
        }
        return -1;
    }

    void d1() {
        int j5 = this.f7809e.j();
        for (int i5 = 0; i5 < j5; i5++) {
            B f02 = f0(this.f7809e.i(i5));
            if (!f02.J()) {
                f02.E();
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f5, float f6, boolean z5) {
        return getScrollingChildHelper().a(f5, f6, z5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f5, float f6) {
        return getScrollingChildHelper().b(f5, f6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i5, int i6, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i5, i6, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i5, int i6, int i7, int i8, int[] iArr) {
        return getScrollingChildHelper().f(i5, i6, i7, i8, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z5;
        super.draw(canvas);
        int size = this.f7836w.size();
        boolean z6 = false;
        for (int i5 = 0; i5 < size; i5++) {
            ((n) this.f7836w.get(i5)).i(canvas, this, this.f7781J1);
        }
        EdgeEffect edgeEffect = this.f7826n1;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z5 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f7813g ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f7826n1;
            z5 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f7827o1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f7813g) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f7827o1;
            z5 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f7828p1;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f7813g ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f7828p1;
            z5 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f7829q1;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f7813g) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f7829q1;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z6 = true;
            }
            z5 |= z6;
            canvas.restoreToCount(save4);
        }
        if ((z5 || this.f7830r1 == null || this.f7836w.size() <= 0 || !this.f7830r1.p()) ? z5 : true) {
            X.f0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j5) {
        return super.drawChild(canvas, view, j5);
    }

    public B e0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return f0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    boolean e1(int i5, int i6, MotionEvent motionEvent) {
        int i7;
        int i8;
        int i9;
        int i10;
        u();
        if (this.f7823l != null) {
            int[] iArr = this.f7793V1;
            iArr[0] = 0;
            iArr[1] = 0;
            f1(i5, i6, iArr);
            int[] iArr2 = this.f7793V1;
            int i11 = iArr2[0];
            int i12 = iArr2[1];
            i9 = i5 - i11;
            i10 = i6 - i12;
            i8 = i12;
            i7 = i11;
        } else {
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        if (!this.f7836w.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f7793V1;
        iArr3[0] = 0;
        iArr3[1] = 0;
        G(i7, i8, i9, i10, this.f7791T1, 0, iArr3);
        int[] iArr4 = this.f7793V1;
        int i13 = iArr4[0];
        int i14 = i9 - i13;
        int i15 = iArr4[1];
        int i16 = i10 - i15;
        boolean z5 = (i13 == 0 && i15 == 0) ? false : true;
        int i17 = this.f7839x1;
        int[] iArr5 = this.f7791T1;
        int i18 = iArr5[0];
        this.f7839x1 = i17 - i18;
        int i19 = this.f7841y1;
        int i20 = iArr5[1];
        this.f7841y1 = i19 - i20;
        int[] iArr6 = this.f7792U1;
        iArr6[0] = iArr6[0] + i18;
        iArr6[1] = iArr6[1] + i20;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !W.A.a(motionEvent, 8194)) {
                P0(motionEvent.getX(), i14, motionEvent.getY(), i16);
            }
            t(i5, i6);
        }
        if (i7 != 0 || i8 != 0) {
            I(i7, i8);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z5 && i7 == 0 && i8 == 0) ? false : true;
    }

    void f1(int i5, int i6, int[] iArr) {
        p1();
        F0();
        R.u.a("RV Scroll");
        Q(this.f7781J1);
        int A12 = i5 != 0 ? this.f7834v.A1(i5, this.f7803b, this.f7781J1) : 0;
        int C12 = i6 != 0 ? this.f7834v.C1(i6, this.f7803b, this.f7781J1) : 0;
        R.u.b();
        Y0();
        G0();
        r1(false);
        if (iArr != null) {
            iArr[0] = A12;
            iArr[1] = C12;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i5) {
        View view2;
        boolean z5;
        View U02 = this.f7834v.U0(view, i5);
        if (U02 != null) {
            return U02;
        }
        boolean z6 = (this.f7823l == null || this.f7834v == null || t0() || this.f7806c1) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z6 && (i5 == 2 || i5 == 1)) {
            if (this.f7834v.q()) {
                int i6 = i5 == 2 ? 130 : 33;
                z5 = focusFinder.findNextFocus(this, view, i6) == null;
                if (f7768e2) {
                    i5 = i6;
                }
            } else {
                z5 = false;
            }
            if (!z5 && this.f7834v.p()) {
                int i7 = (this.f7834v.d0() == 1) ^ (i5 == 2) ? 66 : 17;
                boolean z7 = focusFinder.findNextFocus(this, view, i7) == null;
                if (f7768e2) {
                    i5 = i7;
                }
                z5 = z7;
            }
            if (z5) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                this.f7834v.N0(view, i5, this.f7803b, this.f7781J1);
                r1(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i5);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i5);
            if (findNextFocus == null && z6) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                view2 = this.f7834v.N0(view, i5, this.f7803b, this.f7781J1);
                r1(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 == null || view2.hasFocusable()) {
            return u0(view, view2, i5) ? view2 : super.focusSearch(view, i5);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i5);
        }
        Z0(view2, null);
        return view;
    }

    public void g1(int i5) {
        if (this.f7806c1) {
            return;
        }
        t1();
        o oVar = this.f7834v;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.B1(i5);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        o oVar = this.f7834v;
        if (oVar != null) {
            return oVar.I();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        o oVar = this.f7834v;
        if (oVar != null) {
            return oVar.J(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public g getAdapter() {
        return this.f7823l;
    }

    @Override // android.view.View
    public int getBaseline() {
        o oVar = this.f7834v;
        return oVar != null ? oVar.L() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i5, int i6) {
        return super.getChildDrawingOrder(i5, i6);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f7813g;
    }

    public androidx.recyclerview.widget.l getCompatAccessibilityDelegate() {
        return this.f7788Q1;
    }

    @NonNull
    public k getEdgeEffectFactory() {
        return this.f7825m1;
    }

    public l getItemAnimator() {
        return this.f7830r1;
    }

    public int getItemDecorationCount() {
        return this.f7836w.size();
    }

    public o getLayoutManager() {
        return this.f7834v;
    }

    public int getMaxFlingVelocity() {
        return this.f7774C1;
    }

    public int getMinFlingVelocity() {
        return this.f7773B1;
    }

    long getNanoTime() {
        if (f7767d2) {
            return System.nanoTime();
        }
        return 0L;
    }

    public q getOnFlingListener() {
        return this.f7772A1;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f7777F1;
    }

    @NonNull
    public t getRecycledViewPool() {
        return this.f7803b.i();
    }

    public int getScrollState() {
        return this.f7831s1;
    }

    public void h(n nVar) {
        i(nVar, -1);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(n nVar, int i5) {
        o oVar = this.f7834v;
        if (oVar != null) {
            oVar.l("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f7836w.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i5 < 0) {
            this.f7836w.add(nVar);
        } else {
            this.f7836w.add(i5, nVar);
        }
        w0();
        requestLayout();
    }

    boolean i1(B b5, int i5) {
        if (!t0()) {
            X.x0(b5.f7851a, i5);
            return true;
        }
        b5.f7867q = i5;
        this.f7795W1.add(b5);
        return false;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f7794W0;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f7806c1;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(r rVar) {
        this.f7838x.add(rVar);
    }

    Rect j0(View view) {
        p pVar = (p) view.getLayoutParams();
        if (!pVar.f7914c) {
            return pVar.f7913b;
        }
        if (this.f7781J1.e() && (pVar.b() || pVar.d())) {
            return pVar.f7913b;
        }
        Rect rect = pVar.f7913b;
        rect.set(0, 0, 0, 0);
        int size = this.f7836w.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f7817i.set(0, 0, 0, 0);
            ((n) this.f7836w.get(i5)).e(this.f7817i, view, this, this.f7781J1);
            int i6 = rect.left;
            Rect rect2 = this.f7817i;
            rect.left = i6 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        pVar.f7914c = false;
        return rect;
    }

    boolean j1(AccessibilityEvent accessibilityEvent) {
        if (!t0()) {
            return false;
        }
        int a5 = accessibilityEvent != null ? AbstractC0402b.a(accessibilityEvent) : 0;
        this.f7810e1 |= a5 != 0 ? a5 : 0;
        return true;
    }

    public void k(s sVar) {
        if (this.f7783L1 == null) {
            this.f7783L1 = new ArrayList();
        }
        this.f7783L1.add(sVar);
    }

    public void k1(int i5, int i6) {
        l1(i5, i6, null);
    }

    void l(B b5, l.b bVar, l.b bVar2) {
        b5.G(false);
        if (this.f7830r1.a(b5, bVar, bVar2)) {
            L0();
        }
    }

    public boolean l0() {
        return !this.f7800Z0 || this.f7818i1 || this.f7807d.p();
    }

    public void l1(int i5, int i6, Interpolator interpolator) {
        m1(i5, i6, interpolator, Integer.MIN_VALUE);
    }

    public void m1(int i5, int i6, Interpolator interpolator, int i7) {
        n1(i5, i6, interpolator, i7, false);
    }

    void n(B b5, l.b bVar, l.b bVar2) {
        g(b5);
        b5.G(false);
        if (this.f7830r1.c(b5, bVar, bVar2)) {
            L0();
        }
    }

    void n0() {
        this.f7807d = new a(new f());
    }

    void n1(int i5, int i6, Interpolator interpolator, int i7, boolean z5) {
        o oVar = this.f7834v;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f7806c1) {
            return;
        }
        if (!oVar.p()) {
            i5 = 0;
        }
        if (!this.f7834v.q()) {
            i6 = 0;
        }
        if (i5 == 0 && i6 == 0) {
            return;
        }
        if (i7 != Integer.MIN_VALUE && i7 <= 0) {
            scrollBy(i5, i6);
            return;
        }
        if (z5) {
            int i8 = i5 != 0 ? 1 : 0;
            if (i6 != 0) {
                i8 |= 2;
            }
            q1(i8, 1);
        }
        this.f7778G1.f(i5, i6, i7, interpolator);
    }

    void o(String str) {
        if (t0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + P());
        }
        if (this.f7824l1 > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + P()));
        }
    }

    public void o1(int i5) {
        if (this.f7806c1) {
            return;
        }
        o oVar = this.f7834v;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.M1(this, this.f7781J1, i5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f7822k1 = r0
            r1 = 1
            r5.f7794W0 = r1
            boolean r2 = r5.f7800Z0
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            r5.f7800Z0 = r1
            androidx.recyclerview.widget.RecyclerView$o r1 = r5.f7834v
            if (r1 == 0) goto L1e
            r1.E(r5)
        L1e:
            r5.f7787P1 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.f7767d2
            if (r0 == 0) goto L61
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.e.f8123e
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.e r1 = (androidx.recyclerview.widget.e) r1
            r5.f7779H1 = r1
            if (r1 != 0) goto L5c
            androidx.recyclerview.widget.e r1 = new androidx.recyclerview.widget.e
            r1.<init>()
            r5.f7779H1 = r1
            android.view.Display r1 = W.X.v(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L4e
            if (r1 == 0) goto L4e
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L4e
            goto L50
        L4e:
            r1 = 1114636288(0x42700000, float:60.0)
        L50:
            androidx.recyclerview.widget.e r2 = r5.f7779H1
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f8127c = r3
            r0.set(r2)
        L5c:
            androidx.recyclerview.widget.e r0 = r5.f7779H1
            r0.a(r5)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.e eVar;
        super.onDetachedFromWindow();
        l lVar = this.f7830r1;
        if (lVar != null) {
            lVar.k();
        }
        t1();
        this.f7794W0 = false;
        o oVar = this.f7834v;
        if (oVar != null) {
            oVar.F(this, this.f7803b);
        }
        this.f7795W1.clear();
        removeCallbacks(this.f7797X1);
        this.f7811f.j();
        if (!f7767d2 || (eVar = this.f7779H1) == null) {
            return;
        }
        eVar.j(this);
        this.f7779H1 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f7836w.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((n) this.f7836w.get(i5)).g(canvas, this, this.f7781J1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$o r0 = r5.f7834v
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f7806c1
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L79
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            androidx.recyclerview.widget.RecyclerView$o r0 = r5.f7834v
            boolean r0 = r0.q()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f7834v
            boolean r3 = r3.p()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = 0
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f7834v
            boolean r3 = r3.q()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f7834v
            boolean r3 = r3.p()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = 0
            goto L64
        L62:
            r0 = 0
            goto L3c
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L79
        L6c:
            float r2 = r5.f7775D1
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f7776E1
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.e1(r2, r0, r6)
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        if (this.f7806c1) {
            return false;
        }
        this.f7840y = null;
        if (T(motionEvent)) {
            q();
            return true;
        }
        o oVar = this.f7834v;
        if (oVar == null) {
            return false;
        }
        boolean p5 = oVar.p();
        boolean q5 = this.f7834v.q();
        if (this.f7833u1 == null) {
            this.f7833u1 = VelocityTracker.obtain();
        }
        this.f7833u1.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f7808d1) {
                this.f7808d1 = false;
            }
            this.f7832t1 = motionEvent.getPointerId(0);
            int x5 = (int) (motionEvent.getX() + 0.5f);
            this.f7839x1 = x5;
            this.f7835v1 = x5;
            int y5 = (int) (motionEvent.getY() + 0.5f);
            this.f7841y1 = y5;
            this.f7837w1 = y5;
            if (this.f7831s1 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                s1(1);
            }
            int[] iArr = this.f7792U1;
            iArr[1] = 0;
            iArr[0] = 0;
            int i5 = p5;
            if (q5) {
                i5 = (p5 ? 1 : 0) | 2;
            }
            q1(i5, 0);
        } else if (actionMasked == 1) {
            this.f7833u1.clear();
            s1(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f7832t1);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f7832t1 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x6 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y6 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.f7831s1 != 1) {
                int i6 = x6 - this.f7835v1;
                int i7 = y6 - this.f7837w1;
                if (p5 == 0 || Math.abs(i6) <= this.f7842z1) {
                    z5 = false;
                } else {
                    this.f7839x1 = x6;
                    z5 = true;
                }
                if (q5 && Math.abs(i7) > this.f7842z1) {
                    this.f7841y1 = y6;
                    z5 = true;
                }
                if (z5) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.f7832t1 = motionEvent.getPointerId(actionIndex);
            int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f7839x1 = x7;
            this.f7835v1 = x7;
            int y7 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f7841y1 = y7;
            this.f7837w1 = y7;
        } else if (actionMasked == 6) {
            I0(motionEvent);
        }
        return this.f7831s1 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        R.u.a("RV OnLayout");
        B();
        R.u.b();
        this.f7800Z0 = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        o oVar = this.f7834v;
        if (oVar == null) {
            w(i5, i6);
            return;
        }
        if (oVar.w0()) {
            int mode = View.MeasureSpec.getMode(i5);
            int mode2 = View.MeasureSpec.getMode(i6);
            this.f7834v.d1(this.f7803b, this.f7781J1, i5, i6);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.f7823l == null) {
                return;
            }
            if (this.f7781J1.f7950e == 1) {
                C();
            }
            this.f7834v.E1(i5, i6);
            this.f7781J1.f7955j = true;
            D();
            this.f7834v.H1(i5, i6);
            if (this.f7834v.K1()) {
                this.f7834v.E1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f7781J1.f7955j = true;
                D();
                this.f7834v.H1(i5, i6);
                return;
            }
            return;
        }
        if (this.f7796X0) {
            this.f7834v.d1(this.f7803b, this.f7781J1, i5, i6);
            return;
        }
        if (this.f7812f1) {
            p1();
            F0();
            N0();
            G0();
            y yVar = this.f7781J1;
            if (yVar.f7957l) {
                yVar.f7953h = true;
            } else {
                this.f7807d.j();
                this.f7781J1.f7953h = false;
            }
            this.f7812f1 = false;
            r1(false);
        } else if (this.f7781J1.f7957l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        g gVar = this.f7823l;
        if (gVar != null) {
            this.f7781J1.f7951f = gVar.c();
        } else {
            this.f7781J1.f7951f = 0;
        }
        p1();
        this.f7834v.d1(this.f7803b, this.f7781J1, i5, i6);
        r1(false);
        this.f7781J1.f7953h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i5, Rect rect) {
        if (t0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i5, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f7805c = savedState;
        super.onRestoreInstanceState(savedState.i());
        o oVar = this.f7834v;
        if (oVar == null || (parcelable2 = this.f7805c.f7869c) == null) {
            return;
        }
        oVar.g1(parcelable2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f7805c;
        if (savedState2 != null) {
            savedState.l(savedState2);
            return savedState;
        }
        o oVar = this.f7834v;
        if (oVar != null) {
            savedState.f7869c = oVar.h1();
            return savedState;
        }
        savedState.f7869c = null;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        if (i5 == i7 && i6 == i8) {
            return;
        }
        r0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    boolean p(B b5) {
        l lVar = this.f7830r1;
        return lVar == null || lVar.g(b5, b5.o());
    }

    void p1() {
        int i5 = this.f7802a1 + 1;
        this.f7802a1 = i5;
        if (i5 != 1 || this.f7806c1) {
            return;
        }
        this.f7804b1 = false;
    }

    void q0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(B0.b.f80a), resources.getDimensionPixelSize(B0.b.f82c), resources.getDimensionPixelOffset(B0.b.f81b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + P());
        }
    }

    public boolean q1(int i5, int i6) {
        return getScrollingChildHelper().p(i5, i6);
    }

    void r0() {
        this.f7829q1 = null;
        this.f7827o1 = null;
        this.f7828p1 = null;
        this.f7826n1 = null;
    }

    void r1(boolean z5) {
        if (this.f7802a1 < 1) {
            this.f7802a1 = 1;
        }
        if (!z5 && !this.f7806c1) {
            this.f7804b1 = false;
        }
        if (this.f7802a1 == 1) {
            if (z5 && this.f7804b1 && !this.f7806c1 && this.f7834v != null && this.f7823l != null) {
                B();
            }
            if (!this.f7806c1) {
                this.f7804b1 = false;
            }
        }
        this.f7802a1--;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z5) {
        B f02 = f0(view);
        if (f02 != null) {
            if (f02.x()) {
                f02.f();
            } else if (!f02.J()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + f02 + P());
            }
        }
        view.clearAnimation();
        z(view);
        super.removeDetachedView(view, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f7834v.f1(this, this.f7781J1, view, view2) && view2 != null) {
            Z0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        return this.f7834v.v1(this, view, rect, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        int size = this.f7838x.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((r) this.f7838x.get(i5)).c(z5);
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f7802a1 != 0 || this.f7806c1) {
            this.f7804b1 = true;
        } else {
            super.requestLayout();
        }
    }

    void s() {
        int j5 = this.f7809e.j();
        for (int i5 = 0; i5 < j5; i5++) {
            B f02 = f0(this.f7809e.i(i5));
            if (!f02.J()) {
                f02.c();
            }
        }
        this.f7803b.d();
    }

    boolean s0() {
        AccessibilityManager accessibilityManager = this.f7814g1;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void s1(int i5) {
        getScrollingChildHelper().r(i5);
    }

    @Override // android.view.View
    public void scrollBy(int i5, int i6) {
        o oVar = this.f7834v;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f7806c1) {
            return;
        }
        boolean p5 = oVar.p();
        boolean q5 = this.f7834v.q();
        if (p5 || q5) {
            if (!p5) {
                i5 = 0;
            }
            if (!q5) {
                i6 = 0;
            }
            e1(i5, i6, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i5, int i6) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (j1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.l lVar) {
        this.f7788Q1 = lVar;
        X.o0(this, lVar);
    }

    public void setAdapter(g gVar) {
        setLayoutFrozen(false);
        h1(gVar, false, true);
        O0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(j jVar) {
        if (jVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z5) {
        if (z5 != this.f7813g) {
            r0();
        }
        this.f7813g = z5;
        super.setClipToPadding(z5);
        if (this.f7800Z0) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull k kVar) {
        V.g.g(kVar);
        this.f7825m1 = kVar;
        r0();
    }

    public void setHasFixedSize(boolean z5) {
        this.f7796X0 = z5;
    }

    public void setItemAnimator(l lVar) {
        l lVar2 = this.f7830r1;
        if (lVar2 != null) {
            lVar2.k();
            this.f7830r1.v(null);
        }
        this.f7830r1 = lVar;
        if (lVar != null) {
            lVar.v(this.f7786O1);
        }
    }

    public void setItemViewCacheSize(int i5) {
        this.f7803b.G(i5);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z5) {
        suppressLayout(z5);
    }

    public void setLayoutManager(o oVar) {
        if (oVar == this.f7834v) {
            return;
        }
        t1();
        if (this.f7834v != null) {
            l lVar = this.f7830r1;
            if (lVar != null) {
                lVar.k();
            }
            this.f7834v.o1(this.f7803b);
            this.f7834v.p1(this.f7803b);
            this.f7803b.c();
            if (this.f7794W0) {
                this.f7834v.F(this, this.f7803b);
            }
            this.f7834v.I1(null);
            this.f7834v = null;
        } else {
            this.f7803b.c();
        }
        this.f7809e.o();
        this.f7834v = oVar;
        if (oVar != null) {
            if (oVar.f7889b != null) {
                throw new IllegalArgumentException("LayoutManager " + oVar + " is already attached to a RecyclerView:" + oVar.f7889b.P());
            }
            oVar.I1(this);
            if (this.f7794W0) {
                this.f7834v.E(this);
            }
        }
        this.f7803b.K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        getScrollingChildHelper().m(z5);
    }

    public void setOnFlingListener(q qVar) {
        this.f7772A1 = qVar;
    }

    @Deprecated
    public void setOnScrollListener(s sVar) {
        this.f7782K1 = sVar;
    }

    public void setPreserveFocusAfterLayout(boolean z5) {
        this.f7777F1 = z5;
    }

    public void setRecycledViewPool(t tVar) {
        this.f7803b.E(tVar);
    }

    public void setRecyclerListener(v vVar) {
    }

    void setScrollState(int i5) {
        if (i5 == this.f7831s1) {
            return;
        }
        this.f7831s1 = i5;
        if (i5 != 2) {
            u1();
        }
        H(i5);
    }

    public void setScrollingTouchSlop(int i5) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i5 != 0) {
            if (i5 == 1) {
                this.f7842z1 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i5 + "; using default value");
        }
        this.f7842z1 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(z zVar) {
        this.f7803b.F(zVar);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i5) {
        return getScrollingChildHelper().o(i5);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z5) {
        if (z5 != this.f7806c1) {
            o("Do not suppressLayout in layout or scroll");
            if (z5) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f7806c1 = true;
                this.f7808d1 = true;
                t1();
                return;
            }
            this.f7806c1 = false;
            if (this.f7804b1 && this.f7834v != null && this.f7823l != null) {
                requestLayout();
            }
            this.f7804b1 = false;
        }
    }

    void t(int i5, int i6) {
        boolean z5;
        EdgeEffect edgeEffect = this.f7826n1;
        if (edgeEffect == null || edgeEffect.isFinished() || i5 <= 0) {
            z5 = false;
        } else {
            this.f7826n1.onRelease();
            z5 = this.f7826n1.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f7828p1;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i5 < 0) {
            this.f7828p1.onRelease();
            z5 |= this.f7828p1.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f7827o1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i6 > 0) {
            this.f7827o1.onRelease();
            z5 |= this.f7827o1.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f7829q1;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i6 < 0) {
            this.f7829q1.onRelease();
            z5 |= this.f7829q1.isFinished();
        }
        if (z5) {
            X.f0(this);
        }
    }

    public boolean t0() {
        return this.f7822k1 > 0;
    }

    public void t1() {
        setScrollState(0);
        u1();
    }

    void u() {
        if (!this.f7800Z0 || this.f7818i1) {
            R.u.a("RV FullInvalidate");
            B();
            R.u.b();
            return;
        }
        if (this.f7807d.p()) {
            if (!this.f7807d.o(4) || this.f7807d.o(11)) {
                if (this.f7807d.p()) {
                    R.u.a("RV FullInvalidate");
                    B();
                    R.u.b();
                    return;
                }
                return;
            }
            R.u.a("RV PartialInvalidate");
            p1();
            F0();
            this.f7807d.s();
            if (!this.f7804b1) {
                if (m0()) {
                    B();
                } else {
                    this.f7807d.i();
                }
            }
            r1(true);
            G0();
            R.u.b();
        }
    }

    void v0(int i5) {
        if (this.f7834v == null) {
            return;
        }
        setScrollState(2);
        this.f7834v.B1(i5);
        awakenScrollBars();
    }

    void v1(int i5, int i6, Object obj) {
        int i7;
        int j5 = this.f7809e.j();
        int i8 = i5 + i6;
        for (int i9 = 0; i9 < j5; i9++) {
            View i10 = this.f7809e.i(i9);
            B f02 = f0(i10);
            if (f02 != null && !f02.J() && (i7 = f02.f7853c) >= i5 && i7 < i8) {
                f02.b(2);
                f02.a(obj);
                ((p) i10.getLayoutParams()).f7914c = true;
            }
        }
        this.f7803b.M(i5, i6);
    }

    void w(int i5, int i6) {
        setMeasuredDimension(o.s(i5, getPaddingLeft() + getPaddingRight(), X.E(this)), o.s(i6, getPaddingTop() + getPaddingBottom(), X.D(this)));
    }

    void w0() {
        int j5 = this.f7809e.j();
        for (int i5 = 0; i5 < j5; i5++) {
            ((p) this.f7809e.i(i5).getLayoutParams()).f7914c = true;
        }
        this.f7803b.s();
    }

    void x0() {
        int j5 = this.f7809e.j();
        for (int i5 = 0; i5 < j5; i5++) {
            B f02 = f0(this.f7809e.i(i5));
            if (f02 != null && !f02.J()) {
                f02.b(6);
            }
        }
        w0();
        this.f7803b.t();
    }

    void y(View view) {
        int size;
        B f02 = f0(view);
        D0(view);
        g gVar = this.f7823l;
        if (gVar != null && f02 != null) {
            gVar.o(f02);
        }
        if (this.f7816h1 == null || r2.size() - 1 < 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f7816h1.get(size));
        throw null;
    }

    public void y0(int i5) {
        int g5 = this.f7809e.g();
        for (int i6 = 0; i6 < g5; i6++) {
            this.f7809e.f(i6).offsetLeftAndRight(i5);
        }
    }

    void z(View view) {
        int size;
        B f02 = f0(view);
        E0(view);
        g gVar = this.f7823l;
        if (gVar != null && f02 != null) {
            gVar.p(f02);
        }
        if (this.f7816h1 == null || r2.size() - 1 < 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f7816h1.get(size));
        throw null;
    }

    public void z0(int i5) {
        int g5 = this.f7809e.g();
        for (int i6 = 0; i6 < g5; i6++) {
            this.f7809e.f(i6).offsetTopAndBottom(i5);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f7801a = new w();
        this.f7803b = new u();
        this.f7811f = new androidx.recyclerview.widget.q();
        this.f7815h = new RunnableC0530a();
        this.f7817i = new Rect();
        this.f7819j = new Rect();
        this.f7821k = new RectF();
        this.f7836w = new ArrayList();
        this.f7838x = new ArrayList();
        this.f7802a1 = 0;
        this.f7818i1 = false;
        this.f7820j1 = false;
        this.f7822k1 = 0;
        this.f7824l1 = 0;
        this.f7825m1 = new k();
        this.f7830r1 = new androidx.recyclerview.widget.c();
        this.f7831s1 = 0;
        this.f7832t1 = -1;
        this.f7775D1 = Float.MIN_VALUE;
        this.f7776E1 = Float.MIN_VALUE;
        this.f7777F1 = true;
        this.f7778G1 = new A();
        this.f7780I1 = f7767d2 ? new e.b() : null;
        this.f7781J1 = new y();
        this.f7784M1 = false;
        this.f7785N1 = false;
        this.f7786O1 = new m();
        this.f7787P1 = false;
        this.f7789R1 = new int[2];
        this.f7791T1 = new int[2];
        this.f7792U1 = new int[2];
        this.f7793V1 = new int[2];
        this.f7795W1 = new ArrayList();
        this.f7797X1 = new RunnableC0531b();
        this.f7799Y1 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f7842z1 = viewConfiguration.getScaledTouchSlop();
        this.f7775D1 = AbstractC0353a0.f(viewConfiguration, context);
        this.f7776E1 = AbstractC0353a0.j(viewConfiguration, context);
        this.f7773B1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7774C1 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f7830r1.v(this.f7786O1);
        n0();
        p0();
        o0();
        if (X.A(this) == 0) {
            X.x0(this, 1);
        }
        this.f7814g1 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.l(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B0.c.f88f, i5, 0);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            saveAttributeDataForStyleable(context, B0.c.f88f, attributeSet, obtainStyledAttributes, i5, 0);
        }
        String string = obtainStyledAttributes.getString(B0.c.f97o);
        if (obtainStyledAttributes.getInt(B0.c.f91i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f7813g = obtainStyledAttributes.getBoolean(B0.c.f90h, true);
        boolean z5 = obtainStyledAttributes.getBoolean(B0.c.f92j, false);
        this.f7798Y0 = z5;
        if (z5) {
            q0((StateListDrawable) obtainStyledAttributes.getDrawable(B0.c.f95m), obtainStyledAttributes.getDrawable(B0.c.f96n), (StateListDrawable) obtainStyledAttributes.getDrawable(B0.c.f93k), obtainStyledAttributes.getDrawable(B0.c.f94l));
        }
        obtainStyledAttributes.recycle();
        v(context, string, attributeSet, i5, 0);
        int[] iArr = f7763Z1;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i5, 0);
        if (i6 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes2, i5, 0);
        }
        boolean z6 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z6);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        Parcelable f7869c;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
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

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7869c = parcel.readParcelable(classLoader == null ? o.class.getClassLoader() : classLoader);
        }

        void l(SavedState savedState) {
            this.f7869c = savedState.f7869c;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeParcelable(this.f7869c, 0);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class p extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        B f7912a;

        /* renamed from: b, reason: collision with root package name */
        final Rect f7913b;

        /* renamed from: c, reason: collision with root package name */
        boolean f7914c;

        /* renamed from: d, reason: collision with root package name */
        boolean f7915d;

        public p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7913b = new Rect();
            this.f7914c = true;
            this.f7915d = false;
        }

        public int a() {
            return this.f7912a.m();
        }

        public boolean b() {
            return this.f7912a.y();
        }

        public boolean c() {
            return this.f7912a.v();
        }

        public boolean d() {
            return this.f7912a.t();
        }

        public p(int i5, int i6) {
            super(i5, i6);
            this.f7913b = new Rect();
            this.f7914c = true;
            this.f7915d = false;
        }

        public p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7913b = new Rect();
            this.f7914c = true;
            this.f7915d = false;
        }

        public p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7913b = new Rect();
            this.f7914c = true;
            this.f7915d = false;
        }

        public p(p pVar) {
            super((ViewGroup.LayoutParams) pVar);
            this.f7913b = new Rect();
            this.f7914c = true;
            this.f7915d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        o oVar = this.f7834v;
        if (oVar != null) {
            return oVar.K(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }
}
