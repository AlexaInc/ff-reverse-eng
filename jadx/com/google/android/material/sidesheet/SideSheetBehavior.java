package com.google.android.material.sidesheet;

import M4.g;
import M4.k;
import W.AbstractC0387s;
import W.X;
import X.I;
import X.L;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import b0.C0550c;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import w4.h;
import w4.i;
import w4.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c {

    /* renamed from: a, reason: collision with root package name */
    private c f17695a;

    /* renamed from: b, reason: collision with root package name */
    private float f17696b;

    /* renamed from: c, reason: collision with root package name */
    private g f17697c;

    /* renamed from: d, reason: collision with root package name */
    private ColorStateList f17698d;

    /* renamed from: e, reason: collision with root package name */
    private k f17699e;

    /* renamed from: f, reason: collision with root package name */
    private final b f17700f;

    /* renamed from: g, reason: collision with root package name */
    private float f17701g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f17702h;

    /* renamed from: i, reason: collision with root package name */
    private int f17703i;

    /* renamed from: j, reason: collision with root package name */
    private int f17704j;

    /* renamed from: k, reason: collision with root package name */
    private C0550c f17705k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f17706l;

    /* renamed from: m, reason: collision with root package name */
    private float f17707m;

    /* renamed from: n, reason: collision with root package name */
    private int f17708n;

    /* renamed from: o, reason: collision with root package name */
    private int f17709o;

    /* renamed from: p, reason: collision with root package name */
    private int f17710p;

    /* renamed from: q, reason: collision with root package name */
    private int f17711q;

    /* renamed from: r, reason: collision with root package name */
    private WeakReference f17712r;

    /* renamed from: s, reason: collision with root package name */
    private WeakReference f17713s;

    /* renamed from: t, reason: collision with root package name */
    private int f17714t;

    /* renamed from: u, reason: collision with root package name */
    private VelocityTracker f17715u;

    /* renamed from: v, reason: collision with root package name */
    private H4.c f17716v;

    /* renamed from: w, reason: collision with root package name */
    private int f17717w;

    /* renamed from: x, reason: collision with root package name */
    private final Set f17718x;

    /* renamed from: y, reason: collision with root package name */
    private final C0550c.AbstractC0139c f17719y;

    /* renamed from: z, reason: collision with root package name */
    private static final int f17694z = h.f23481N;

    /* renamed from: A, reason: collision with root package name */
    private static final int f17693A = i.f23516i;

    class a extends C0550c.AbstractC0139c {
        a() {
        }

        @Override // b0.C0550c.AbstractC0139c
        public int a(View view, int i5, int i6) {
            return P.a.b(i5, SideSheetBehavior.this.f17695a.f(), SideSheetBehavior.this.f17695a.e());
        }

        @Override // b0.C0550c.AbstractC0139c
        public int b(View view, int i5, int i6) {
            return view.getTop();
        }

        @Override // b0.C0550c.AbstractC0139c
        public int d(View view) {
            return SideSheetBehavior.this.f17708n + SideSheetBehavior.this.d0();
        }

        @Override // b0.C0550c.AbstractC0139c
        public void j(int i5) {
            if (i5 == 1 && SideSheetBehavior.this.f17702h) {
                SideSheetBehavior.this.z0(1);
            }
        }

        @Override // b0.C0550c.AbstractC0139c
        public void k(View view, int i5, int i6, int i7, int i8) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View Z4 = SideSheetBehavior.this.Z();
            if (Z4 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) Z4.getLayoutParams()) != null) {
                SideSheetBehavior.this.f17695a.n(marginLayoutParams, view.getLeft(), view.getRight());
                Z4.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.V(view, i5);
        }

        @Override // b0.C0550c.AbstractC0139c
        public void l(View view, float f5, float f6) {
            int R5 = SideSheetBehavior.this.R(view, f5, f6);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.E0(view, R5, sideSheetBehavior.D0());
        }

        @Override // b0.C0550c.AbstractC0139c
        public boolean m(View view, int i5) {
            return (SideSheetBehavior.this.f17703i == 1 || SideSheetBehavior.this.f17712r == null || SideSheetBehavior.this.f17712r.get() != view) ? false : true;
        }
    }

    class b {

        /* renamed from: a, reason: collision with root package name */
        private int f17722a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f17723b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f17724c = new Runnable() { // from class: com.google.android.material.sidesheet.e
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.b.a(SideSheetBehavior.b.this);
            }
        };

        b() {
        }

        public static /* synthetic */ void a(b bVar) {
            bVar.f17723b = false;
            if (SideSheetBehavior.this.f17705k != null && SideSheetBehavior.this.f17705k.k(true)) {
                bVar.b(bVar.f17722a);
            } else if (SideSheetBehavior.this.f17703i == 2) {
                SideSheetBehavior.this.z0(bVar.f17722a);
            }
        }

        void b(int i5) {
            if (SideSheetBehavior.this.f17712r == null || SideSheetBehavior.this.f17712r.get() == null) {
                return;
            }
            this.f17722a = i5;
            if (this.f17723b) {
                return;
            }
            X.g0((View) SideSheetBehavior.this.f17712r.get(), this.f17724c);
            this.f17723b = true;
        }
    }

    public SideSheetBehavior() {
        this.f17700f = new b();
        this.f17702h = true;
        this.f17703i = 5;
        this.f17704j = 5;
        this.f17707m = 0.1f;
        this.f17714t = -1;
        this.f17718x = new LinkedHashSet();
        this.f17719y = new a();
    }

    private boolean A0() {
        if (this.f17705k != null) {
            return this.f17702h || this.f17703i == 1;
        }
        return false;
    }

    private boolean C0(View view) {
        return (view.isShown() || X.q(view) != null) && this.f17702h;
    }

    public static /* synthetic */ boolean E(SideSheetBehavior sideSheetBehavior, int i5, View view, L.a aVar) {
        sideSheetBehavior.y0(i5);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(View view, int i5, boolean z5) {
        if (!p0(view, i5, z5)) {
            z0(i5);
        } else {
            z0(2);
            this.f17700f.b(i5);
        }
    }

    public static /* synthetic */ void F(SideSheetBehavior sideSheetBehavior, int i5) {
        View view = (View) sideSheetBehavior.f17712r.get();
        if (view != null) {
            sideSheetBehavior.E0(view, i5, false);
        }
    }

    private void F0() {
        View view;
        WeakReference weakReference = this.f17712r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        X.i0(view, 262144);
        X.i0(view, 1048576);
        if (this.f17703i != 5) {
            r0(view, I.a.f3369y, 5);
        }
        if (this.f17703i != 3) {
            r0(view, I.a.f3367w, 3);
        }
    }

    private void G0(k kVar) {
        g gVar = this.f17697c;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
    }

    private void H0(View view) {
        int i5 = this.f17703i == 5 ? 4 : 0;
        if (view.getVisibility() != i5) {
            view.setVisibility(i5);
        }
    }

    private int P(int i5, View view) {
        int i6 = this.f17703i;
        if (i6 == 1 || i6 == 2) {
            return i5 - this.f17695a.g(view);
        }
        if (i6 == 3) {
            return 0;
        }
        if (i6 == 5) {
            return this.f17695a.d();
        }
        throw new IllegalStateException("Unexpected value: " + this.f17703i);
    }

    private float Q(float f5, float f6) {
        return Math.abs(f5 - f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int R(View view, float f5, float f6) {
        if (n0(f5)) {
            return 3;
        }
        if (B0(view, f5)) {
            return (this.f17695a.l(f5, f6) || this.f17695a.k(view)) ? 5 : 3;
        }
        if (f5 != 0.0f && d.a(f5, f6)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - a0()) < Math.abs(left - this.f17695a.d()) ? 3 : 5;
    }

    private void S() {
        WeakReference weakReference = this.f17713s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f17713s = null;
    }

    private L T(final int i5) {
        return new L() { // from class: N4.a
            @Override // X.L
            public final boolean a(View view, L.a aVar) {
                return SideSheetBehavior.E(SideSheetBehavior.this, i5, view, aVar);
            }
        };
    }

    private void U(Context context) {
        if (this.f17699e == null) {
            return;
        }
        g gVar = new g(this.f17699e);
        this.f17697c = gVar;
        gVar.K(context);
        ColorStateList colorStateList = this.f17698d;
        if (colorStateList != null) {
            this.f17697c.U(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f17697c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(View view, int i5) {
        if (this.f17718x.isEmpty()) {
            return;
        }
        this.f17695a.b(i5);
        Iterator it = this.f17718x.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private void W(View view) {
        if (X.q(view) == null) {
            X.r0(view, view.getResources().getString(f17694z));
        }
    }

    private int X(int i5, int i6, int i7, int i8) {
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

    private CoordinatorLayout.f j0() {
        View view;
        WeakReference weakReference = this.f17712r;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return (CoordinatorLayout.f) view.getLayoutParams();
    }

    private boolean k0() {
        CoordinatorLayout.f j02 = j0();
        return j02 != null && ((ViewGroup.MarginLayoutParams) j02).leftMargin > 0;
    }

    private boolean l0() {
        CoordinatorLayout.f j02 = j0();
        return j02 != null && ((ViewGroup.MarginLayoutParams) j02).rightMargin > 0;
    }

    private boolean m0(MotionEvent motionEvent) {
        return A0() && Q((float) this.f17717w, motionEvent.getX()) > ((float) this.f17705k.u());
    }

    private boolean n0(float f5) {
        return this.f17695a.j(f5);
    }

    private boolean o0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && X.S(view);
    }

    private boolean p0(View view, int i5, boolean z5) {
        int e02 = e0(i5);
        C0550c i02 = i0();
        if (i02 != null) {
            return z5 ? i02.F(e02, view.getTop()) : i02.H(view, e02, view.getTop());
        }
        return false;
    }

    private void q0(CoordinatorLayout coordinatorLayout) {
        int i5;
        View findViewById;
        if (this.f17713s != null || (i5 = this.f17714t) == -1 || (findViewById = coordinatorLayout.findViewById(i5)) == null) {
            return;
        }
        this.f17713s = new WeakReference(findViewById);
    }

    private void r0(View view, I.a aVar, int i5) {
        X.k0(view, aVar, null, T(i5));
    }

    private void s0() {
        VelocityTracker velocityTracker = this.f17715u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f17715u = null;
        }
    }

    private void t0(View view, Runnable runnable) {
        if (o0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void w0(int i5) {
        c cVar = this.f17695a;
        if (cVar == null || cVar.i() != i5) {
            if (i5 == 0) {
                this.f17695a = new com.google.android.material.sidesheet.b(this);
                if (this.f17699e == null || l0()) {
                    return;
                }
                k.b v5 = this.f17699e.v();
                v5.E(0.0f).w(0.0f);
                G0(v5.m());
                return;
            }
            if (i5 == 1) {
                this.f17695a = new com.google.android.material.sidesheet.a(this);
                if (this.f17699e == null || k0()) {
                    return;
                }
                k.b v6 = this.f17699e.v();
                v6.A(0.0f).s(0.0f);
                G0(v6.m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i5 + ". Must be 0 or 1.");
        }
    }

    private void x0(View view, int i5) {
        w0(AbstractC0387s.b(((CoordinatorLayout.f) view.getLayoutParams()).f6063c, i5) == 3 ? 1 : 0);
    }

    boolean B0(View view, float f5) {
        return this.f17695a.m(view, f5);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f17703i == 1 && actionMasked == 0) {
            return true;
        }
        if (A0()) {
            this.f17705k.z(motionEvent);
        }
        if (actionMasked == 0) {
            s0();
        }
        if (this.f17715u == null) {
            this.f17715u = VelocityTracker.obtain();
        }
        this.f17715u.addMovement(motionEvent);
        if (A0() && actionMasked == 2 && !this.f17706l && m0(motionEvent)) {
            this.f17705k.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f17706l;
    }

    public boolean D0() {
        return true;
    }

    int Y() {
        return this.f17708n;
    }

    public View Z() {
        WeakReference weakReference = this.f17713s;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public int a0() {
        return this.f17695a.c();
    }

    public float b0() {
        return this.f17707m;
    }

    float c0() {
        return 0.5f;
    }

    int d0() {
        return this.f17711q;
    }

    int e0(int i5) {
        if (i5 == 3) {
            return a0();
        }
        if (i5 == 5) {
            return this.f17695a.d();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i5);
    }

    int f0() {
        return this.f17710p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f17712r = null;
        this.f17705k = null;
        this.f17716v = null;
    }

    int g0() {
        return this.f17709o;
    }

    int h0() {
        return 500;
    }

    C0550c i0() {
        return this.f17705k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f17712r = null;
        this.f17705k = null;
        this.f17716v = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C0550c c0550c;
        if (!C0(view)) {
            this.f17706l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            s0();
        }
        if (this.f17715u == null) {
            this.f17715u = VelocityTracker.obtain();
        }
        this.f17715u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f17717w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f17706l) {
            this.f17706l = false;
            return false;
        }
        return (this.f17706l || (c0550c = this.f17705k) == null || !c0550c.G(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i5) {
        if (X.z(coordinatorLayout) && !X.z(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f17712r == null) {
            this.f17712r = new WeakReference(view);
            this.f17716v = new H4.c(view);
            g gVar = this.f17697c;
            if (gVar != null) {
                X.s0(view, gVar);
                g gVar2 = this.f17697c;
                float f5 = this.f17701g;
                if (f5 == -1.0f) {
                    f5 = X.w(view);
                }
                gVar2.T(f5);
            } else {
                ColorStateList colorStateList = this.f17698d;
                if (colorStateList != null) {
                    X.t0(view, colorStateList);
                }
            }
            H0(view);
            F0();
            if (X.A(view) == 0) {
                X.x0(view, 1);
            }
            W(view);
        }
        x0(view, i5);
        if (this.f17705k == null) {
            this.f17705k = C0550c.m(coordinatorLayout, this.f17719y);
        }
        int g5 = this.f17695a.g(view);
        coordinatorLayout.I(view, i5);
        this.f17709o = coordinatorLayout.getWidth();
        this.f17710p = this.f17695a.h(coordinatorLayout);
        this.f17708n = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f17711q = marginLayoutParams != null ? this.f17695a.a(marginLayoutParams) : 0;
        X.Y(view, P(g5, view));
        q0(coordinatorLayout);
        Iterator it = this.f17718x.iterator();
        while (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(X(i5, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, -1, marginLayoutParams.width), X(i7, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i8, -1, marginLayoutParams.height));
        return true;
    }

    public void u0(int i5) {
        this.f17714t = i5;
        S();
        WeakReference weakReference = this.f17712r;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i5 == -1 || !X.T(view)) {
                return;
            }
            view.requestLayout();
        }
    }

    public void v0(boolean z5) {
        this.f17702h = z5;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.i() != null) {
            super.x(coordinatorLayout, view, savedState.i());
        }
        int i5 = savedState.f17720c;
        if (i5 == 1 || i5 == 2) {
            i5 = 5;
        }
        this.f17703i = i5;
        this.f17704j = i5;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.y(coordinatorLayout, view), this);
    }

    public void y0(final int i5) {
        if (i5 == 1 || i5 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i5 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference weakReference = this.f17712r;
        if (weakReference == null || weakReference.get() == null) {
            z0(i5);
        } else {
            t0((View) this.f17712r.get(), new Runnable() { // from class: N4.b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.F(SideSheetBehavior.this, i5);
                }
            });
        }
    }

    void z0(int i5) {
        View view;
        if (this.f17703i == i5) {
            return;
        }
        this.f17703i = i5;
        if (i5 == 3 || i5 == 5) {
            this.f17704j = i5;
        }
        WeakReference weakReference = this.f17712r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        H0(view);
        Iterator it = this.f17718x.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        F0();
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        final int f17720c;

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
            this.f17720c = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f17720c);
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f17720c = sideSheetBehavior.f17703i;
        }
    }

    public SideSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17700f = new b();
        this.f17702h = true;
        this.f17703i = 5;
        this.f17704j = 5;
        this.f17707m = 0.1f;
        this.f17714t = -1;
        this.f17718x = new LinkedHashSet();
        this.f17719y = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f23574H4);
        if (obtainStyledAttributes.hasValue(j.f23586J4)) {
            this.f17698d = J4.c.a(context, obtainStyledAttributes, j.f23586J4);
        }
        if (obtainStyledAttributes.hasValue(j.f23604M4)) {
            this.f17699e = k.e(context, attributeSet, 0, f17693A).m();
        }
        if (obtainStyledAttributes.hasValue(j.f23598L4)) {
            u0(obtainStyledAttributes.getResourceId(j.f23598L4, -1));
        }
        U(context);
        this.f17701g = obtainStyledAttributes.getDimension(j.f23580I4, -1.0f);
        v0(obtainStyledAttributes.getBoolean(j.f23592K4, true));
        obtainStyledAttributes.recycle();
        this.f17696b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
