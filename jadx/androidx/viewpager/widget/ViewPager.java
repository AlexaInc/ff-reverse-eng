package androidx.viewpager.widget;

import W.C0352a;
import W.C0398x0;
import W.G;
import W.X;
import X.I;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.customview.view.AbsSavedState;
import com.appff.haptic.base.Utils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: G1, reason: collision with root package name */
    static final int[] f8587G1 = {R.attr.layout_gravity};

    /* renamed from: H1, reason: collision with root package name */
    private static final Comparator f8588H1 = new a();

    /* renamed from: I1, reason: collision with root package name */
    private static final Interpolator f8589I1 = new b();

    /* renamed from: J1, reason: collision with root package name */
    private static final k f8590J1 = new k();

    /* renamed from: A1, reason: collision with root package name */
    private j f8591A1;

    /* renamed from: B1, reason: collision with root package name */
    private List f8592B1;

    /* renamed from: C1, reason: collision with root package name */
    private int f8593C1;

    /* renamed from: D1, reason: collision with root package name */
    private ArrayList f8594D1;

    /* renamed from: E1, reason: collision with root package name */
    private final Runnable f8595E1;

    /* renamed from: F1, reason: collision with root package name */
    private int f8596F1;

    /* renamed from: W0, reason: collision with root package name */
    private int f8597W0;

    /* renamed from: X0, reason: collision with root package name */
    private int f8598X0;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f8599Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private boolean f8600Z0;

    /* renamed from: a, reason: collision with root package name */
    private int f8601a;

    /* renamed from: a1, reason: collision with root package name */
    private boolean f8602a1;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f8603b;

    /* renamed from: b1, reason: collision with root package name */
    private int f8604b1;

    /* renamed from: c, reason: collision with root package name */
    private final f f8605c;

    /* renamed from: c1, reason: collision with root package name */
    private boolean f8606c1;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f8607d;

    /* renamed from: d1, reason: collision with root package name */
    private boolean f8608d1;

    /* renamed from: e, reason: collision with root package name */
    int f8609e;

    /* renamed from: e1, reason: collision with root package name */
    private int f8610e1;

    /* renamed from: f, reason: collision with root package name */
    private int f8611f;

    /* renamed from: f1, reason: collision with root package name */
    private int f8612f1;

    /* renamed from: g, reason: collision with root package name */
    private Parcelable f8613g;

    /* renamed from: g1, reason: collision with root package name */
    private int f8614g1;

    /* renamed from: h, reason: collision with root package name */
    private ClassLoader f8615h;

    /* renamed from: h1, reason: collision with root package name */
    private float f8616h1;

    /* renamed from: i, reason: collision with root package name */
    private Scroller f8617i;

    /* renamed from: i1, reason: collision with root package name */
    private float f8618i1;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8619j;

    /* renamed from: j1, reason: collision with root package name */
    private float f8620j1;

    /* renamed from: k, reason: collision with root package name */
    private int f8621k;

    /* renamed from: k1, reason: collision with root package name */
    private float f8622k1;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f8623l;

    /* renamed from: l1, reason: collision with root package name */
    private int f8624l1;

    /* renamed from: m1, reason: collision with root package name */
    private VelocityTracker f8625m1;

    /* renamed from: n1, reason: collision with root package name */
    private int f8626n1;

    /* renamed from: o1, reason: collision with root package name */
    private int f8627o1;

    /* renamed from: p1, reason: collision with root package name */
    private int f8628p1;

    /* renamed from: q1, reason: collision with root package name */
    private int f8629q1;

    /* renamed from: r1, reason: collision with root package name */
    private boolean f8630r1;

    /* renamed from: s1, reason: collision with root package name */
    private EdgeEffect f8631s1;

    /* renamed from: t1, reason: collision with root package name */
    private EdgeEffect f8632t1;

    /* renamed from: u1, reason: collision with root package name */
    private boolean f8633u1;

    /* renamed from: v, reason: collision with root package name */
    private int f8634v;

    /* renamed from: v1, reason: collision with root package name */
    private boolean f8635v1;

    /* renamed from: w, reason: collision with root package name */
    private int f8636w;

    /* renamed from: w1, reason: collision with root package name */
    private boolean f8637w1;

    /* renamed from: x, reason: collision with root package name */
    private float f8638x;

    /* renamed from: x1, reason: collision with root package name */
    private int f8639x1;

    /* renamed from: y, reason: collision with root package name */
    private float f8640y;

    /* renamed from: y1, reason: collision with root package name */
    private List f8641y1;

    /* renamed from: z1, reason: collision with root package name */
    private j f8642z1;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        int f8643c;

        /* renamed from: d, reason: collision with root package name */
        Parcelable f8644d;

        /* renamed from: e, reason: collision with root package name */
        ClassLoader f8645e;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f8643c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f8643c);
            parcel.writeParcelable(this.f8644d, i5);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f8643c = parcel.readInt();
            this.f8644d = parcel.readParcelable(classLoader);
            this.f8645e = classLoader;
        }
    }

    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.f8650b - fVar2.f8650b;
        }
    }

    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f6 = f5 - 1.0f;
            return (f6 * f6 * f6 * f6 * f6) + 1.0f;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.y();
        }
    }

    class d implements G {

        /* renamed from: a, reason: collision with root package name */
        private final Rect f8647a = new Rect();

        d() {
        }

        @Override // W.G
        public C0398x0 a(View view, C0398x0 c0398x0) {
            C0398x0 a02 = X.a0(view, c0398x0);
            if (a02.n()) {
                return a02;
            }
            Rect rect = this.f8647a;
            rect.left = a02.i();
            rect.top = a02.k();
            rect.right = a02.j();
            rect.bottom = a02.h();
            int childCount = ViewPager.this.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                C0398x0 i6 = X.i(ViewPager.this.getChildAt(i5), a02);
                rect.left = Math.min(i6.i(), rect.left);
                rect.top = Math.min(i6.k(), rect.top);
                rect.right = Math.min(i6.j(), rect.right);
                rect.bottom = Math.min(i6.h(), rect.bottom);
            }
            return a02.o(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    static class f {

        /* renamed from: a, reason: collision with root package name */
        Object f8649a;

        /* renamed from: b, reason: collision with root package name */
        int f8650b;

        /* renamed from: c, reason: collision with root package name */
        boolean f8651c;

        /* renamed from: d, reason: collision with root package name */
        float f8652d;

        /* renamed from: e, reason: collision with root package name */
        float f8653e;

        f() {
        }
    }

    class h extends C0352a {
        h() {
        }

        private boolean n() {
            ViewPager.this.getClass();
            return false;
        }

        @Override // W.C0352a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(n());
            if (accessibilityEvent.getEventType() == 4096) {
                ViewPager.this.getClass();
            }
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            super.g(view, i5);
            i5.k0(ViewPager.class.getName());
            i5.C0(n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                i5.a(Utils.CONTINUOUS_EVENT);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                i5.a(8192);
            }
        }

        @Override // W.C0352a
        public boolean j(View view, int i5, Bundle bundle) {
            if (super.j(view, i5, bundle)) {
                return true;
            }
            if (i5 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f8609e + 1);
                return true;
            }
            if (i5 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.f8609e - 1);
            return true;
        }
    }

    public interface i {
        void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2);
    }

    public interface j {
        void a(int i5, float f5, int i6);

        void b(int i5);

        void c(int i5);
    }

    static class k implements Comparator {
        k() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            g gVar = (g) view.getLayoutParams();
            g gVar2 = (g) view2.getLayoutParams();
            boolean z5 = gVar.f8654a;
            return z5 != gVar2.f8654a ? z5 ? 1 : -1 : gVar.f8658e - gVar2.f8658e;
        }
    }

    public ViewPager(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8603b = new ArrayList();
        this.f8605c = new f();
        this.f8607d = new Rect();
        this.f8611f = -1;
        this.f8613g = null;
        this.f8615h = null;
        this.f8638x = -3.4028235E38f;
        this.f8640y = Float.MAX_VALUE;
        this.f8604b1 = 1;
        this.f8624l1 = -1;
        this.f8633u1 = true;
        this.f8635v1 = false;
        this.f8595E1 = new c();
        this.f8596F1 = 0;
        p();
    }

    private void A(int i5, int i6, int i7, int i8) {
        if (i6 > 0 && !this.f8603b.isEmpty()) {
            if (!this.f8617i.isFinished()) {
                this.f8617i.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i6 - getPaddingLeft()) - getPaddingRight()) + i8)) * (((i5 - getPaddingLeft()) - getPaddingRight()) + i7)), getScrollY());
                return;
            }
        }
        f o5 = o(this.f8609e);
        int min = (int) ((o5 != null ? Math.min(o5.f8653e, this.f8640y) : 0.0f) * ((i5 - getPaddingLeft()) - getPaddingRight()));
        if (min != getScrollX()) {
            e(false);
            scrollTo(min, getScrollY());
        }
    }

    private void D(boolean z5) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z5);
        }
    }

    private boolean E() {
        this.f8624l1 = -1;
        j();
        this.f8631s1.onRelease();
        this.f8632t1.onRelease();
        return this.f8631s1.isFinished() || this.f8632t1.isFinished();
    }

    private void F(int i5, boolean z5, int i6, boolean z6) {
        f o5 = o(i5);
        int clientWidth = o5 != null ? (int) (getClientWidth() * Math.max(this.f8638x, Math.min(o5.f8653e, this.f8640y))) : 0;
        if (z5) {
            J(clientWidth, 0, i6);
            if (z6) {
                g(i5);
                return;
            }
            return;
        }
        if (z6) {
            g(i5);
        }
        e(false);
        scrollTo(clientWidth, 0);
        w(clientWidth);
    }

    private void K() {
        if (this.f8593C1 != 0) {
            ArrayList arrayList = this.f8594D1;
            if (arrayList == null) {
                this.f8594D1 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.f8594D1.add(getChildAt(i5));
            }
            Collections.sort(this.f8594D1, f8590J1);
        }
    }

    private void e(boolean z5) {
        boolean z6 = this.f8596F1 == 2;
        if (z6) {
            setScrollingCacheEnabled(false);
            if (!this.f8617i.isFinished()) {
                this.f8617i.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f8617i.getCurrX();
                int currY = this.f8617i.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        w(currX);
                    }
                }
            }
        }
        this.f8602a1 = false;
        for (int i5 = 0; i5 < this.f8603b.size(); i5++) {
            f fVar = (f) this.f8603b.get(i5);
            if (fVar.f8651c) {
                fVar.f8651c = false;
                z6 = true;
            }
        }
        if (z6) {
            if (z5) {
                X.g0(this, this.f8595E1);
            } else {
                this.f8595E1.run();
            }
        }
    }

    private void f(int i5, float f5, int i6) {
        j jVar = this.f8642z1;
        if (jVar != null) {
            jVar.a(i5, f5, i6);
        }
        List list = this.f8641y1;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                j jVar2 = (j) this.f8641y1.get(i7);
                if (jVar2 != null) {
                    jVar2.a(i5, f5, i6);
                }
            }
        }
        j jVar3 = this.f8591A1;
        if (jVar3 != null) {
            jVar3.a(i5, f5, i6);
        }
    }

    private void g(int i5) {
        j jVar = this.f8642z1;
        if (jVar != null) {
            jVar.c(i5);
        }
        List list = this.f8641y1;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                j jVar2 = (j) this.f8641y1.get(i6);
                if (jVar2 != null) {
                    jVar2.c(i5);
                }
            }
        }
        j jVar3 = this.f8591A1;
        if (jVar3 != null) {
            jVar3.c(i5);
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void h(int i5) {
        j jVar = this.f8642z1;
        if (jVar != null) {
            jVar.b(i5);
        }
        List list = this.f8641y1;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                j jVar2 = (j) this.f8641y1.get(i6);
                if (jVar2 != null) {
                    jVar2.b(i5);
                }
            }
        }
        j jVar3 = this.f8591A1;
        if (jVar3 != null) {
            jVar3.b(i5);
        }
    }

    private void j() {
        this.f8606c1 = false;
        this.f8608d1 = false;
        VelocityTracker velocityTracker = this.f8625m1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8625m1 = null;
        }
    }

    private Rect l(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private f n() {
        int i5;
        int clientWidth = getClientWidth();
        float f5 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f6 = clientWidth > 0 ? this.f8621k / clientWidth : 0.0f;
        f fVar = null;
        float f7 = 0.0f;
        int i6 = -1;
        int i7 = 0;
        boolean z5 = true;
        while (i7 < this.f8603b.size()) {
            f fVar2 = (f) this.f8603b.get(i7);
            if (!z5 && fVar2.f8650b != (i5 = i6 + 1)) {
                f fVar3 = this.f8605c;
                fVar3.f8653e = f5 + f7 + f6;
                fVar3.f8650b = i5;
                throw null;
            }
            f5 = fVar2.f8653e;
            float f8 = fVar2.f8652d + f5 + f6;
            if (!z5 && scrollX < f5) {
                break;
            }
            if (scrollX < f8 || i7 == this.f8603b.size() - 1) {
                return fVar2;
            }
            i6 = fVar2.f8650b;
            f7 = fVar2.f8652d;
            i7++;
            fVar = fVar2;
            z5 = false;
        }
        return fVar;
    }

    private static boolean q(View view) {
        return view.getClass().getAnnotation(e.class) != null;
    }

    private boolean r(float f5, float f6) {
        if (f5 >= this.f8612f1 || f6 <= 0.0f) {
            return f5 > ((float) (getWidth() - this.f8612f1)) && f6 < 0.0f;
        }
        return true;
    }

    private void setScrollingCacheEnabled(boolean z5) {
        if (this.f8600Z0 != z5) {
            this.f8600Z0 = z5;
        }
    }

    private void t(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f8624l1) {
            int i5 = actionIndex == 0 ? 1 : 0;
            this.f8616h1 = motionEvent.getX(i5);
            this.f8624l1 = motionEvent.getPointerId(i5);
            VelocityTracker velocityTracker = this.f8625m1;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean w(int i5) {
        if (this.f8603b.size() == 0) {
            if (this.f8633u1) {
                return false;
            }
            this.f8637w1 = false;
            s(0, 0.0f, 0);
            if (this.f8637w1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f n5 = n();
        int clientWidth = getClientWidth();
        int i6 = this.f8621k;
        int i7 = clientWidth + i6;
        float f5 = clientWidth;
        int i8 = n5.f8650b;
        float f6 = ((i5 / f5) - n5.f8653e) / (n5.f8652d + (i6 / f5));
        this.f8637w1 = false;
        s(i8, f6, (int) (i7 * f6));
        if (this.f8637w1) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean x(float f5) {
        this.f8616h1 = f5;
        getScrollX();
        getClientWidth();
        f fVar = (f) this.f8603b.get(0);
        f fVar2 = (f) this.f8603b.get(r0.size() - 1);
        int i5 = fVar.f8650b;
        int i6 = fVar2.f8650b;
        throw null;
    }

    public void B(i iVar) {
        List list = this.f8592B1;
        if (list != null) {
            list.remove(iVar);
        }
    }

    public void C(j jVar) {
        List list = this.f8641y1;
        if (list != null) {
            list.remove(jVar);
        }
    }

    public void G(int i5, boolean z5) {
        this.f8602a1 = false;
        H(i5, z5, false);
    }

    void H(int i5, boolean z5, boolean z6) {
        I(i5, z5, z6, 0);
    }

    void I(int i5, boolean z5, boolean z6, int i6) {
        setScrollingCacheEnabled(false);
    }

    void J(int i5, int i6, int i7) {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f8617i;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f8619j ? this.f8617i.getCurrX() : this.f8617i.getStartX();
            this.f8617i.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i8 = scrollX;
        int scrollY = getScrollY();
        int i9 = i5 - i8;
        int i10 = i6 - scrollY;
        if (i9 == 0 && i10 == 0) {
            e(false);
            y();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        float f5 = clientWidth / 2;
        float i11 = f5 + (i(Math.min(1.0f, (Math.abs(i9) * 1.0f) / clientWidth)) * f5);
        int abs = Math.abs(i7);
        if (abs <= 0) {
            throw null;
        }
        int min = Math.min(Math.round(Math.abs(i11 / abs) * 1000.0f) * 4, 600);
        this.f8619j = false;
        this.f8617i.startScroll(i8, scrollY, i9, i10, min);
        X.f0(this);
    }

    public void a(i iVar) {
        if (this.f8592B1 == null) {
            this.f8592B1 = new ArrayList();
        }
        this.f8592B1.add(iVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i5, int i6) {
        f m5;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                View childAt = getChildAt(i7);
                if (childAt.getVisibility() == 0 && (m5 = m(childAt)) != null && m5.f8650b == this.f8609e) {
                    childAt.addFocusables(arrayList, i5, i6);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i6 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        f m5;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 0 && (m5 = m(childAt)) != null && m5.f8650b == this.f8609e) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        g gVar = (g) layoutParams;
        boolean q5 = gVar.f8654a | q(view);
        gVar.f8654a = q5;
        if (!this.f8599Y0) {
            super.addView(view, i5, layoutParams);
        } else {
            if (q5) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            gVar.f8657d = true;
            addViewInLayout(view, i5, layoutParams);
        }
    }

    public void b(j jVar) {
        if (this.f8641y1 == null) {
            this.f8641y1 = new ArrayList();
        }
        this.f8641y1.add(jVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L9
        L7:
            r0 = r1
            goto L63
        L9:
            if (r0 == 0) goto L63
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r4) goto L16
            goto L63
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L2f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L48
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L2f
        L48:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            android.util.Log.e(r2, r0)
            goto L7
        L63:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto Lb3
            if (r1 == r0) goto Lb3
            if (r5 != r3) goto L93
            android.graphics.Rect r2 = r4.f8607d
            android.graphics.Rect r2 = r4.l(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.f8607d
            android.graphics.Rect r3 = r4.l(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L8e
            if (r2 < r3) goto L8e
            boolean r0 = r4.u()
            goto Lca
        L8e:
            boolean r0 = r1.requestFocus()
            goto Lca
        L93:
            if (r5 != r2) goto Lbf
            android.graphics.Rect r2 = r4.f8607d
            android.graphics.Rect r2 = r4.l(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.f8607d
            android.graphics.Rect r3 = r4.l(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto Lae
            if (r2 > r3) goto Lae
            boolean r0 = r4.v()
            goto Lca
        Lae:
            boolean r0 = r1.requestFocus()
            goto Lca
        Lb3:
            if (r5 == r3) goto Lc6
            r0 = 1
            if (r5 != r0) goto Lb9
            goto Lc6
        Lb9:
            if (r5 == r2) goto Lc1
            r0 = 2
            if (r5 != r0) goto Lbf
            goto Lc1
        Lbf:
            r0 = 0
            goto Lca
        Lc1:
            boolean r0 = r4.v()
            goto Lca
        Lc6:
            boolean r0 = r4.u()
        Lca:
            if (r0 == 0) goto Ld3
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        Ld3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.c(int):boolean");
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i5) {
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f8619j = true;
        if (this.f8617i.isFinished() || !this.f8617i.computeScrollOffset()) {
            e(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f8617i.getCurrX();
        int currY = this.f8617i.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!w(currX)) {
                this.f8617i.abortAnimation();
                scrollTo(0, currY);
            }
        }
        X.f0(this);
    }

    protected boolean d(View view, boolean z5, int i5, int i6, int i7) {
        int i8;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i9 = i6 + scrollX;
                if (i9 >= childAt.getLeft() && i9 < childAt.getRight() && (i8 = i7 + scrollY) >= childAt.getTop() && i8 < childAt.getBottom() && d(childAt, true, i5, i9 - childAt.getLeft(), i8 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z5 && view.canScrollHorizontally(-i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || k(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f m5;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 0 && (m5 = m(childAt)) != null && m5.f8650b == this.f8609e && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        boolean z5 = false;
        if (getOverScrollMode() != 0) {
            this.f8631s1.finish();
            this.f8632t1.finish();
        } else {
            if (!this.f8631s1.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f8638x * width);
                this.f8631s1.setSize(height, width);
                z5 = this.f8631s1.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f8632t1.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f8640y + 1.0f)) * width2);
                this.f8632t1.setSize(height2, width2);
                z5 |= this.f8632t1.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z5) {
            X.f0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f8623l;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public androidx.viewpager.widget.a getAdapter() {
        return null;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i5, int i6) {
        if (this.f8593C1 == 2) {
            i6 = (i5 - 1) - i6;
        }
        return ((g) ((View) this.f8594D1.get(i6)).getLayoutParams()).f8659f;
    }

    public int getCurrentItem() {
        return this.f8609e;
    }

    public int getOffscreenPageLimit() {
        return this.f8604b1;
    }

    public int getPageMargin() {
        return this.f8621k;
    }

    float i(float f5) {
        return (float) Math.sin((f5 - 0.5f) * 0.47123894f);
    }

    public boolean k(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            return keyEvent.hasModifiers(2) ? u() : c(17);
        }
        if (keyCode == 22) {
            return keyEvent.hasModifiers(2) ? v() : c(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return c(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return c(1);
        }
        return false;
    }

    f m(View view) {
        if (this.f8603b.size() <= 0) {
            return null;
        }
        Object obj = ((f) this.f8603b.get(0)).f8649a;
        throw null;
    }

    f o(int i5) {
        for (int i6 = 0; i6 < this.f8603b.size(); i6++) {
            f fVar = (f) this.f8603b.get(i6);
            if (fVar.f8650b == i5) {
                return fVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8633u1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f8595E1);
        Scroller scroller = this.f8617i;
        if (scroller != null && !scroller.isFinished()) {
            this.f8617i.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f8621k <= 0 || this.f8623l == null) {
            return;
        }
        this.f8603b.size();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & Utils.MAX_STRENGTH_VALUE;
        if (action == 3 || action == 1) {
            E();
            return false;
        }
        if (action != 0) {
            if (this.f8606c1) {
                return true;
            }
            if (this.f8608d1) {
                return false;
            }
        }
        if (action == 0) {
            float x5 = motionEvent.getX();
            this.f8620j1 = x5;
            this.f8616h1 = x5;
            float y5 = motionEvent.getY();
            this.f8622k1 = y5;
            this.f8618i1 = y5;
            this.f8624l1 = motionEvent.getPointerId(0);
            this.f8608d1 = false;
            this.f8619j = true;
            this.f8617i.computeScrollOffset();
            if (this.f8596F1 != 2 || Math.abs(this.f8617i.getFinalX() - this.f8617i.getCurrX()) <= this.f8629q1) {
                e(false);
                this.f8606c1 = false;
            } else {
                this.f8617i.abortAnimation();
                this.f8602a1 = false;
                y();
                this.f8606c1 = true;
                D(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i5 = this.f8624l1;
            if (i5 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i5);
                float x6 = motionEvent.getX(findPointerIndex);
                float f5 = x6 - this.f8616h1;
                float abs = Math.abs(f5);
                float y6 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y6 - this.f8622k1);
                if (f5 != 0.0f && !r(this.f8616h1, f5) && d(this, false, (int) f5, (int) x6, (int) y6)) {
                    this.f8616h1 = x6;
                    this.f8618i1 = y6;
                    this.f8608d1 = true;
                    return false;
                }
                int i6 = this.f8614g1;
                if (abs > i6 && abs * 0.5f > abs2) {
                    this.f8606c1 = true;
                    D(true);
                    setScrollState(1);
                    float f6 = this.f8620j1;
                    float f7 = this.f8614g1;
                    this.f8616h1 = f5 > 0.0f ? f6 + f7 : f6 - f7;
                    this.f8618i1 = y6;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > i6) {
                    this.f8608d1 = true;
                }
                if (this.f8606c1 && x(x6)) {
                    X.f0(this);
                }
            }
        } else if (action == 6) {
            t(motionEvent);
        }
        if (this.f8625m1 == null) {
            this.f8625m1 = VelocityTracker.obtain();
        }
        this.f8625m1.addMovement(motionEvent);
        return this.f8606c1;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i5, Rect rect) {
        int i6;
        int i7;
        int i8;
        f m5;
        int childCount = getChildCount();
        if ((i5 & 2) != 0) {
            i7 = childCount;
            i6 = 0;
            i8 = 1;
        } else {
            i6 = childCount - 1;
            i7 = -1;
            i8 = -1;
        }
        while (i6 != i7) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (m5 = m(childAt)) != null && m5.f8650b == this.f8609e && childAt.requestFocus(i5, rect)) {
                return true;
            }
            i6 += i8;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.i());
        this.f8611f = savedState.f8643c;
        this.f8613g = savedState.f8644d;
        this.f8615h = savedState.f8645e;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f8643c = this.f8609e;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        if (i5 != i7) {
            int i9 = this.f8621k;
            A(i5, i7, i9, i9);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f8630r1) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            motionEvent.getEdgeFlags();
        }
        return false;
    }

    void p() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f8617i = new Scroller(context, f8589I1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f5 = context.getResources().getDisplayMetrics().density;
        this.f8614g1 = viewConfiguration.getScaledPagingTouchSlop();
        this.f8626n1 = (int) (400.0f * f5);
        this.f8627o1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f8631s1 = new EdgeEffect(context);
        this.f8632t1 = new EdgeEffect(context);
        this.f8628p1 = (int) (25.0f * f5);
        this.f8629q1 = (int) (2.0f * f5);
        this.f8610e1 = (int) (f5 * 16.0f);
        X.o0(this, new h());
        if (X.A(this) == 0) {
            X.x0(this, 1);
        }
        X.B0(this, new d());
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f8599Y0) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void s(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r0 = r11.f8639x1
            r1 = 1
            if (r0 <= 0) goto L6b
            int r0 = r11.getScrollX()
            int r2 = r11.getPaddingLeft()
            int r3 = r11.getPaddingRight()
            int r4 = r11.getWidth()
            int r5 = r11.getChildCount()
            r6 = 0
        L1a:
            if (r6 >= r5) goto L6b
            android.view.View r7 = r11.getChildAt(r6)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r8 = (androidx.viewpager.widget.ViewPager.g) r8
            boolean r9 = r8.f8654a
            if (r9 != 0) goto L2b
            goto L68
        L2b:
            int r8 = r8.f8655b
            r8 = r8 & 7
            if (r8 == r1) goto L4f
            r9 = 3
            if (r8 == r9) goto L49
            r9 = 5
            if (r8 == r9) goto L39
            r8 = r2
            goto L5c
        L39:
            int r8 = r4 - r3
            int r9 = r7.getMeasuredWidth()
            int r8 = r8 - r9
            int r9 = r7.getMeasuredWidth()
            int r3 = r3 + r9
        L45:
            r10 = r8
            r8 = r2
            r2 = r10
            goto L5c
        L49:
            int r8 = r7.getWidth()
            int r8 = r8 + r2
            goto L5c
        L4f:
            int r8 = r7.getMeasuredWidth()
            int r8 = r4 - r8
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r8, r2)
            goto L45
        L5c:
            int r2 = r2 + r0
            int r9 = r7.getLeft()
            int r2 = r2 - r9
            if (r2 == 0) goto L67
            r7.offsetLeftAndRight(r2)
        L67:
            r2 = r8
        L68:
            int r6 = r6 + 1
            goto L1a
        L6b:
            r11.f(r12, r13, r14)
            r11.f8637w1 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.s(int, float, int):void");
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) {
        this.f8601a = 0;
        List list = this.f8592B1;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f8592B1.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((i) this.f8592B1.get(i5)).a(this, null, aVar);
        }
    }

    public void setCurrentItem(int i5) {
        this.f8602a1 = false;
        H(i5, !this.f8633u1, false);
    }

    public void setOffscreenPageLimit(int i5) {
        if (i5 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i5 + " too small; defaulting to 1");
            i5 = 1;
        }
        if (i5 != this.f8604b1) {
            this.f8604b1 = i5;
            y();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.f8642z1 = jVar;
    }

    public void setPageMargin(int i5) {
        int i6 = this.f8621k;
        this.f8621k = i5;
        int width = getWidth();
        A(width, width, i5, i6);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f8623l = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i5) {
        if (this.f8596F1 == i5) {
            return;
        }
        this.f8596F1 = i5;
        h(i5);
    }

    boolean u() {
        int i5 = this.f8609e;
        if (i5 <= 0) {
            return false;
        }
        G(i5 - 1, true);
        return true;
    }

    boolean v() {
        return false;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8623l;
    }

    void y() {
        z(this.f8609e);
    }

    void z(int i5) {
        int i6 = this.f8609e;
        if (i6 != i5) {
            o(i6);
            this.f8609e = i5;
        }
        K();
    }

    public static class g extends ViewGroup.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public boolean f8654a;

        /* renamed from: b, reason: collision with root package name */
        public int f8655b;

        /* renamed from: c, reason: collision with root package name */
        float f8656c;

        /* renamed from: d, reason: collision with root package name */
        boolean f8657d;

        /* renamed from: e, reason: collision with root package name */
        int f8658e;

        /* renamed from: f, reason: collision with root package name */
        int f8659f;

        public g() {
            super(-1, -1);
            this.f8656c = 0.0f;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8656c = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f8587G1);
            this.f8655b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i5) {
        setPageMarginDrawable(androidx.core.content.b.f(getContext(), i5));
    }
}
