package androidx.appcompat.widget;

import W.C0398x0;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.j;
import n.AbstractC2186a;
import n.AbstractC2191f;

@SuppressLint({"UnknownNullness"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements W.D, W.E, C {

    /* renamed from: m1, reason: collision with root package name */
    static final int[] f4668m1 = {AbstractC2186a.f21919b, R.attr.windowContentOverlay};

    /* renamed from: n1, reason: collision with root package name */
    private static final C0398x0 f4669n1 = new C0398x0.b().d(M.b.b(0, 1, 0, 1)).a();

    /* renamed from: o1, reason: collision with root package name */
    private static final Rect f4670o1 = new Rect();

    /* renamed from: W0, reason: collision with root package name */
    private final Rect f4671W0;

    /* renamed from: X0, reason: collision with root package name */
    private final Rect f4672X0;

    /* renamed from: Y0, reason: collision with root package name */
    private final Rect f4673Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private final Rect f4674Z0;

    /* renamed from: a, reason: collision with root package name */
    private int f4675a;

    /* renamed from: a1, reason: collision with root package name */
    private C0398x0 f4676a1;

    /* renamed from: b, reason: collision with root package name */
    private int f4677b;

    /* renamed from: b1, reason: collision with root package name */
    private C0398x0 f4678b1;

    /* renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f4679c;

    /* renamed from: c1, reason: collision with root package name */
    private C0398x0 f4680c1;

    /* renamed from: d, reason: collision with root package name */
    ActionBarContainer f4681d;

    /* renamed from: d1, reason: collision with root package name */
    private C0398x0 f4682d1;

    /* renamed from: e, reason: collision with root package name */
    private D f4683e;

    /* renamed from: e1, reason: collision with root package name */
    private d f4684e1;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f4685f;

    /* renamed from: f1, reason: collision with root package name */
    private OverScroller f4686f1;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4687g;

    /* renamed from: g1, reason: collision with root package name */
    ViewPropertyAnimator f4688g1;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4689h;

    /* renamed from: h1, reason: collision with root package name */
    final AnimatorListenerAdapter f4690h1;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4691i;

    /* renamed from: i1, reason: collision with root package name */
    private final Runnable f4692i1;

    /* renamed from: j, reason: collision with root package name */
    boolean f4693j;

    /* renamed from: j1, reason: collision with root package name */
    private final Runnable f4694j1;

    /* renamed from: k, reason: collision with root package name */
    private int f4695k;

    /* renamed from: k1, reason: collision with root package name */
    private final W.F f4696k1;

    /* renamed from: l, reason: collision with root package name */
    private int f4697l;

    /* renamed from: l1, reason: collision with root package name */
    private final f f4698l1;

    /* renamed from: v, reason: collision with root package name */
    private final Rect f4699v;

    /* renamed from: w, reason: collision with root package name */
    private final Rect f4700w;

    /* renamed from: x, reason: collision with root package name */
    private final Rect f4701x;

    /* renamed from: y, reason: collision with root package name */
    private final Rect f4702y;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f4688g1 = null;
            actionBarOverlayLayout.f4693j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f4688g1 = null;
            actionBarOverlayLayout.f4693j = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f4688g1 = actionBarOverlayLayout.f4681d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f4690h1);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f4688g1 = actionBarOverlayLayout.f4681d.animate().translationY(-ActionBarOverlayLayout.this.f4681d.getHeight()).setListener(ActionBarOverlayLayout.this.f4690h1);
        }
    }

    public interface d {
        void a();

        void b();

        void c(boolean z5);

        void d();

        void e();

        void f(int i5);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i5, int i6) {
            super(i5, i6);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    private static final class f extends View {
        f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4677b = 0;
        this.f4699v = new Rect();
        this.f4700w = new Rect();
        this.f4701x = new Rect();
        this.f4702y = new Rect();
        this.f4671W0 = new Rect();
        this.f4672X0 = new Rect();
        this.f4673Y0 = new Rect();
        this.f4674Z0 = new Rect();
        C0398x0 c0398x0 = C0398x0.f3166b;
        this.f4676a1 = c0398x0;
        this.f4678b1 = c0398x0;
        this.f4680c1 = c0398x0;
        this.f4682d1 = c0398x0;
        this.f4690h1 = new a();
        this.f4692i1 = new b();
        this.f4694j1 = new c();
        w(context);
        this.f4696k1 = new W.F(this);
        f fVar = new f(context);
        this.f4698l1 = fVar;
        addView(fVar);
    }

    private void B() {
        v();
        this.f4692i1.run();
    }

    private boolean C(float f5) {
        this.f4686f1.fling(0, 0, 0, (int) f5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f4686f1.getFinalY() > this.f4681d.getHeight();
    }

    private void p() {
        v();
        this.f4694j1.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean q(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = 1
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = 1
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = 1
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            return r0
        L35:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.q(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    private boolean r() {
        W.X.h(this.f4698l1, f4669n1, this.f4702y);
        return !this.f4702y.equals(f4670o1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private D u(View view) {
        if (view instanceof D) {
            return (D) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void w(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f4668m1);
        this.f4675a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f4685f = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f4686f1 = new OverScroller(context);
    }

    private void y() {
        v();
        postDelayed(this.f4694j1, 600L);
    }

    private void z() {
        v();
        postDelayed(this.f4692i1, 600L);
    }

    void A() {
        if (this.f4679c == null) {
            this.f4679c = (ContentFrameLayout) findViewById(AbstractC2191f.f22028b);
            this.f4681d = (ActionBarContainer) findViewById(AbstractC2191f.f22029c);
            this.f4683e = u(findViewById(AbstractC2191f.f22027a));
        }
    }

    @Override // androidx.appcompat.widget.C
    public void a(Menu menu, j.a aVar) {
        A();
        this.f4683e.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.C
    public boolean b() {
        A();
        return this.f4683e.b();
    }

    @Override // androidx.appcompat.widget.C
    public void c() {
        A();
        this.f4683e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.C
    public boolean d() {
        A();
        return this.f4683e.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f4685f != null) {
            int bottom = this.f4681d.getVisibility() == 0 ? (int) (this.f4681d.getBottom() + this.f4681d.getTranslationY() + 0.5f) : 0;
            this.f4685f.setBounds(0, bottom, getWidth(), this.f4685f.getIntrinsicHeight() + bottom);
            this.f4685f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.C
    public boolean e() {
        A();
        return this.f4683e.e();
    }

    @Override // androidx.appcompat.widget.C
    public boolean f() {
        A();
        return this.f4683e.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.C
    public boolean g() {
        A();
        return this.f4683e.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f4681d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f4696k1.a();
    }

    public CharSequence getTitle() {
        A();
        return this.f4683e.getTitle();
    }

    @Override // androidx.appcompat.widget.C
    public void h(int i5) {
        A();
        if (i5 == 2) {
            this.f4683e.r();
        } else if (i5 == 5) {
            this.f4683e.s();
        } else {
            if (i5 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.C
    public void i() {
        A();
        this.f4683e.h();
    }

    @Override // W.E
    public void j(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        k(view, i5, i6, i7, i8, i9);
    }

    @Override // W.D
    public void k(View view, int i5, int i6, int i7, int i8, int i9) {
        if (i9 == 0) {
            onNestedScroll(view, i5, i6, i7, i8);
        }
    }

    @Override // W.D
    public boolean l(View view, View view2, int i5, int i6) {
        return i6 == 0 && onStartNestedScroll(view, view2, i5);
    }

    @Override // W.D
    public void m(View view, View view2, int i5, int i6) {
        if (i6 == 0) {
            onNestedScrollAccepted(view, view2, i5);
        }
    }

    @Override // W.D
    public void n(View view, int i5) {
        if (i5 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // W.D
    public void o(View view, int i5, int i6, int[] iArr, int i7) {
        if (i7 == 0) {
            onNestedPreScroll(view, i5, i6, iArr);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        A();
        C0398x0 w5 = C0398x0.w(windowInsets, this);
        boolean q5 = q(this.f4681d, new Rect(w5.i(), w5.k(), w5.j(), w5.h()), true, true, false, true);
        W.X.h(this, w5, this.f4699v);
        Rect rect = this.f4699v;
        C0398x0 l5 = w5.l(rect.left, rect.top, rect.right, rect.bottom);
        this.f4676a1 = l5;
        boolean z5 = true;
        if (!this.f4678b1.equals(l5)) {
            this.f4678b1 = this.f4676a1;
            q5 = true;
        }
        if (this.f4700w.equals(this.f4699v)) {
            z5 = q5;
        } else {
            this.f4700w.set(this.f4699v);
        }
        if (z5) {
            requestLayout();
        }
        return w5.a().c().b().u();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        w(getContext());
        W.X.l0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i11 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i10, i11, measuredWidth + i10, measuredHeight + i11);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        int measuredHeight;
        A();
        measureChildWithMargins(this.f4681d, i5, 0, i6, 0);
        e eVar = (e) this.f4681d.getLayoutParams();
        int max = Math.max(0, this.f4681d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.f4681d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f4681d.getMeasuredState());
        boolean z5 = (W.X.M(this) & 256) != 0;
        if (z5) {
            measuredHeight = this.f4675a;
            if (this.f4689h && this.f4681d.getTabContainer() != null) {
                measuredHeight += this.f4675a;
            }
        } else {
            measuredHeight = this.f4681d.getVisibility() != 8 ? this.f4681d.getMeasuredHeight() : 0;
        }
        this.f4701x.set(this.f4699v);
        this.f4680c1 = this.f4676a1;
        if (this.f4687g || z5 || !r()) {
            this.f4680c1 = new C0398x0.b(this.f4680c1).d(M.b.b(this.f4680c1.i(), this.f4680c1.k() + measuredHeight, this.f4680c1.j(), this.f4680c1.h())).a();
        } else {
            Rect rect = this.f4701x;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f4680c1 = this.f4680c1.l(0, measuredHeight, 0, 0);
        }
        q(this.f4679c, this.f4701x, true, true, true, true);
        if (!this.f4682d1.equals(this.f4680c1)) {
            C0398x0 c0398x0 = this.f4680c1;
            this.f4682d1 = c0398x0;
            W.X.i(this.f4679c, c0398x0);
        }
        measureChildWithMargins(this.f4679c, i5, 0, i6, 0);
        e eVar2 = (e) this.f4679c.getLayoutParams();
        int max3 = Math.max(max, this.f4679c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.f4679c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f4679c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i5, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i6, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z5) {
        if (!this.f4691i || !z5) {
            return false;
        }
        if (C(f6)) {
            p();
        } else {
            B();
        }
        this.f4693j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        int i9 = this.f4695k + i6;
        this.f4695k = i9;
        setActionBarHideOffset(i9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i5) {
        this.f4696k1.b(view, view2, i5);
        this.f4695k = getActionBarHideOffset();
        v();
        d dVar = this.f4684e1;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i5) {
        if ((i5 & 2) == 0 || this.f4681d.getVisibility() != 0) {
            return false;
        }
        return this.f4691i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f4691i && !this.f4693j) {
            if (this.f4695k <= this.f4681d.getHeight()) {
                z();
            } else {
                y();
            }
        }
        d dVar = this.f4684e1;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i5) {
        super.onWindowSystemUiVisibilityChanged(i5);
        A();
        int i6 = this.f4697l ^ i5;
        this.f4697l = i5;
        boolean z5 = (i5 & 4) == 0;
        boolean z6 = (i5 & 256) != 0;
        d dVar = this.f4684e1;
        if (dVar != null) {
            dVar.c(!z6);
            if (z5 || !z6) {
                this.f4684e1.a();
            } else {
                this.f4684e1.d();
            }
        }
        if ((i6 & 256) == 0 || this.f4684e1 == null) {
            return;
        }
        W.X.l0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i5) {
        super.onWindowVisibilityChanged(i5);
        this.f4677b = i5;
        d dVar = this.f4684e1;
        if (dVar != null) {
            dVar.f(i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    public void setActionBarHideOffset(int i5) {
        v();
        this.f4681d.setTranslationY(-Math.max(0, Math.min(i5, this.f4681d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f4684e1 = dVar;
        if (getWindowToken() != null) {
            this.f4684e1.f(this.f4677b);
            int i5 = this.f4697l;
            if (i5 != 0) {
                onWindowSystemUiVisibilityChanged(i5);
                W.X.l0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z5) {
        this.f4689h = z5;
    }

    public void setHideOnContentScrollEnabled(boolean z5) {
        if (z5 != this.f4691i) {
            this.f4691i = z5;
            if (z5) {
                return;
            }
            v();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i5) {
        A();
        this.f4683e.setIcon(i5);
    }

    public void setLogo(int i5) {
        A();
        this.f4683e.l(i5);
    }

    public void setOverlayMode(boolean z5) {
        this.f4687g = z5;
    }

    public void setShowingForActionMode(boolean z5) {
    }

    public void setUiOptions(int i5) {
    }

    @Override // androidx.appcompat.widget.C
    public void setWindowCallback(Window.Callback callback) {
        A();
        this.f4683e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.C
    public void setWindowTitle(CharSequence charSequence) {
        A();
        this.f4683e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    void v() {
        removeCallbacks(this.f4692i1);
        removeCallbacks(this.f4694j1);
        ViewPropertyAnimator viewPropertyAnimator = this.f4688g1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean x() {
        return this.f4687g;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        A();
        this.f4683e.setIcon(drawable);
    }
}
