package androidx.coordinatorlayout.widget;

import W.AbstractC0387s;
import W.C0398x0;
import W.D;
import W.E;
import W.F;
import W.G;
import W.X;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.customview.view.AbsSavedState;
import com.appff.haptic.base.Utils;
import j$.util.DesugarCollections;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class CoordinatorLayout extends ViewGroup implements D, E {

    /* renamed from: a1, reason: collision with root package name */
    static final String f6033a1;

    /* renamed from: b1, reason: collision with root package name */
    static final Class[] f6034b1;

    /* renamed from: c1, reason: collision with root package name */
    static final ThreadLocal f6035c1;

    /* renamed from: d1, reason: collision with root package name */
    static final Comparator f6036d1;

    /* renamed from: e1, reason: collision with root package name */
    private static final V.d f6037e1;

    /* renamed from: W0, reason: collision with root package name */
    private Drawable f6038W0;

    /* renamed from: X0, reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f6039X0;

    /* renamed from: Y0, reason: collision with root package name */
    private G f6040Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private final F f6041Z0;

    /* renamed from: a, reason: collision with root package name */
    private final List f6042a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.b f6043b;

    /* renamed from: c, reason: collision with root package name */
    private final List f6044c;

    /* renamed from: d, reason: collision with root package name */
    private final List f6045d;

    /* renamed from: e, reason: collision with root package name */
    private Paint f6046e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f6047f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f6048g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6049h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f6050i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f6051j;

    /* renamed from: k, reason: collision with root package name */
    private View f6052k;

    /* renamed from: l, reason: collision with root package name */
    private View f6053l;

    /* renamed from: v, reason: collision with root package name */
    private g f6054v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f6055w;

    /* renamed from: x, reason: collision with root package name */
    private C0398x0 f6056x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f6057y;

    class a implements G {
        a() {
        }

        @Override // W.G
        public C0398x0 a(View view, C0398x0 c0398x0) {
            return CoordinatorLayout.this.W(c0398x0);
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c {
        public c() {
        }

        public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i5, int i6) {
            if (i6 == 0) {
                return z(coordinatorLayout, view, view2, view3, i5);
            }
            return false;
        }

        public void B(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i5) {
            if (i5 == 0) {
                B(coordinatorLayout, view, view2);
            }
        }

        public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, View view) {
            return d(coordinatorLayout, view) > 0.0f;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        public int c(CoordinatorLayout coordinatorLayout, View view) {
            return -16777216;
        }

        public float d(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public void g(f fVar) {
        }

        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void j() {
        }

        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean l(CoordinatorLayout coordinatorLayout, View view, int i5) {
            return false;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7, int i8) {
            return false;
        }

        public boolean n(CoordinatorLayout coordinatorLayout, View view, View view2, float f5, float f6, boolean z5) {
            return false;
        }

        public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f5, float f6) {
            return false;
        }

        public void p(CoordinatorLayout coordinatorLayout, View view, View view2, int i5, int i6, int[] iArr) {
        }

        public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i5, int i6, int[] iArr, int i7) {
            if (i7 == 0) {
                p(coordinatorLayout, view, view2, i5, i6, iArr);
            }
        }

        public void r(CoordinatorLayout coordinatorLayout, View view, View view2, int i5, int i6, int i7, int i8) {
        }

        public void s(CoordinatorLayout coordinatorLayout, View view, View view2, int i5, int i6, int i7, int i8, int i9) {
            if (i9 == 0) {
                r(coordinatorLayout, view, view2, i5, i6, i7, i8);
            }
        }

        public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
            iArr[0] = iArr[0] + i7;
            iArr[1] = iArr[1] + i8;
            s(coordinatorLayout, view, view2, i5, i6, i7, i8, i9);
        }

        public void u(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i5) {
        }

        public void v(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i5, int i6) {
            if (i6 == 0) {
                u(coordinatorLayout, view, view2, view3, i5);
            }
        }

        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z5) {
            return false;
        }

        public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean z(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i5) {
            return false;
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public C0398x0 f(CoordinatorLayout coordinatorLayout, View view, C0398x0 c0398x0) {
            return c0398x0;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface d {
        Class value();
    }

    private class e implements ViewGroup.OnHierarchyChangeListener {
        e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f6039X0;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.H(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f6039X0;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    class g implements ViewTreeObserver.OnPreDrawListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.H(0);
            return true;
        }
    }

    static class h implements Comparator {
        h() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float N5 = X.N(view);
            float N6 = X.N(view2);
            if (N5 > N6) {
                return -1;
            }
            return N5 < N6 ? 1 : 0;
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f6033a1 = r02 != null ? r02.getName() : null;
        f6036d1 = new h();
        f6034b1 = new Class[]{Context.class, AttributeSet.class};
        f6035c1 = new ThreadLocal();
        f6037e1 = new V.f(12);
    }

    public CoordinatorLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, I.a.f899a);
    }

    private boolean A(View view) {
        return this.f6043b.j(view);
    }

    private void C(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        Rect a5 = a();
        a5.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f6056x != null && X.z(this) && !X.z(view)) {
            a5.left += this.f6056x.i();
            a5.top += this.f6056x.k();
            a5.right -= this.f6056x.j();
            a5.bottom -= this.f6056x.h();
        }
        Rect a6 = a();
        AbstractC0387s.a(S(fVar.f6063c), view.getMeasuredWidth(), view.getMeasuredHeight(), a5, a6, i5);
        view.layout(a6.left, a6.top, a6.right, a6.bottom);
        O(a5);
        O(a6);
    }

    private void D(View view, View view2, int i5) {
        Rect a5 = a();
        Rect a6 = a();
        try {
            t(view2, a5);
            u(view, i5, a5, a6);
            view.layout(a6.left, a6.top, a6.right, a6.bottom);
        } finally {
            O(a5);
            O(a6);
        }
    }

    private void E(View view, int i5, int i6) {
        f fVar = (f) view.getLayoutParams();
        int b5 = AbstractC0387s.b(T(fVar.f6063c), i6);
        int i7 = b5 & 7;
        int i8 = b5 & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i6 == 1) {
            i5 = width - i5;
        }
        int w5 = w(i5) - measuredWidth;
        if (i7 == 1) {
            w5 += measuredWidth / 2;
        } else if (i7 == 5) {
            w5 += measuredWidth;
        }
        int i9 = i8 != 16 ? i8 != 80 ? 0 : measuredHeight : measuredHeight / 2;
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(w5, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i9, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    private void F(View view, Rect rect, int i5) {
        boolean z5;
        boolean z6;
        int width;
        int i6;
        int i7;
        int i8;
        int height;
        int i9;
        int i10;
        int i11;
        if (X.T(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            c e5 = fVar.e();
            Rect a5 = a();
            Rect a6 = a();
            a6.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (e5 == null || !e5.b(this, view, a5)) {
                a5.set(a6);
            } else if (!a6.contains(a5)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + a5.toShortString() + " | Bounds:" + a6.toShortString());
            }
            O(a6);
            if (a5.isEmpty()) {
                O(a5);
                return;
            }
            int b5 = AbstractC0387s.b(fVar.f6068h, i5);
            boolean z7 = true;
            if ((b5 & 48) != 48 || (i10 = (a5.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f6070j) >= (i11 = rect.top)) {
                z5 = false;
            } else {
                V(view, i11 - i10);
                z5 = true;
            }
            if ((b5 & 80) == 80 && (height = ((getHeight() - a5.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f6070j) < (i9 = rect.bottom)) {
                V(view, height - i9);
                z5 = true;
            }
            if (!z5) {
                V(view, 0);
            }
            if ((b5 & 3) != 3 || (i7 = (a5.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f6069i) >= (i8 = rect.left)) {
                z6 = false;
            } else {
                U(view, i8 - i7);
                z6 = true;
            }
            if ((b5 & 5) != 5 || (width = ((getWidth() - a5.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f6069i) >= (i6 = rect.right)) {
                z7 = z6;
            } else {
                U(view, width - i6);
            }
            if (!z7) {
                U(view, 0);
            }
            O(a5);
        }
    }

    static c K(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f6033a1;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal threadLocal = f6035c1;
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f6034b1);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (c) constructor.newInstance(context, attributeSet);
        } catch (Exception e5) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e5);
        }
    }

    private boolean L(MotionEvent motionEvent, int i5) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f6044c;
        z(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z5 = false;
        boolean z6 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) list.get(i6);
            f fVar = (f) view.getLayoutParams();
            c e5 = fVar.e();
            if (!(z5 || z6) || actionMasked == 0) {
                if (!z5 && e5 != null) {
                    if (i5 == 0) {
                        z5 = e5.k(this, view, motionEvent);
                    } else if (i5 == 1) {
                        z5 = e5.D(this, view, motionEvent);
                    }
                    if (z5) {
                        this.f6052k = view;
                    }
                }
                boolean c5 = fVar.c();
                boolean h5 = fVar.h(this, view);
                z6 = h5 && !c5;
                if (h5 && !z6) {
                    break;
                }
            } else if (e5 != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i5 == 0) {
                    e5.k(this, view, motionEvent2);
                } else if (i5 == 1) {
                    e5.D(this, view, motionEvent2);
                }
            }
        }
        list.clear();
        return z5;
    }

    private void M() {
        this.f6042a.clear();
        this.f6043b.c();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            f y5 = y(childAt);
            y5.d(this, childAt);
            this.f6043b.b(childAt);
            for (int i6 = 0; i6 < childCount; i6++) {
                if (i6 != i5) {
                    View childAt2 = getChildAt(i6);
                    if (y5.b(this, childAt, childAt2)) {
                        if (!this.f6043b.d(childAt2)) {
                            this.f6043b.b(childAt2);
                        }
                        this.f6043b.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f6042a.addAll(this.f6043b.i());
        Collections.reverse(this.f6042a);
    }

    private static void O(Rect rect) {
        rect.setEmpty();
        f6037e1.a(rect);
    }

    private void Q(boolean z5) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            c e5 = ((f) childAt.getLayoutParams()).e();
            if (e5 != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z5) {
                    e5.k(this, childAt, obtain);
                } else {
                    e5.D(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            ((f) getChildAt(i6).getLayoutParams()).l();
        }
        this.f6052k = null;
        this.f6049h = false;
    }

    private static int R(int i5) {
        if (i5 == 0) {
            return 17;
        }
        return i5;
    }

    private static int S(int i5) {
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        return (i5 & 112) == 0 ? i5 | 48 : i5;
    }

    private static int T(int i5) {
        if (i5 == 0) {
            return 8388661;
        }
        return i5;
    }

    private void U(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        int i6 = fVar.f6069i;
        if (i6 != i5) {
            X.Y(view, i5 - i6);
            fVar.f6069i = i5;
        }
    }

    private void V(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        int i6 = fVar.f6070j;
        if (i6 != i5) {
            X.Z(view, i5 - i6);
            fVar.f6070j = i5;
        }
    }

    private void X() {
        if (!X.z(this)) {
            X.B0(this, null);
            return;
        }
        if (this.f6040Y0 == null) {
            this.f6040Y0 = new a();
        }
        X.B0(this, this.f6040Y0);
        setSystemUiVisibility(1280);
    }

    private static Rect a() {
        Rect rect = (Rect) f6037e1.b();
        return rect == null ? new Rect() : rect;
    }

    private static int c(int i5, int i6, int i7) {
        return i5 < i6 ? i6 : i5 > i7 ? i7 : i5;
    }

    private void d(f fVar, Rect rect, int i5, int i6) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i5) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i6) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(max, max2, i5 + max, i6 + max2);
    }

    private C0398x0 e(C0398x0 c0398x0) {
        c e5;
        if (c0398x0.n()) {
            return c0398x0;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (X.z(childAt) && (e5 = ((f) childAt.getLayoutParams()).e()) != null) {
                c0398x0 = e5.f(this, childAt, c0398x0);
                if (c0398x0.n()) {
                    return c0398x0;
                }
            }
        }
        return c0398x0;
    }

    private void v(View view, int i5, Rect rect, Rect rect2, f fVar, int i6, int i7) {
        int b5 = AbstractC0387s.b(R(fVar.f6063c), i5);
        int b6 = AbstractC0387s.b(S(fVar.f6064d), i5);
        int i8 = b5 & 7;
        int i9 = b5 & 112;
        int i10 = b6 & 7;
        int i11 = b6 & 112;
        int width = i10 != 1 ? i10 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i11 != 16 ? i11 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i8 == 1) {
            width -= i6 / 2;
        } else if (i8 != 5) {
            width -= i6;
        }
        if (i9 == 16) {
            height -= i7 / 2;
        } else if (i9 != 80) {
            height -= i7;
        }
        rect2.set(width, height, i6 + width, i7 + height);
    }

    private int w(int i5) {
        int[] iArr = this.f6051j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i5);
            return 0;
        }
        if (i5 >= 0 && i5 < iArr.length) {
            return iArr[i5];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i5 + " out of range for " + this);
        return 0;
    }

    private void z(List list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i5) : i5));
        }
        Comparator comparator = f6036d1;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    public boolean B(View view, int i5, int i6) {
        Rect a5 = a();
        t(view, a5);
        try {
            return a5.contains(i5, i6);
        } finally {
            O(a5);
        }
    }

    void G(View view, int i5) {
        c e5;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f6071k != null) {
            Rect a5 = a();
            Rect a6 = a();
            Rect a7 = a();
            t(fVar.f6071k, a5);
            q(view, false, a6);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            v(view, i5, a5, a7, fVar, measuredWidth, measuredHeight);
            boolean z5 = (a7.left == a6.left && a7.top == a6.top) ? false : true;
            d(fVar, a7, measuredWidth, measuredHeight);
            int i6 = a7.left - a6.left;
            int i7 = a7.top - a6.top;
            if (i6 != 0) {
                X.Y(view, i6);
            }
            if (i7 != 0) {
                X.Z(view, i7);
            }
            if (z5 && (e5 = fVar.e()) != null) {
                e5.h(this, view, fVar.f6071k);
            }
            O(a5);
            O(a6);
            O(a7);
        }
    }

    final void H(int i5) {
        boolean z5;
        int C5 = X.C(this);
        int size = this.f6042a.size();
        Rect a5 = a();
        Rect a6 = a();
        Rect a7 = a();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) this.f6042a.get(i6);
            f fVar = (f) view.getLayoutParams();
            if (i5 != 0 || view.getVisibility() != 8) {
                for (int i7 = 0; i7 < i6; i7++) {
                    if (fVar.f6072l == ((View) this.f6042a.get(i7))) {
                        G(view, C5);
                    }
                }
                q(view, true, a6);
                if (fVar.f6067g != 0 && !a6.isEmpty()) {
                    int b5 = AbstractC0387s.b(fVar.f6067g, C5);
                    int i8 = b5 & 112;
                    if (i8 == 48) {
                        a5.top = Math.max(a5.top, a6.bottom);
                    } else if (i8 == 80) {
                        a5.bottom = Math.max(a5.bottom, getHeight() - a6.top);
                    }
                    int i9 = b5 & 7;
                    if (i9 == 3) {
                        a5.left = Math.max(a5.left, a6.right);
                    } else if (i9 == 5) {
                        a5.right = Math.max(a5.right, getWidth() - a6.left);
                    }
                }
                if (fVar.f6068h != 0 && view.getVisibility() == 0) {
                    F(view, a5, C5);
                }
                if (i5 != 2) {
                    x(view, a7);
                    if (!a7.equals(a6)) {
                        N(view, a6);
                    }
                }
                for (int i10 = i6 + 1; i10 < size; i10++) {
                    View view2 = (View) this.f6042a.get(i10);
                    f fVar2 = (f) view2.getLayoutParams();
                    c e5 = fVar2.e();
                    if (e5 != null && e5.e(this, view2, view)) {
                        if (i5 == 0 && fVar2.f()) {
                            fVar2.j();
                        } else {
                            if (i5 != 2) {
                                z5 = e5.h(this, view2, view);
                            } else {
                                e5.i(this, view2, view);
                                z5 = true;
                            }
                            if (i5 == 1) {
                                fVar2.o(z5);
                            }
                        }
                    }
                }
            }
        }
        O(a5);
        O(a6);
        O(a7);
    }

    public void I(View view, int i5) {
        f fVar = (f) view.getLayoutParams();
        if (fVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.f6071k;
        if (view2 != null) {
            D(view, view2, i5);
            return;
        }
        int i6 = fVar.f6065e;
        if (i6 >= 0) {
            E(view, i6, i5);
        } else {
            C(view, i5);
        }
    }

    public void J(View view, int i5, int i6, int i7, int i8) {
        measureChildWithMargins(view, i5, i6, i7, i8);
    }

    void N(View view, Rect rect) {
        ((f) view.getLayoutParams()).p(rect);
    }

    void P() {
        if (this.f6050i && this.f6054v != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f6054v);
        }
        this.f6055w = false;
    }

    final C0398x0 W(C0398x0 c0398x0) {
        if (V.b.a(this.f6056x, c0398x0)) {
            return c0398x0;
        }
        this.f6056x = c0398x0;
        boolean z5 = false;
        boolean z6 = c0398x0 != null && c0398x0.k() > 0;
        this.f6057y = z6;
        if (!z6 && getBackground() == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        C0398x0 e5 = e(c0398x0);
        requestLayout();
        return e5;
    }

    void b() {
        if (this.f6050i) {
            if (this.f6054v == null) {
                this.f6054v = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f6054v);
        }
        this.f6055w = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j5) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f6061a;
        if (cVar != null) {
            float d5 = cVar.d(this, view);
            if (d5 > 0.0f) {
                if (this.f6046e == null) {
                    this.f6046e = new Paint();
                }
                this.f6046e.setColor(fVar.f6061a.c(this, view));
                this.f6046e.setAlpha(c(Math.round(d5 * 255.0f), 0, Utils.MAX_STRENGTH_VALUE));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f6046e);
                canvas.restoreToCount(save);
                return super.drawChild(canvas, view, j5);
            }
        }
        return super.drawChild(canvas, view, j5);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f6038W0;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public void f(View view) {
        List g5 = this.f6043b.g(view);
        if (g5 == null || g5.isEmpty()) {
            return;
        }
        for (int i5 = 0; i5 < g5.size(); i5++) {
            View view2 = (View) g5.get(i5);
            c e5 = ((f) view2.getLayoutParams()).e();
            if (e5 != null) {
                e5.h(this, view2, view);
            }
        }
    }

    void g() {
        int childCount = getChildCount();
        boolean z5 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            }
            if (A(getChildAt(i5))) {
                z5 = true;
                break;
            }
            i5++;
        }
        if (z5 != this.f6055w) {
            if (z5) {
                b();
            } else {
                P();
            }
        }
    }

    final List<View> getDependencySortedChildren() {
        M();
        return DesugarCollections.unmodifiableList(this.f6042a);
    }

    public final C0398x0 getLastWindowInsets() {
        return this.f6056x;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f6041Z0.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f6038W0;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    @Override // W.E
    public void j(View view, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        c e5;
        int childCount = getChildCount();
        boolean z5 = false;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.i(i9) && (e5 = fVar.e()) != null) {
                    int[] iArr2 = this.f6047f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    e5.t(this, childAt, view, i5, i6, i7, i8, i9, iArr2);
                    int[] iArr3 = this.f6047f;
                    i10 = i7 > 0 ? Math.max(i10, iArr3[0]) : Math.min(i10, iArr3[0]);
                    int[] iArr4 = this.f6047f;
                    i11 = i8 > 0 ? Math.max(i11, iArr4[1]) : Math.min(i11, iArr4[1]);
                    z5 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i10;
        iArr[1] = iArr[1] + i11;
        if (z5) {
            H(1);
        }
    }

    @Override // W.D
    public void k(View view, int i5, int i6, int i7, int i8, int i9) {
        j(view, i5, i6, i7, i8, 0, this.f6048g);
    }

    @Override // W.D
    public boolean l(View view, View view2, int i5, int i6) {
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c e5 = fVar.e();
                if (e5 != null) {
                    boolean A5 = e5.A(this, childAt, view, view2, i5, i6);
                    z5 |= A5;
                    fVar.q(i6, A5);
                } else {
                    fVar.q(i6, false);
                }
            }
        }
        return z5;
    }

    @Override // W.D
    public void m(View view, View view2, int i5, int i6) {
        c e5;
        View view3;
        View view4;
        int i7;
        int i8;
        this.f6041Z0.c(view, view2, i5, i6);
        this.f6053l = view2;
        int childCount = getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = getChildAt(i9);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.i(i6) && (e5 = fVar.e()) != null) {
                view3 = view;
                view4 = view2;
                i7 = i5;
                i8 = i6;
                e5.v(this, childAt, view3, view4, i7, i8);
            } else {
                view3 = view;
                view4 = view2;
                i7 = i5;
                i8 = i6;
            }
            i9++;
            view = view3;
            view2 = view4;
            i5 = i7;
            i6 = i8;
        }
    }

    @Override // W.D
    public void n(View view, int i5) {
        this.f6041Z0.d(view, i5);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.i(i5)) {
                c e5 = fVar.e();
                if (e5 != null) {
                    e5.C(this, childAt, view, i5);
                }
                fVar.k(i5);
                fVar.j();
            }
        }
        this.f6053l = null;
    }

    @Override // W.D
    public void o(View view, int i5, int i6, int[] iArr, int i7) {
        c e5;
        int childCount = getChildCount();
        boolean z5 = false;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.i(i7) && (e5 = fVar.e()) != null) {
                    int[] iArr2 = this.f6047f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    e5.q(this, childAt, view, i5, i6, iArr2, i7);
                    int[] iArr3 = this.f6047f;
                    i8 = i5 > 0 ? Math.max(i8, iArr3[0]) : Math.min(i8, iArr3[0]);
                    int[] iArr4 = this.f6047f;
                    i9 = i6 > 0 ? Math.max(i9, iArr4[1]) : Math.min(i9, iArr4[1]);
                    z5 = true;
                }
            }
        }
        iArr[0] = i8;
        iArr[1] = i9;
        if (z5) {
            H(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q(false);
        if (this.f6055w) {
            if (this.f6054v == null) {
                this.f6054v = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f6054v);
        }
        if (this.f6056x == null && X.z(this)) {
            X.l0(this);
        }
        this.f6050i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Q(false);
        if (this.f6055w && this.f6054v != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f6054v);
        }
        View view = this.f6053l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f6050i = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f6057y || this.f6038W0 == null) {
            return;
        }
        C0398x0 c0398x0 = this.f6056x;
        int k5 = c0398x0 != null ? c0398x0.k() : 0;
        if (k5 > 0) {
            this.f6038W0.setBounds(0, 0, getWidth(), k5);
            this.f6038W0.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Q(true);
        }
        boolean L5 = L(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return L5;
        }
        Q(true);
        return L5;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        c e5;
        int C5 = X.C(this);
        int size = this.f6042a.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view = (View) this.f6042a.get(i9);
            if (view.getVisibility() != 8 && ((e5 = ((f) view.getLayoutParams()).e()) == null || !e5.l(this, view, C5))) {
                I(view, C5);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z5) {
        c e5;
        View view2;
        float f7;
        float f8;
        boolean z6;
        int childCount = getChildCount();
        int i5 = 0;
        boolean z7 = false;
        while (i5 < childCount) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.i(0) && (e5 = fVar.e()) != null) {
                    view2 = view;
                    f7 = f5;
                    f8 = f6;
                    z6 = z5;
                    z7 |= e5.n(this, childAt, view2, f7, f8, z6);
                    i5++;
                    view = view2;
                    f5 = f7;
                    f6 = f8;
                    z5 = z6;
                }
            }
            view2 = view;
            f7 = f5;
            f8 = f6;
            z6 = z5;
            i5++;
            view = view2;
            f5 = f7;
            f6 = f8;
            z5 = z6;
        }
        if (z7) {
            H(1);
        }
        return z7;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        c e5;
        View view2;
        float f7;
        float f8;
        int childCount = getChildCount();
        int i5 = 0;
        boolean z5 = false;
        while (i5 < childCount) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.i(0) && (e5 = fVar.e()) != null) {
                    view2 = view;
                    f7 = f5;
                    f8 = f6;
                    z5 |= e5.o(this, childAt, view2, f7, f8);
                    i5++;
                    view = view2;
                    f5 = f7;
                    f6 = f8;
                }
            }
            view2 = view;
            f7 = f5;
            f8 = f6;
            i5++;
            view = view2;
            f5 = f7;
            f6 = f8;
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
        o(view, i5, i6, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        k(view, i5, i6, i7, i8, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i5) {
        m(view, view2, i5, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.i());
        SparseArray sparseArray = savedState.f6058c;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int id = childAt.getId();
            c e5 = y(childAt).e();
            if (id != -1 && e5 != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                e5.x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable y5;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int id = childAt.getId();
            c e5 = ((f) childAt.getLayoutParams()).e();
            if (id != -1 && e5 != null && (y5 = e5.y(this, childAt)) != null) {
                sparseArray.append(id, y5);
            }
        }
        savedState.f6058c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i5) {
        return l(view, view2, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        n(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.getActionMasked()
            android.view.View r3 = r0.f6052k
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.L(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = 0
            goto L2c
        L17:
            r3 = 0
        L18:
            android.view.View r6 = r0.f6052k
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.e()
            if (r6 == 0) goto L15
            android.view.View r7 = r0.f6052k
            boolean r6 = r6.D(r0, r7, r1)
        L2c:
            android.view.View r7 = r0.f6052k
            r8 = 0
            if (r7 != 0) goto L37
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L4a
        L37:
            if (r3 == 0) goto L4a
            long r9 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r11 = r9
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L4a:
            if (r8 == 0) goto L4f
            r8.recycle()
        L4f:
            if (r2 == r4) goto L56
            r1 = 3
            if (r2 != r1) goto L55
            goto L56
        L55:
            return r6
        L56:
            r0.Q(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    void q(View view, boolean z5, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z5) {
            t(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List r(View view) {
        List h5 = this.f6043b.h(view);
        this.f6045d.clear();
        if (h5 != null) {
            this.f6045d.addAll(h5);
        }
        return this.f6045d;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        c e5 = ((f) view.getLayoutParams()).e();
        if (e5 == null || !e5.w(this, view, rect, z5)) {
            return super.requestChildRectangleOnScreen(view, rect, z5);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        super.requestDisallowInterceptTouchEvent(z5);
        if (!z5 || this.f6049h) {
            return;
        }
        Q(false);
        this.f6049h = true;
    }

    public List s(View view) {
        List g5 = this.f6043b.g(view);
        this.f6045d.clear();
        if (g5 != null) {
            this.f6045d.addAll(g5);
        }
        return this.f6045d;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z5) {
        super.setFitsSystemWindows(z5);
        X();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f6039X0 = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f6038W0;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f6038W0 = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f6038W0.setState(getDrawableState());
                }
                N.a.m(this.f6038W0, X.C(this));
                this.f6038W0.setVisible(getVisibility() == 0, false);
                this.f6038W0.setCallback(this);
            }
            X.f0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i5) {
        setStatusBarBackground(new ColorDrawable(i5));
    }

    public void setStatusBarBackgroundResource(int i5) {
        setStatusBarBackground(i5 != 0 ? androidx.core.content.b.f(getContext(), i5) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        boolean z5 = i5 == 0;
        Drawable drawable = this.f6038W0;
        if (drawable == null || drawable.isVisible() == z5) {
            return;
        }
        this.f6038W0.setVisible(z5, false);
    }

    void t(View view, Rect rect) {
        androidx.coordinatorlayout.widget.c.a(this, view, rect);
    }

    void u(View view, int i5, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        v(view, i5, rect, rect2, fVar, measuredWidth, measuredHeight);
        d(fVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f6038W0;
    }

    void x(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    f y(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f6062b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.n(behavior);
                fVar.f6062b = true;
                return fVar;
            }
            d dVar = null;
            for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                dVar = (d) cls.getAnnotation(d.class);
                if (dVar != null) {
                    break;
                }
            }
            if (dVar != null) {
                try {
                    fVar.n((c) dVar.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e5) {
                    Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e5);
                }
            }
            fVar.f6062b = true;
        }
        return fVar;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        CoordinatorLayout coordinatorLayout;
        Context context2;
        this.f6042a = new ArrayList();
        this.f6043b = new androidx.coordinatorlayout.widget.b();
        this.f6044c = new ArrayList();
        this.f6045d = new ArrayList();
        this.f6047f = new int[2];
        this.f6048g = new int[2];
        this.f6041Z0 = new F(this);
        TypedArray obtainStyledAttributes = i5 == 0 ? context.obtainStyledAttributes(attributeSet, I.c.f902b, 0, I.b.f900a) : context.obtainStyledAttributes(attributeSet, I.c.f902b, i5, 0);
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i5 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, I.c.f902b, attributeSet, obtainStyledAttributes, 0, I.b.f900a);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, I.c.f902b, attributeSet, obtainStyledAttributes, i5, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(I.c.f903c, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f6051j = resources.getIntArray(resourceId);
            float f5 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f6051j.length;
            for (int i6 = 0; i6 < length; i6++) {
                coordinatorLayout.f6051j[i6] = (int) (r12[i6] * f5);
            }
        }
        coordinatorLayout.f6038W0 = obtainStyledAttributes.getDrawable(I.c.f904d);
        obtainStyledAttributes.recycle();
        X();
        super.setOnHierarchyChangeListener(new e());
        if (X.A(this) == 0) {
            X.x0(this, 1);
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        SparseArray f6058c;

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

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f6058c = new SparseArray(readInt);
            for (int i5 = 0; i5 < readInt; i5++) {
                this.f6058c.append(iArr[i5], readParcelableArray[i5]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            SparseArray sparseArray = this.f6058c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i6 = 0; i6 < size; i6++) {
                iArr[i6] = this.f6058c.keyAt(i6);
                parcelableArr[i6] = (Parcelable) this.f6058c.valueAt(i6);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i5);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        c f6061a;

        /* renamed from: b, reason: collision with root package name */
        boolean f6062b;

        /* renamed from: c, reason: collision with root package name */
        public int f6063c;

        /* renamed from: d, reason: collision with root package name */
        public int f6064d;

        /* renamed from: e, reason: collision with root package name */
        public int f6065e;

        /* renamed from: f, reason: collision with root package name */
        int f6066f;

        /* renamed from: g, reason: collision with root package name */
        public int f6067g;

        /* renamed from: h, reason: collision with root package name */
        public int f6068h;

        /* renamed from: i, reason: collision with root package name */
        int f6069i;

        /* renamed from: j, reason: collision with root package name */
        int f6070j;

        /* renamed from: k, reason: collision with root package name */
        View f6071k;

        /* renamed from: l, reason: collision with root package name */
        View f6072l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f6073m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f6074n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f6075o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f6076p;

        /* renamed from: q, reason: collision with root package name */
        final Rect f6077q;

        /* renamed from: r, reason: collision with root package name */
        Object f6078r;

        public f(int i5, int i6) {
            super(i5, i6);
            this.f6062b = false;
            this.f6063c = 0;
            this.f6064d = 0;
            this.f6065e = -1;
            this.f6066f = -1;
            this.f6067g = 0;
            this.f6068h = 0;
            this.f6077q = new Rect();
        }

        private void m(View view, CoordinatorLayout coordinatorLayout) {
            View findViewById = coordinatorLayout.findViewById(this.f6066f);
            this.f6071k = findViewById;
            if (findViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f6072l = null;
                    this.f6071k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f6066f) + " to anchor view " + view);
            }
            if (findViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f6072l = null;
                this.f6071k = null;
                return;
            }
            for (ViewParent parent = findViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f6072l = null;
                    this.f6071k = null;
                    return;
                }
                if (parent instanceof View) {
                    findViewById = parent;
                }
            }
            this.f6072l = findViewById;
        }

        private boolean r(View view, int i5) {
            int b5 = AbstractC0387s.b(((f) view.getLayoutParams()).f6067g, i5);
            return b5 != 0 && (AbstractC0387s.b(this.f6068h, i5) & b5) == b5;
        }

        private boolean s(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f6071k.getId() != this.f6066f) {
                return false;
            }
            View view2 = this.f6071k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f6072l = null;
                    this.f6071k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f6072l = view2;
            return true;
        }

        boolean a() {
            return this.f6071k == null && this.f6066f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f6072l || r(view2, X.C(coordinatorLayout))) {
                return true;
            }
            c cVar = this.f6061a;
            return cVar != null && cVar.e(coordinatorLayout, view, view2);
        }

        boolean c() {
            if (this.f6061a == null) {
                this.f6073m = false;
            }
            return this.f6073m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f6066f == -1) {
                this.f6072l = null;
                this.f6071k = null;
                return null;
            }
            if (this.f6071k == null || !s(view, coordinatorLayout)) {
                m(view, coordinatorLayout);
            }
            return this.f6071k;
        }

        public c e() {
            return this.f6061a;
        }

        boolean f() {
            return this.f6076p;
        }

        Rect g() {
            return this.f6077q;
        }

        boolean h(CoordinatorLayout coordinatorLayout, View view) {
            boolean z5 = this.f6073m;
            if (z5) {
                return true;
            }
            c cVar = this.f6061a;
            boolean a5 = (cVar != null ? cVar.a(coordinatorLayout, view) : false) | z5;
            this.f6073m = a5;
            return a5;
        }

        boolean i(int i5) {
            if (i5 == 0) {
                return this.f6074n;
            }
            if (i5 != 1) {
                return false;
            }
            return this.f6075o;
        }

        void j() {
            this.f6076p = false;
        }

        void k(int i5) {
            q(i5, false);
        }

        void l() {
            this.f6073m = false;
        }

        public void n(c cVar) {
            c cVar2 = this.f6061a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.j();
                }
                this.f6061a = cVar;
                this.f6078r = null;
                this.f6062b = true;
                if (cVar != null) {
                    cVar.g(this);
                }
            }
        }

        void o(boolean z5) {
            this.f6076p = z5;
        }

        void p(Rect rect) {
            this.f6077q.set(rect);
        }

        void q(int i5, boolean z5) {
            if (i5 == 0) {
                this.f6074n = z5;
            } else {
                if (i5 != 1) {
                    return;
                }
                this.f6075o = z5;
            }
        }

        f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6062b = false;
            this.f6063c = 0;
            this.f6064d = 0;
            this.f6065e = -1;
            this.f6066f = -1;
            this.f6067g = 0;
            this.f6068h = 0;
            this.f6077q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I.c.f905e);
            this.f6063c = obtainStyledAttributes.getInteger(I.c.f906f, 0);
            this.f6066f = obtainStyledAttributes.getResourceId(I.c.f907g, -1);
            this.f6064d = obtainStyledAttributes.getInteger(I.c.f908h, 0);
            this.f6065e = obtainStyledAttributes.getInteger(I.c.f912l, -1);
            this.f6067g = obtainStyledAttributes.getInt(I.c.f911k, 0);
            this.f6068h = obtainStyledAttributes.getInt(I.c.f910j, 0);
            boolean hasValue = obtainStyledAttributes.hasValue(I.c.f909i);
            this.f6062b = hasValue;
            if (hasValue) {
                this.f6061a = CoordinatorLayout.K(context, attributeSet, obtainStyledAttributes.getString(I.c.f909i));
            }
            obtainStyledAttributes.recycle();
            c cVar = this.f6061a;
            if (cVar != null) {
                cVar.g(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f6062b = false;
            this.f6063c = 0;
            this.f6064d = 0;
            this.f6065e = -1;
            this.f6066f = -1;
            this.f6067g = 0;
            this.f6068h = 0;
            this.f6077q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6062b = false;
            this.f6063c = 0;
            this.f6064d = 0;
            this.f6065e = -1;
            this.f6066f = -1;
            this.f6067g = 0;
            this.f6068h = 0;
            this.f6077q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6062b = false;
            this.f6063c = 0;
            this.f6064d = 0;
            this.f6065e = -1;
            this.f6066f = -1;
            this.f6067g = 0;
            this.f6068h = 0;
            this.f6077q = new Rect();
        }
    }
}
