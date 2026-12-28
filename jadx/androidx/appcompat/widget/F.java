package androidx.appcompat.widget;

import W.C0363f0;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import n.AbstractC2186a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class F extends ListView {

    /* renamed from: a, reason: collision with root package name */
    private final Rect f4848a;

    /* renamed from: b, reason: collision with root package name */
    private int f4849b;

    /* renamed from: c, reason: collision with root package name */
    private int f4850c;

    /* renamed from: d, reason: collision with root package name */
    private int f4851d;

    /* renamed from: e, reason: collision with root package name */
    private int f4852e;

    /* renamed from: f, reason: collision with root package name */
    private int f4853f;

    /* renamed from: g, reason: collision with root package name */
    private d f4854g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4855h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4856i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f4857j;

    /* renamed from: k, reason: collision with root package name */
    private C0363f0 f4858k;

    /* renamed from: l, reason: collision with root package name */
    private androidx.core.widget.f f4859l;

    /* renamed from: v, reason: collision with root package name */
    f f4860v;

    static class a {
        static void a(View view, float f5, float f6) {
            view.drawableHotspotChanged(f5, f6);
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        private static Method f4861a;

        /* renamed from: b, reason: collision with root package name */
        private static Method f4862b;

        /* renamed from: c, reason: collision with root package name */
        private static Method f4863c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f4864d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
                f4861a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f4862b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f4863c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f4864d = true;
            } catch (NoSuchMethodException e5) {
                e5.printStackTrace();
            }
        }

        static boolean a() {
            return f4864d;
        }

        static void b(F f5, int i5, View view) {
            try {
                f4861a.invoke(f5, Integer.valueOf(i5), view, Boolean.FALSE, -1, -1);
                f4862b.invoke(f5, Integer.valueOf(i5));
                f4863c.invoke(f5, Integer.valueOf(i5));
            } catch (IllegalAccessException e5) {
                e5.printStackTrace();
            } catch (InvocationTargetException e6) {
                e6.printStackTrace();
            }
        }
    }

    static class c {
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(AbsListView absListView, boolean z5) {
            absListView.setSelectedChildViewEnabled(z5);
        }
    }

    private static class d extends p.c {

        /* renamed from: b, reason: collision with root package name */
        private boolean f4865b;

        d(Drawable drawable) {
            super(drawable);
            this.f4865b = true;
        }

        void b(boolean z5) {
            this.f4865b = z5;
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f4865b) {
                super.draw(canvas);
            }
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public void setHotspot(float f5, float f6) {
            if (this.f4865b) {
                super.setHotspot(f5, f6);
            }
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i5, int i6, int i7, int i8) {
            if (this.f4865b) {
                super.setHotspotBounds(i5, i6, i7, i8);
            }
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f4865b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p.c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z5, boolean z6) {
            if (this.f4865b) {
                return super.setVisible(z5, z6);
            }
            return false;
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        private static final Field f4866a;

        static {
            Field field = null;
            try {
                field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                field.setAccessible(true);
            } catch (NoSuchFieldException e5) {
                e5.printStackTrace();
            }
            f4866a = field;
        }

        static boolean a(AbsListView absListView) {
            Field field = f4866a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e5) {
                e5.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z5) {
            Field field = f4866a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z5));
                } catch (IllegalAccessException e5) {
                    e5.printStackTrace();
                }
            }
        }
    }

    private class f implements Runnable {
        f() {
        }

        public void a() {
            F f5 = F.this;
            f5.f4860v = null;
            f5.removeCallbacks(this);
        }

        public void b() {
            F.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            F f5 = F.this;
            f5.f4860v = null;
            f5.drawableStateChanged();
        }
    }

    F(Context context, boolean z5) {
        super(context, null, AbstractC2186a.f21941x);
        this.f4848a = new Rect();
        this.f4849b = 0;
        this.f4850c = 0;
        this.f4851d = 0;
        this.f4852e = 0;
        this.f4856i = z5;
        setCacheColorHint(0);
    }

    private void a() {
        this.f4857j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f4853f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C0363f0 c0363f0 = this.f4858k;
        if (c0363f0 != null) {
            c0363f0.c();
            this.f4858k = null;
        }
    }

    private void b(View view, int i5) {
        performItemClick(view, i5, getItemIdAtPosition(i5));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f4848a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f4848a);
        selector.draw(canvas);
    }

    private void f(int i5, View view) {
        Rect rect = this.f4848a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f4849b;
        rect.top -= this.f4850c;
        rect.right += this.f4851d;
        rect.bottom += this.f4852e;
        boolean k5 = k();
        if (view.isEnabled() != k5) {
            l(!k5);
            if (i5 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void g(int i5, View view) {
        Drawable selector = getSelector();
        boolean z5 = (selector == null || i5 == -1) ? false : true;
        if (z5) {
            selector.setVisible(false, false);
        }
        f(i5, view);
        if (z5) {
            Rect rect = this.f4848a;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            N.a.k(selector, exactCenterX, exactCenterY);
        }
    }

    private void h(int i5, View view, float f5, float f6) {
        g(i5, view);
        Drawable selector = getSelector();
        if (selector == null || i5 == -1) {
            return;
        }
        N.a.k(selector, f5, f6);
    }

    private void i(View view, int i5, float f5, float f6) {
        View childAt;
        this.f4857j = true;
        a.a(this, f5, f6);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i6 = this.f4853f;
        if (i6 != -1 && (childAt = getChildAt(i6 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f4853f = i5;
        a.a(view, f5 - view.getLeft(), f6 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i5, view, f5, f6);
        j(false);
        refreshDrawableState();
    }

    private void j(boolean z5) {
        d dVar = this.f4854g;
        if (dVar != null) {
            dVar.b(z5);
        }
    }

    private boolean k() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this) : e.a(this);
    }

    private void l(boolean z5) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.b(this, z5);
        } else {
            e.b(this, z5);
        }
    }

    private boolean m() {
        return this.f4857j;
    }

    private void n() {
        Drawable selector = getSelector();
        if (selector != null && m() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    public int d(int i5, int i6, int i7, int i8, int i9) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int i10 = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < count) {
            int itemViewType = adapter.getItemViewType(i11);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            view = adapter.getView(i11, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i14 = layoutParams.height;
            view.measure(i5, i14 > 0 ? View.MeasureSpec.makeMeasureSpec(i14, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i11 > 0) {
                i10 += dividerHeight;
            }
            i10 += view.getMeasuredHeight();
            if (i10 >= i8) {
                return (i9 < 0 || i11 <= i9 || i13 <= 0 || i10 == i8) ? i8 : i13;
            }
            if (i9 >= 0 && i11 >= i9) {
                i13 = i10;
            }
            i11++;
        }
        return i10;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f4860v != null) {
            return;
        }
        super.drawableStateChanged();
        j(true);
        n();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
    
        if (r0 != 3) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(android.view.MotionEvent r8, int r9) {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L16
            r3 = 2
            if (r0 == r3) goto L14
            r9 = 3
            if (r0 == r9) goto L11
        Le:
            r9 = 0
            r3 = 1
            goto L46
        L11:
            r9 = 0
            r3 = 0
            goto L46
        L14:
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L1e
            goto L11
        L1e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L31
            r9 = 1
            goto L46
        L31:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.i(r3, r5, r4, r9)
            if (r0 != r1) goto Le
            r7.b(r3, r5)
            goto Le
        L46:
            if (r3 == 0) goto L4a
            if (r9 == 0) goto L4d
        L4a:
            r7.a()
        L4d:
            if (r3 == 0) goto L65
            androidx.core.widget.f r9 = r7.f4859l
            if (r9 != 0) goto L5a
            androidx.core.widget.f r9 = new androidx.core.widget.f
            r9.<init>(r7)
            r7.f4859l = r9
        L5a:
            androidx.core.widget.f r9 = r7.f4859l
            r9.m(r1)
            androidx.core.widget.f r9 = r7.f4859l
            r9.onTouch(r7, r8)
            return r3
        L65:
            androidx.core.widget.f r8 = r7.f4859l
            if (r8 == 0) goto L6c
            r8.m(r2)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.F.e(android.view.MotionEvent, int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f4856i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f4856i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f4856i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f4856i && this.f4855h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f4860v = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f4860v == null) {
            f fVar = new f();
            this.f4860v = fVar;
            fVar.b();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return onHoverEvent;
        }
        int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i5 < 30 || !b.a()) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                } else {
                    b.b(this, pointToPosition, childAt);
                }
            }
            n();
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f4853f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f4860v;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z5) {
        this.f4855h = z5;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f4854g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f4849b = rect.left;
        this.f4850c = rect.top;
        this.f4851d = rect.right;
        this.f4852e = rect.bottom;
    }
}
