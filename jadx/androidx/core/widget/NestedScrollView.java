package androidx.core.widget;

import W.A;
import W.B;
import W.C;
import W.C0352a;
import W.C0380o;
import W.E;
import W.F;
import W.InterfaceC0382p;
import W.K;
import W.X;
import X.I;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import com.FF.voiceengine.FFVoiceConst;
import com.appff.haptic.base.Utils;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class NestedScrollView extends FrameLayout implements B, E {

    /* renamed from: k1, reason: collision with root package name */
    private static final float f6275k1 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: l1, reason: collision with root package name */
    private static final a f6276l1 = new a();

    /* renamed from: m1, reason: collision with root package name */
    private static final int[] f6277m1 = {R.attr.fillViewport};

    /* renamed from: W0, reason: collision with root package name */
    private int f6278W0;

    /* renamed from: X0, reason: collision with root package name */
    private int f6279X0;

    /* renamed from: Y0, reason: collision with root package name */
    private int f6280Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private final int[] f6281Z0;

    /* renamed from: a, reason: collision with root package name */
    private final float f6282a;

    /* renamed from: a1, reason: collision with root package name */
    private final int[] f6283a1;

    /* renamed from: b, reason: collision with root package name */
    private long f6284b;

    /* renamed from: b1, reason: collision with root package name */
    private int f6285b1;

    /* renamed from: c, reason: collision with root package name */
    private final Rect f6286c;

    /* renamed from: c1, reason: collision with root package name */
    private int f6287c1;

    /* renamed from: d, reason: collision with root package name */
    private OverScroller f6288d;

    /* renamed from: d1, reason: collision with root package name */
    private SavedState f6289d1;

    /* renamed from: e, reason: collision with root package name */
    public EdgeEffect f6290e;

    /* renamed from: e1, reason: collision with root package name */
    private final F f6291e1;

    /* renamed from: f, reason: collision with root package name */
    public EdgeEffect f6292f;

    /* renamed from: f1, reason: collision with root package name */
    private final C f6293f1;

    /* renamed from: g, reason: collision with root package name */
    K f6294g;

    /* renamed from: g1, reason: collision with root package name */
    private float f6295g1;

    /* renamed from: h, reason: collision with root package name */
    private int f6296h;

    /* renamed from: h1, reason: collision with root package name */
    private e f6297h1;

    /* renamed from: i, reason: collision with root package name */
    private boolean f6298i;

    /* renamed from: i1, reason: collision with root package name */
    final d f6299i1;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6300j;

    /* renamed from: j1, reason: collision with root package name */
    C0380o f6301j1;

    /* renamed from: k, reason: collision with root package name */
    private View f6302k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f6303l;

    /* renamed from: v, reason: collision with root package name */
    private VelocityTracker f6304v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f6305w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f6306x;

    /* renamed from: y, reason: collision with root package name */
    private int f6307y;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f6308a;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i5) {
                return new SavedState[i5];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f6308a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f6308a);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f6308a = parcel.readInt();
        }
    }

    static class a extends C0352a {
        a() {
        }

        @Override // W.C0352a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            X.K.a(accessibilityEvent, nestedScrollView.getScrollX());
            X.K.b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            int scrollRange;
            super.g(view, i5);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            i5.k0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            i5.C0(true);
            if (nestedScrollView.getScrollY() > 0) {
                i5.b(I.a.f3362r);
                i5.b(I.a.f3329C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                i5.b(I.a.f3361q);
                i5.b(I.a.f3331E);
            }
        }

        @Override // W.C0352a
        public boolean j(View view, int i5, Bundle bundle) {
            if (super.j(view, i5, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i5 != 4096) {
                if (i5 == 8192 || i5 == 16908344) {
                    int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (max == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.X(0, max, true);
                    return true;
                }
                if (i5 != 16908346) {
                    return false;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.X(0, min, true);
            return true;
        }
    }

    static class b {
        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    private static final class c {
        public static void a(View view, float f5) {
            try {
                view.setFrameContentVelocity(f5);
            } catch (LinkageError unused) {
            }
        }
    }

    class d implements InterfaceC0382p {
        d() {
        }

        @Override // W.InterfaceC0382p
        public boolean a(float f5) {
            if (f5 == 0.0f) {
                return false;
            }
            c();
            NestedScrollView.this.v((int) f5);
            return true;
        }

        @Override // W.InterfaceC0382p
        public float b() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // W.InterfaceC0382p
        public void c() {
            NestedScrollView.this.f6288d.abortAnimation();
        }
    }

    public interface e {
        void a(NestedScrollView nestedScrollView, int i5, int i6, int i7, int i8);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, J.a.f971c);
    }

    private void A() {
        VelocityTracker velocityTracker = this.f6304v;
        if (velocityTracker == null) {
            this.f6304v = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void B() {
        this.f6288d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f6307y = viewConfiguration.getScaledTouchSlop();
        this.f6278W0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6279X0 = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void C() {
        if (this.f6304v == null) {
            this.f6304v = VelocityTracker.obtain();
        }
    }

    private void D(int i5, int i6) {
        this.f6296h = i5;
        this.f6280Y0 = i6;
        Y(2, 0);
    }

    private boolean E(View view) {
        return !G(view, 0, getHeight());
    }

    private static boolean F(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && F((View) parent, view2);
    }

    private boolean G(View view, int i5, int i6) {
        view.getDrawingRect(this.f6286c);
        offsetDescendantRectToMyCoords(view, this.f6286c);
        return this.f6286c.bottom + i5 >= getScrollY() && this.f6286c.top - i5 <= getScrollY() + i6;
    }

    private void H(int i5, int i6, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i5);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f6293f1.e(0, scrollY2, 0, i5 - scrollY2, null, i6, iArr);
    }

    private void I(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6280Y0) {
            int i5 = actionIndex == 0 ? 1 : 0;
            this.f6296h = (int) motionEvent.getY(i5);
            this.f6280Y0 = motionEvent.getPointerId(i5);
            VelocityTracker velocityTracker = this.f6304v;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void L() {
        VelocityTracker velocityTracker = this.f6304v;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6304v = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int M(int r4, float r5) {
        /*
            r3 = this;
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r4 = (float) r4
            int r0 = r3.getHeight()
            float r0 = (float) r0
            float r4 = r4 / r0
            android.widget.EdgeEffect r0 = r3.f6290e
            float r0 = androidx.core.widget.d.b(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L31
            android.widget.EdgeEffect r0 = r3.f6290e
            float r4 = -r4
            float r4 = androidx.core.widget.d.d(r0, r4, r5)
            float r4 = -r4
            android.widget.EdgeEffect r5 = r3.f6290e
            float r5 = androidx.core.widget.d.b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L2f
            android.widget.EdgeEffect r5 = r3.f6290e
            r5.onRelease()
        L2f:
            r1 = r4
            goto L54
        L31:
            android.widget.EdgeEffect r0 = r3.f6292f
            float r0 = androidx.core.widget.d.b(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L54
            android.widget.EdgeEffect r0 = r3.f6292f
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r5
            float r4 = androidx.core.widget.d.d(r0, r4, r2)
            android.widget.EdgeEffect r5 = r3.f6292f
            float r5 = androidx.core.widget.d.b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L2f
            android.widget.EdgeEffect r5 = r3.f6292f
            r5.onRelease()
            goto L2f
        L54:
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r1 = r1 * r4
            int r4 = java.lang.Math.round(r1)
            if (r4 == 0) goto L64
            r3.invalidate()
        L64:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.M(int, float):int");
    }

    private void N(boolean z5) {
        if (z5) {
            Y(2, 1);
        } else {
            a0(1);
        }
        this.f6287c1 = getScrollY();
        postInvalidateOnAnimation();
    }

    private boolean O(int i5, int i6, int i7) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i8 = height + scrollY;
        boolean z5 = false;
        boolean z6 = i5 == 33;
        View u5 = u(z6, i6, i7);
        if (u5 == null) {
            u5 = this;
        }
        if (i6 < scrollY || i7 > i8) {
            P(z6 ? i6 - scrollY : i7 - i8, 0, 1, true);
            z5 = true;
        }
        if (u5 != findFocus()) {
            u5.requestFocus(i5);
        }
        return z5;
    }

    private int P(int i5, int i6, int i7, boolean z5) {
        return Q(i5, -1, null, i6, i7, z5);
    }

    private void R(View view) {
        view.getDrawingRect(this.f6286c);
        offsetDescendantRectToMyCoords(view, this.f6286c);
        int g5 = g(this.f6286c);
        if (g5 != 0) {
            scrollBy(0, g5);
        }
    }

    private boolean S(Rect rect, boolean z5) {
        int g5 = g(rect);
        boolean z6 = g5 != 0;
        if (z6) {
            if (z5) {
                scrollBy(0, g5);
                return z6;
            }
            U(0, g5);
        }
        return z6;
    }

    private boolean T(EdgeEffect edgeEffect, int i5) {
        if (i5 > 0) {
            return true;
        }
        return x(-i5) < androidx.core.widget.d.b(edgeEffect) * ((float) getHeight());
    }

    private void V(int i5, int i6, int i7, boolean z5) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f6284b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f6288d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i6 + scrollY, Math.max(0, height - height2))) - scrollY, i7);
            N(z5);
        } else {
            if (!this.f6288d.isFinished()) {
                a();
            }
            scrollBy(i5, i6);
        }
        this.f6284b = AnimationUtils.currentAnimationTimeMillis();
    }

    private boolean Z(MotionEvent motionEvent) {
        boolean z5;
        if (androidx.core.widget.d.b(this.f6290e) != 0.0f) {
            androidx.core.widget.d.d(this.f6290e, 0.0f, motionEvent.getX() / getWidth());
            z5 = true;
        } else {
            z5 = false;
        }
        if (androidx.core.widget.d.b(this.f6292f) == 0.0f) {
            return z5;
        }
        androidx.core.widget.d.d(this.f6292f, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void a() {
        this.f6288d.abortAnimation();
        a0(1);
    }

    private boolean d() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    private boolean e() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    private static int f(int i5, int i6, int i7) {
        if (i6 >= i7 || i5 < 0) {
            return 0;
        }
        return i6 + i5 > i7 ? i7 - i6 : i5;
    }

    private K getScrollFeedbackProvider() {
        if (this.f6294g == null) {
            this.f6294g = K.a(this);
        }
        return this.f6294g;
    }

    private void q(int i5) {
        if (i5 != 0) {
            if (this.f6306x) {
                U(0, i5);
            } else {
                scrollBy(0, i5);
            }
        }
    }

    private boolean r(int i5) {
        if (androidx.core.widget.d.b(this.f6290e) != 0.0f) {
            if (T(this.f6290e, i5)) {
                this.f6290e.onAbsorb(i5);
                return true;
            }
            v(-i5);
            return true;
        }
        if (androidx.core.widget.d.b(this.f6292f) == 0.0f) {
            return false;
        }
        int i6 = -i5;
        if (T(this.f6292f, i6)) {
            this.f6292f.onAbsorb(i6);
            return true;
        }
        v(i6);
        return true;
    }

    private void s() {
        this.f6280Y0 = -1;
        this.f6303l = false;
        L();
        a0(0);
        this.f6290e.onRelease();
        this.f6292f.onRelease();
    }

    private View u(boolean z5, int i5, int i6) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            View view2 = focusables.get(i7);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i5 < bottom && top < i6) {
                boolean z7 = i5 < top && bottom < i6;
                if (view == null) {
                    view = view2;
                    z6 = z7;
                } else {
                    boolean z8 = (z5 && top < view.getTop()) || (!z5 && bottom > view.getBottom());
                    if (z6) {
                        if (z7) {
                            if (!z8) {
                            }
                            view = view2;
                        }
                    } else if (z7) {
                        view = view2;
                        z6 = true;
                    } else {
                        if (!z8) {
                        }
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    private float x(int i5) {
        double log = Math.log((Math.abs(i5) * 0.35f) / (this.f6282a * 0.015f));
        float f5 = f6275k1;
        return (float) (this.f6282a * 0.015f * Math.exp((f5 / (f5 - 1.0d)) * log));
    }

    private boolean z(int i5, int i6) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i6 >= childAt.getTop() - scrollY && i6 < childAt.getBottom() - scrollY && i5 >= childAt.getLeft() && i5 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean J(int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, boolean r20) {
        /*
            r11 = this;
            int r0 = r11.getOverScrollMode()
            int r1 = r11.computeHorizontalScrollRange()
            int r2 = r11.computeHorizontalScrollExtent()
            r3 = 0
            r4 = 1
            if (r1 <= r2) goto L12
            r1 = 1
            goto L13
        L12:
            r1 = 0
        L13:
            int r2 = r11.computeVerticalScrollRange()
            int r5 = r11.computeVerticalScrollExtent()
            if (r2 <= r5) goto L1f
            r2 = 1
            goto L20
        L1f:
            r2 = 0
        L20:
            if (r0 == 0) goto L29
            if (r0 != r4) goto L27
            if (r1 == 0) goto L27
            goto L29
        L27:
            r1 = 0
            goto L2a
        L29:
            r1 = 1
        L2a:
            if (r0 == 0) goto L33
            if (r0 != r4) goto L31
            if (r2 == 0) goto L31
            goto L33
        L31:
            r0 = 0
            goto L34
        L33:
            r0 = 1
        L34:
            int r2 = r14 + r12
            if (r1 != 0) goto L3a
            r1 = 0
            goto L3c
        L3a:
            r1 = r18
        L3c:
            int r5 = r15 + r13
            if (r0 != 0) goto L42
            r0 = 0
            goto L44
        L42:
            r0 = r19
        L44:
            int r6 = -r1
            int r1 = r1 + r16
            int r7 = -r0
            int r0 = r0 + r17
            if (r2 <= r1) goto L4f
            r2 = r1
        L4d:
            r1 = 1
            goto L54
        L4f:
            if (r2 >= r6) goto L53
            r2 = r6
            goto L4d
        L53:
            r1 = 0
        L54:
            if (r5 <= r0) goto L59
            r5 = r0
        L57:
            r0 = 1
            goto L5e
        L59:
            if (r5 >= r7) goto L5d
            r5 = r7
            goto L57
        L5d:
            r0 = 0
        L5e:
            if (r0 == 0) goto L7e
            boolean r6 = r11.y(r4)
            if (r6 != 0) goto L7e
            android.widget.OverScroller r6 = r11.f6288d
            r7 = 0
            int r8 = r11.getScrollRange()
            r9 = 0
            r10 = 0
            r13 = r2
            r14 = r5
            r12 = r6
            r18 = r8
            r15 = 0
            r16 = 0
            r17 = 0
            r12.springBack(r13, r14, r15, r16, r17, r18)
            r6 = r13
            goto L7f
        L7e:
            r6 = r2
        L7f:
            r11.onOverScrolled(r6, r5, r1, r0)
            if (r1 != 0) goto L88
            if (r0 == 0) goto L87
            goto L88
        L87:
            return r3
        L88:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.J(int, int, int, int, int, int, int, int, boolean):boolean");
    }

    public boolean K(int i5) {
        boolean z5 = i5 == 130;
        int height = getHeight();
        if (z5) {
            this.f6286c.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f6286c;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f6286c.top = getScrollY() - height;
            Rect rect2 = this.f6286c;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f6286c;
        int i6 = rect3.top;
        int i7 = height + i6;
        rect3.bottom = i7;
        return O(i5, i6, i7);
    }

    int Q(int i5, int i6, MotionEvent motionEvent, int i7, int i8, boolean z5) {
        int i9;
        int i10;
        VelocityTracker velocityTracker;
        if (i8 == 1) {
            Y(2, i8);
        }
        boolean z6 = false;
        if (i(0, i5, this.f6283a1, this.f6281Z0, i8)) {
            int i11 = i5 - this.f6283a1[1];
            i10 = this.f6281Z0[1];
            i9 = i11;
        } else {
            i9 = i5;
            i10 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z7 = d() && !z5;
        int i12 = i9;
        boolean z8 = J(0, i9, 0, scrollY, 0, scrollRange, 0, 0, true) && !y(i8);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().c(motionEvent.getDeviceId(), motionEvent.getSource(), i6, scrollY2);
        }
        int[] iArr = this.f6283a1;
        iArr[1] = 0;
        p(0, scrollY2, 0, i12 - scrollY2, this.f6281Z0, i8, iArr);
        int i13 = i10 + this.f6281Z0[1];
        int i14 = i12 - this.f6283a1[1];
        int i15 = scrollY + i14;
        if (i15 < 0) {
            if (z7) {
                androidx.core.widget.d.d(this.f6290e, (-i14) / getHeight(), i7 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().b(motionEvent.getDeviceId(), motionEvent.getSource(), i6, true);
                }
                if (!this.f6292f.isFinished()) {
                    this.f6292f.onRelease();
                }
            }
        } else if (i15 > scrollRange && z7) {
            androidx.core.widget.d.d(this.f6292f, i14 / getHeight(), 1.0f - (i7 / getWidth()));
            if (motionEvent != null) {
                getScrollFeedbackProvider().b(motionEvent.getDeviceId(), motionEvent.getSource(), i6, false);
            }
            if (!this.f6290e.isFinished()) {
                this.f6290e.onRelease();
            }
        }
        if (this.f6290e.isFinished() && this.f6292f.isFinished()) {
            z6 = z8;
        } else {
            postInvalidateOnAnimation();
        }
        if (z6 && i8 == 0 && (velocityTracker = this.f6304v) != null) {
            velocityTracker.clear();
        }
        if (i8 == 1) {
            a0(i8);
            this.f6290e.onRelease();
            this.f6292f.onRelease();
        }
        return i13;
    }

    public final void U(int i5, int i6) {
        V(i5, i6, 250, false);
    }

    void W(int i5, int i6, int i7, boolean z5) {
        V(i5 - getScrollX(), i6 - getScrollY(), i7, z5);
    }

    void X(int i5, int i6, boolean z5) {
        W(i5, i6, 250, z5);
    }

    public boolean Y(int i5, int i6) {
        return this.f6293f1.p(i5, i6);
    }

    public void a0(int i5) {
        this.f6293f1.r(i5);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public boolean c(int i5) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i5);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !G(findNextFocus, maxScrollAmount, getHeight())) {
            if (i5 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i5 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i5 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            P(maxScrollAmount, 0, 1, true);
        } else {
            findNextFocus.getDrawingRect(this.f6286c);
            offsetDescendantRectToMyCoords(findNextFocus, this.f6286c);
            P(g(this.f6286c), 0, 1, true);
            findNextFocus.requestFocus(i5);
        }
        if (findFocus != null && findFocus.isFocused() && E(findFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        int i5;
        if (this.f6288d.isFinished()) {
            return;
        }
        this.f6288d.computeScrollOffset();
        int currY = this.f6288d.getCurrY();
        int h5 = h(currY - this.f6287c1);
        this.f6287c1 = currY;
        int[] iArr = this.f6283a1;
        iArr[1] = 0;
        i(0, h5, iArr, null, 1);
        int i6 = h5 - this.f6283a1[1];
        int scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            c.a(this, Math.abs(this.f6288d.getCurrVelocity()));
        }
        if (i6 != 0) {
            int scrollY = getScrollY();
            J(0, i6, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            i5 = scrollRange;
            int scrollY2 = getScrollY() - scrollY;
            int i7 = i6 - scrollY2;
            int[] iArr2 = this.f6283a1;
            iArr2[1] = 0;
            p(0, scrollY2, 0, i7, this.f6281Z0, 1, iArr2);
            i6 = i7 - this.f6283a1[1];
        } else {
            i5 = scrollRange;
        }
        if (i6 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && i5 > 0)) {
                if (i6 < 0) {
                    if (this.f6290e.isFinished()) {
                        this.f6290e.onAbsorb((int) this.f6288d.getCurrVelocity());
                    }
                } else if (this.f6292f.isFinished()) {
                    this.f6292f.onAbsorb((int) this.f6288d.getCurrVelocity());
                }
            }
            a();
        }
        if (this.f6288d.isFinished()) {
            a0(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || t(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f5, float f6, boolean z5) {
        return this.f6293f1.a(f5, f6, z5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f5, float f6) {
        return this.f6293f1.b(f5, f6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i5, int i6, int[] iArr, int[] iArr2) {
        return i(i5, i6, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i5, int i6, int i7, int i8, int[] iArr) {
        return this.f6293f1.f(i5, i6, i7, i8, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i5;
        super.draw(canvas);
        int scrollY = getScrollY();
        int i6 = 0;
        if (!this.f6290e.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                i5 = getPaddingLeft();
            } else {
                i5 = 0;
            }
            if (b.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                min += getPaddingTop();
            }
            canvas.translate(i5, min);
            this.f6290e.setSize(width, height);
            if (this.f6290e.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        if (this.f6292f.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (b.a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            i6 = getPaddingLeft();
        }
        if (b.a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            max -= getPaddingBottom();
        }
        canvas.translate(i6 - width2, max);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f6292f.setSize(width2, height2);
        if (this.f6292f.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(save2);
    }

    protected int g(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i5 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i6 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i5 - verticalFadingEdgeLength : i5;
        int i7 = rect.bottom;
        if (i7 > i6 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i6, (childAt.getBottom() + layoutParams.bottomMargin) - i5);
        }
        if (rect.top >= scrollY || i7 >= i6) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i6 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f6291e1.a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    float getVerticalScrollFactorCompat() {
        if (this.f6295g1 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f6295g1 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f6295g1;
    }

    int h(int i5) {
        int height = getHeight();
        if (i5 > 0 && androidx.core.widget.d.b(this.f6290e) != 0.0f) {
            int round = Math.round(((-height) / 4.0f) * androidx.core.widget.d.d(this.f6290e, ((-i5) * 4.0f) / height, 0.5f));
            if (round != i5) {
                this.f6290e.finish();
            }
            return i5 - round;
        }
        if (i5 >= 0 || androidx.core.widget.d.b(this.f6292f) == 0.0f) {
            return i5;
        }
        float f5 = height;
        int round2 = Math.round((f5 / 4.0f) * androidx.core.widget.d.d(this.f6292f, (i5 * 4.0f) / f5, 0.5f));
        if (round2 != i5) {
            this.f6292f.finish();
        }
        return i5 - round2;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return y(0);
    }

    public boolean i(int i5, int i6, int[] iArr, int[] iArr2, int i7) {
        return this.f6293f1.d(i5, i6, iArr, iArr2, i7);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f6293f1.l();
    }

    @Override // W.E
    public void j(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        H(i8, i9, iArr);
    }

    @Override // W.D
    public void k(View view, int i5, int i6, int i7, int i8, int i9) {
        H(i8, i9, null);
    }

    @Override // W.D
    public boolean l(View view, View view2, int i5, int i6) {
        return (i5 & 2) != 0;
    }

    @Override // W.D
    public void m(View view, View view2, int i5, int i6) {
        this.f6291e1.c(view, view2, i5, i6);
        Y(2, i6);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i5, int i6) {
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // W.D
    public void n(View view, int i5) {
        this.f6291e1.d(view, i5);
        a0(i5);
    }

    @Override // W.D
    public void o(View view, int i5, int i6, int[] iArr, int i7) {
        i(i5, i6, iArr, null, i7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6300j = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f5;
        int i5;
        int i6;
        if (motionEvent.getAction() == 8 && !this.f6303l) {
            if (A.a(motionEvent, 2)) {
                f5 = motionEvent.getAxisValue(9);
                i6 = (int) motionEvent.getX();
                i5 = 9;
            } else if (A.a(motionEvent, 4194304)) {
                float axisValue = motionEvent.getAxisValue(26);
                i6 = getWidth() / 2;
                f5 = axisValue;
                i5 = 26;
            } else {
                f5 = 0.0f;
                i5 = 0;
                i6 = 0;
            }
            if (f5 != 0.0f) {
                Q(-((int) (f5 * getVerticalScrollFactorCompat())), i5, motionEvent, i6, 1, A.a(motionEvent, 8194));
                if (i5 == 0) {
                    return true;
                }
                this.f6301j1.g(motionEvent, i5);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z5 = true;
        if (action == 2 && this.f6303l) {
            return true;
        }
        int i5 = action & Utils.MAX_STRENGTH_VALUE;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    int i6 = this.f6280Y0;
                    if (i6 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i6);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i6 + " in onInterceptTouchEvent");
                        } else {
                            int y5 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y5 - this.f6296h) > this.f6307y && (2 & getNestedScrollAxes()) == 0) {
                                this.f6303l = true;
                                this.f6296h = y5;
                                C();
                                this.f6304v.addMovement(motionEvent);
                                this.f6285b1 = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i5 != 3) {
                    if (i5 == 6) {
                        I(motionEvent);
                    }
                }
            }
            this.f6303l = false;
            this.f6280Y0 = -1;
            L();
            if (this.f6288d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            a0(0);
        } else {
            int y6 = (int) motionEvent.getY();
            if (z((int) motionEvent.getX(), y6)) {
                this.f6296h = y6;
                this.f6280Y0 = motionEvent.getPointerId(0);
                A();
                this.f6304v.addMovement(motionEvent);
                this.f6288d.computeScrollOffset();
                if (!Z(motionEvent) && this.f6288d.isFinished()) {
                    z5 = false;
                }
                this.f6303l = z5;
                Y(2, 0);
            } else {
                if (!Z(motionEvent) && this.f6288d.isFinished()) {
                    z5 = false;
                }
                this.f6303l = z5;
                L();
            }
        }
        return this.f6303l;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        int i9 = 0;
        this.f6298i = false;
        View view = this.f6302k;
        if (view != null && F(view, this)) {
            R(this.f6302k);
        }
        this.f6302k = null;
        if (!this.f6300j) {
            if (this.f6289d1 != null) {
                scrollTo(getScrollX(), this.f6289d1.f6308a);
                this.f6289d1 = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i9 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i8 - i6) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int f5 = f(scrollY, paddingTop, i9);
            if (f5 != scrollY) {
                scrollTo(getScrollX(), f5);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f6300j = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        if (this.f6305w && View.MeasureSpec.getMode(i6) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z5) {
        if (z5) {
            return false;
        }
        dispatchNestedFling(0.0f, f6, true);
        v((int) f6);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        return dispatchNestedPreFling(f5, f6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
        o(view, i5, i6, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        H(i8, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i5) {
        m(view, view2, i5, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i5, int i6, boolean z5, boolean z6) {
        super.scrollTo(i5, i6);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i5, Rect rect) {
        if (i5 == 2) {
            i5 = 130;
        } else if (i5 == 1) {
            i5 = 33;
        }
        View findNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i5) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i5);
        if (findNextFocus == null || E(findNextFocus)) {
            return false;
        }
        return findNextFocus.requestFocus(i5, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f6289d1 = savedState;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6308a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i5, int i6, int i7, int i8) {
        super.onScrollChanged(i5, i6, i7, i8);
        e eVar = this.f6297h1;
        if (eVar != null) {
            eVar.a(this, i5, i6, i7, i8);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !G(findFocus, 0, i8)) {
            return;
        }
        findFocus.getDrawingRect(this.f6286c);
        offsetDescendantRectToMyCoords(findFocus, this.f6286c);
        q(g(this.f6286c));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i5) {
        return l(view, view2, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        n(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NestedScrollView nestedScrollView;
        ViewParent parent;
        C();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f6285b1 = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(0.0f, this.f6285b1);
        if (actionMasked == 0) {
            nestedScrollView = this;
            if (getChildCount() == 0) {
                return false;
            }
            if (nestedScrollView.f6303l && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!nestedScrollView.f6288d.isFinished()) {
                a();
            }
            D((int) motionEvent.getY(), motionEvent.getPointerId(0));
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f6280Y0);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f6280Y0 + " in onTouchEvent");
                } else {
                    int y5 = (int) motionEvent.getY(findPointerIndex);
                    int i5 = this.f6296h - y5;
                    int M5 = i5 - M(i5, motionEvent.getX(findPointerIndex));
                    if (!this.f6303l && Math.abs(M5) > this.f6307y) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f6303l = true;
                        M5 = M5 > 0 ? M5 - this.f6307y : M5 + this.f6307y;
                    }
                    int i6 = M5;
                    if (this.f6303l) {
                        nestedScrollView = this;
                        int Q5 = nestedScrollView.Q(i6, 1, motionEvent, (int) motionEvent.getX(findPointerIndex), 0, false);
                        nestedScrollView.f6296h = y5 - Q5;
                        nestedScrollView.f6285b1 += Q5;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f6303l && getChildCount() > 0 && this.f6288d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                s();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f6296h = (int) motionEvent.getY(actionIndex);
                this.f6280Y0 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                I(motionEvent);
                this.f6296h = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f6280Y0));
            }
            nestedScrollView = this;
        } else {
            nestedScrollView = this;
            VelocityTracker velocityTracker = nestedScrollView.f6304v;
            velocityTracker.computeCurrentVelocity(FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, nestedScrollView.f6279X0);
            int yVelocity = (int) velocityTracker.getYVelocity(nestedScrollView.f6280Y0);
            if (Math.abs(yVelocity) >= nestedScrollView.f6278W0) {
                if (!r(yVelocity)) {
                    int i7 = -yVelocity;
                    float f5 = i7;
                    if (!dispatchNestedPreFling(0.0f, f5)) {
                        dispatchNestedFling(0.0f, f5, true);
                        v(i7);
                    }
                }
            } else if (nestedScrollView.f6288d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            s();
        }
        VelocityTracker velocityTracker2 = nestedScrollView.f6304v;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public void p(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        this.f6293f1.e(i5, i6, i7, i8, iArr, i9, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f6298i) {
            this.f6302k = view2;
        } else {
            R(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return S(rect, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        if (z5) {
            L();
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f6298i = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i5, int i6) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int f5 = f(i5, width, width2);
            int f6 = f(i6, height, height2);
            if (f5 == getScrollX() && f6 == getScrollY()) {
                return;
            }
            super.scrollTo(f5, f6);
        }
    }

    public void setFillViewport(boolean z5) {
        if (z5 != this.f6305w) {
            this.f6305w = z5;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        this.f6293f1.m(z5);
    }

    public void setOnScrollChangeListener(e eVar) {
        this.f6297h1 = eVar;
    }

    public void setSmoothScrollingEnabled(boolean z5) {
        this.f6306x = z5;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i5) {
        return Y(i5, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        a0(0);
    }

    public boolean t(KeyEvent keyEvent) {
        this.f6286c.setEmpty();
        if (!e()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View findFocus = findFocus();
                if (findFocus == this) {
                    findFocus = null;
                }
                View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
                if (findNextFocus != null && findNextFocus != this && findNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? w(33) : c(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? w(130) : c(130);
            }
            if (keyCode == 62) {
                K(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
            if (keyCode == 92) {
                return w(33);
            }
            if (keyCode == 93) {
                return w(130);
            }
            if (keyCode == 122) {
                K(33);
                return false;
            }
            if (keyCode == 123) {
                K(130);
                return false;
            }
        }
        return false;
    }

    public void v(int i5) {
        if (getChildCount() > 0) {
            this.f6288d.fling(getScrollX(), getScrollY(), 0, i5, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            N(true);
            if (Build.VERSION.SDK_INT >= 35) {
                c.a(this, Math.abs(this.f6288d.getCurrVelocity()));
            }
        }
    }

    public boolean w(int i5) {
        int childCount;
        boolean z5 = i5 == 130;
        int height = getHeight();
        Rect rect = this.f6286c;
        rect.top = 0;
        rect.bottom = height;
        if (z5 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f6286c.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f6286c;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f6286c;
        return O(i5, rect3.top, rect3.bottom);
    }

    public boolean y(int i5) {
        return this.f6293f1.k(i5);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f6286c = new Rect();
        this.f6298i = true;
        this.f6300j = false;
        this.f6302k = null;
        this.f6303l = false;
        this.f6306x = true;
        this.f6280Y0 = -1;
        this.f6281Z0 = new int[2];
        this.f6283a1 = new int[2];
        d dVar = new d();
        this.f6299i1 = dVar;
        this.f6301j1 = new C0380o(getContext(), dVar);
        this.f6290e = androidx.core.widget.d.a(context, attributeSet);
        this.f6292f = androidx.core.widget.d.a(context, attributeSet);
        this.f6282a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        B();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6277m1, i5, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f6291e1 = new F(this);
        this.f6293f1 = new C(this);
        setNestedScrollingEnabled(true);
        X.o0(this, f6276l1);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5) {
        if (getChildCount() <= 0) {
            super.addView(view, i5);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i5, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
