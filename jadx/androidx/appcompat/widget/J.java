package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import n.AbstractC2186a;
import s.InterfaceC2355e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class J implements InterfaceC2355e {

    /* renamed from: j1, reason: collision with root package name */
    private static Method f4896j1;

    /* renamed from: k1, reason: collision with root package name */
    private static Method f4897k1;

    /* renamed from: l1, reason: collision with root package name */
    private static Method f4898l1;

    /* renamed from: W0, reason: collision with root package name */
    private Drawable f4899W0;

    /* renamed from: X, reason: collision with root package name */
    private int f4900X;

    /* renamed from: X0, reason: collision with root package name */
    private AdapterView.OnItemClickListener f4901X0;

    /* renamed from: Y, reason: collision with root package name */
    private DataSetObserver f4902Y;

    /* renamed from: Y0, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f4903Y0;

    /* renamed from: Z, reason: collision with root package name */
    private View f4904Z;

    /* renamed from: Z0, reason: collision with root package name */
    final i f4905Z0;

    /* renamed from: a, reason: collision with root package name */
    private Context f4906a;

    /* renamed from: a1, reason: collision with root package name */
    private final h f4907a1;

    /* renamed from: b, reason: collision with root package name */
    private ListAdapter f4908b;

    /* renamed from: b1, reason: collision with root package name */
    private final g f4909b1;

    /* renamed from: c, reason: collision with root package name */
    F f4910c;

    /* renamed from: c1, reason: collision with root package name */
    private final e f4911c1;

    /* renamed from: d, reason: collision with root package name */
    private int f4912d;

    /* renamed from: d1, reason: collision with root package name */
    private Runnable f4913d1;

    /* renamed from: e, reason: collision with root package name */
    private int f4914e;

    /* renamed from: e1, reason: collision with root package name */
    final Handler f4915e1;

    /* renamed from: f, reason: collision with root package name */
    private int f4916f;

    /* renamed from: f1, reason: collision with root package name */
    private final Rect f4917f1;

    /* renamed from: g, reason: collision with root package name */
    private int f4918g;

    /* renamed from: g1, reason: collision with root package name */
    private Rect f4919g1;

    /* renamed from: h, reason: collision with root package name */
    private int f4920h;

    /* renamed from: h1, reason: collision with root package name */
    private boolean f4921h1;

    /* renamed from: i, reason: collision with root package name */
    private boolean f4922i;

    /* renamed from: i1, reason: collision with root package name */
    PopupWindow f4923i1;

    /* renamed from: j, reason: collision with root package name */
    private boolean f4924j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4925k;

    /* renamed from: l, reason: collision with root package name */
    private int f4926l;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4927v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f4928w;

    /* renamed from: x, reason: collision with root package name */
    int f4929x;

    /* renamed from: y, reason: collision with root package name */
    private View f4930y;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View t5 = J.this.t();
            if (t5 == null || t5.getWindowToken() == null) {
                return;
            }
            J.this.h();
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i5, long j5) {
            F f5;
            if (i5 == -1 || (f5 = J.this.f4910c) == null) {
                return;
            }
            f5.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    static class c {
        static int a(PopupWindow popupWindow, View view, int i5, boolean z5) {
            return popupWindow.getMaxAvailableHeight(view, i5, z5);
        }
    }

    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z5) {
            popupWindow.setIsClippedToScreen(z5);
        }
    }

    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            J.this.r();
        }
    }

    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (J.this.a()) {
                J.this.h();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            J.this.dismiss();
        }
    }

    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i5, int i6, int i7) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i5) {
            if (i5 != 1 || J.this.A() || J.this.f4923i1.getContentView() == null) {
                return;
            }
            J j5 = J.this;
            j5.f4915e1.removeCallbacks(j5.f4905Z0);
            J.this.f4905Z0.run();
        }
    }

    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = J.this.f4923i1) != null && popupWindow.isShowing() && x5 >= 0 && x5 < J.this.f4923i1.getWidth() && y5 >= 0 && y5 < J.this.f4923i1.getHeight()) {
                J j5 = J.this;
                j5.f4915e1.postDelayed(j5.f4905Z0, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            J j6 = J.this;
            j6.f4915e1.removeCallbacks(j6.f4905Z0);
            return false;
        }
    }

    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            F f5 = J.this.f4910c;
            if (f5 == null || !f5.isAttachedToWindow() || J.this.f4910c.getCount() <= J.this.f4910c.getChildCount()) {
                return;
            }
            int childCount = J.this.f4910c.getChildCount();
            J j5 = J.this;
            if (childCount <= j5.f4929x) {
                j5.f4923i1.setInputMethodMode(2);
                J.this.h();
            }
        }
    }

    static {
        int i5 = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i5 <= 28) {
            try {
                f4896j1 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f4898l1 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f4897k1 = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public J(Context context) {
        this(context, null, AbstractC2186a.f21907B);
    }

    private void C() {
        View view = this.f4930y;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f4930y);
            }
        }
    }

    private void O(boolean z5) {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.f4923i1, z5);
            return;
        }
        Method method = f4896j1;
        if (method != null) {
            try {
                method.invoke(this.f4923i1, Boolean.valueOf(z5));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int q() {
        int i5;
        int i6;
        int makeMeasureSpec;
        int i7;
        if (this.f4910c == null) {
            Context context = this.f4906a;
            this.f4913d1 = new a();
            F s5 = s(context, !this.f4921h1);
            this.f4910c = s5;
            Drawable drawable = this.f4899W0;
            if (drawable != null) {
                s5.setSelector(drawable);
            }
            this.f4910c.setAdapter(this.f4908b);
            this.f4910c.setOnItemClickListener(this.f4901X0);
            this.f4910c.setFocusable(true);
            this.f4910c.setFocusableInTouchMode(true);
            this.f4910c.setOnItemSelectedListener(new b());
            this.f4910c.setOnScrollListener(this.f4909b1);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f4903Y0;
            if (onItemSelectedListener != null) {
                this.f4910c.setOnItemSelectedListener(onItemSelectedListener);
            }
            View view = this.f4910c;
            View view2 = this.f4930y;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i8 = this.f4900X;
                if (i8 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                } else if (i8 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f4900X);
                } else {
                    linearLayout.addView(view, layoutParams);
                    linearLayout.addView(view2);
                }
                int i9 = this.f4914e;
                if (i9 >= 0) {
                    i7 = Integer.MIN_VALUE;
                } else {
                    i9 = 0;
                    i7 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i9, i7), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i5 = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                i5 = 0;
            }
            this.f4923i1.setContentView(view);
        } else {
            View view3 = this.f4930y;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                i5 = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i5 = 0;
            }
        }
        Drawable background = this.f4923i1.getBackground();
        if (background != null) {
            background.getPadding(this.f4917f1);
            Rect rect = this.f4917f1;
            int i10 = rect.top;
            i6 = rect.bottom + i10;
            if (!this.f4922i) {
                this.f4918g = -i10;
            }
        } else {
            this.f4917f1.setEmpty();
            i6 = 0;
        }
        int u5 = u(t(), this.f4918g, this.f4923i1.getInputMethodMode() == 2);
        if (this.f4927v || this.f4912d == -1) {
            return u5 + i6;
        }
        int i11 = this.f4914e;
        if (i11 == -2) {
            int i12 = this.f4906a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f4917f1;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i11 != -1) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            int i13 = this.f4906a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f4917f1;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - (rect3.left + rect3.right), 1073741824);
        }
        int d5 = this.f4910c.d(makeMeasureSpec, 0, -1, u5 - i5, -1);
        if (d5 > 0) {
            i5 += i6 + this.f4910c.getPaddingTop() + this.f4910c.getPaddingBottom();
        }
        return d5 + i5;
    }

    private int u(View view, int i5, boolean z5) {
        if (Build.VERSION.SDK_INT > 23) {
            return c.a(this.f4923i1, view, i5, z5);
        }
        Method method = f4897k1;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f4923i1, view, Integer.valueOf(i5), Boolean.valueOf(z5))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f4923i1.getMaxAvailableHeight(view, i5);
    }

    public boolean A() {
        return this.f4923i1.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.f4921h1;
    }

    public void D(View view) {
        this.f4904Z = view;
    }

    public void E(int i5) {
        this.f4923i1.setAnimationStyle(i5);
    }

    public void F(int i5) {
        Drawable background = this.f4923i1.getBackground();
        if (background == null) {
            R(i5);
            return;
        }
        background.getPadding(this.f4917f1);
        Rect rect = this.f4917f1;
        this.f4914e = rect.left + rect.right + i5;
    }

    public void G(int i5) {
        this.f4926l = i5;
    }

    public void H(Rect rect) {
        this.f4919g1 = rect != null ? new Rect(rect) : null;
    }

    public void I(int i5) {
        this.f4923i1.setInputMethodMode(i5);
    }

    public void J(boolean z5) {
        this.f4921h1 = z5;
        this.f4923i1.setFocusable(z5);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.f4923i1.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f4901X0 = onItemClickListener;
    }

    public void M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f4903Y0 = onItemSelectedListener;
    }

    public void N(boolean z5) {
        this.f4925k = true;
        this.f4924j = z5;
    }

    public void P(int i5) {
        this.f4900X = i5;
    }

    public void Q(int i5) {
        F f5 = this.f4910c;
        if (!a() || f5 == null) {
            return;
        }
        f5.setListSelectionHidden(false);
        f5.setSelection(i5);
        if (f5.getChoiceMode() != 0) {
            f5.setItemChecked(i5, true);
        }
    }

    public void R(int i5) {
        this.f4914e = i5;
    }

    @Override // s.InterfaceC2355e
    public boolean a() {
        return this.f4923i1.isShowing();
    }

    public int b() {
        return this.f4916f;
    }

    public void d(int i5) {
        this.f4916f = i5;
    }

    @Override // s.InterfaceC2355e
    public void dismiss() {
        this.f4923i1.dismiss();
        C();
        this.f4923i1.setContentView(null);
        this.f4910c = null;
        this.f4915e1.removeCallbacks(this.f4905Z0);
    }

    public Drawable g() {
        return this.f4923i1.getBackground();
    }

    @Override // s.InterfaceC2355e
    public void h() {
        int q5 = q();
        boolean A5 = A();
        androidx.core.widget.g.b(this.f4923i1, this.f4920h);
        if (this.f4923i1.isShowing()) {
            if (t().isAttachedToWindow()) {
                int i5 = this.f4914e;
                if (i5 == -1) {
                    i5 = -1;
                } else if (i5 == -2) {
                    i5 = t().getWidth();
                }
                int i6 = this.f4912d;
                if (i6 == -1) {
                    if (!A5) {
                        q5 = -1;
                    }
                    if (A5) {
                        this.f4923i1.setWidth(this.f4914e == -1 ? -1 : 0);
                        this.f4923i1.setHeight(0);
                    } else {
                        this.f4923i1.setWidth(this.f4914e == -1 ? -1 : 0);
                        this.f4923i1.setHeight(-1);
                    }
                } else if (i6 != -2) {
                    q5 = i6;
                }
                this.f4923i1.setOutsideTouchable((this.f4928w || this.f4927v) ? false : true);
                this.f4923i1.update(t(), this.f4916f, this.f4918g, i5 < 0 ? -1 : i5, q5 < 0 ? -1 : q5);
                return;
            }
            return;
        }
        int i7 = this.f4914e;
        if (i7 == -1) {
            i7 = -1;
        } else if (i7 == -2) {
            i7 = t().getWidth();
        }
        int i8 = this.f4912d;
        if (i8 == -1) {
            q5 = -1;
        } else if (i8 != -2) {
            q5 = i8;
        }
        this.f4923i1.setWidth(i7);
        this.f4923i1.setHeight(q5);
        O(true);
        this.f4923i1.setOutsideTouchable((this.f4928w || this.f4927v) ? false : true);
        this.f4923i1.setTouchInterceptor(this.f4907a1);
        if (this.f4925k) {
            androidx.core.widget.g.a(this.f4923i1, this.f4924j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f4898l1;
            if (method != null) {
                try {
                    method.invoke(this.f4923i1, this.f4919g1);
                } catch (Exception e5) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e5);
                }
            }
        } else {
            d.a(this.f4923i1, this.f4919g1);
        }
        androidx.core.widget.g.c(this.f4923i1, t(), this.f4916f, this.f4918g, this.f4926l);
        this.f4910c.setSelection(-1);
        if (!this.f4921h1 || this.f4910c.isInTouchMode()) {
            r();
        }
        if (this.f4921h1) {
            return;
        }
        this.f4915e1.post(this.f4911c1);
    }

    @Override // s.InterfaceC2355e
    public ListView j() {
        return this.f4910c;
    }

    public void k(Drawable drawable) {
        this.f4923i1.setBackgroundDrawable(drawable);
    }

    public void l(int i5) {
        this.f4918g = i5;
        this.f4922i = true;
    }

    public int o() {
        if (this.f4922i) {
            return this.f4918g;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f4902Y;
        if (dataSetObserver == null) {
            this.f4902Y = new f();
        } else {
            ListAdapter listAdapter2 = this.f4908b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f4908b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f4902Y);
        }
        F f5 = this.f4910c;
        if (f5 != null) {
            f5.setAdapter(this.f4908b);
        }
    }

    public void r() {
        F f5 = this.f4910c;
        if (f5 != null) {
            f5.setListSelectionHidden(true);
            f5.requestLayout();
        }
    }

    F s(Context context, boolean z5) {
        return new F(context, z5);
    }

    public View t() {
        return this.f4904Z;
    }

    public Object v() {
        if (a()) {
            return this.f4910c.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (a()) {
            return this.f4910c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (a()) {
            return this.f4910c.getSelectedItemPosition();
        }
        return -1;
    }

    public View y() {
        if (a()) {
            return this.f4910c.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.f4914e;
    }

    public J(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public J(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f4912d = -2;
        this.f4914e = -2;
        this.f4920h = 1002;
        this.f4926l = 0;
        this.f4927v = false;
        this.f4928w = false;
        this.f4929x = Integer.MAX_VALUE;
        this.f4900X = 0;
        this.f4905Z0 = new i();
        this.f4907a1 = new h();
        this.f4909b1 = new g();
        this.f4911c1 = new e();
        this.f4917f1 = new Rect();
        this.f4906a = context;
        this.f4915e1 = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f22272l1, i5, i6);
        this.f4916f = obtainStyledAttributes.getDimensionPixelOffset(n.j.f22277m1, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(n.j.f22282n1, 0);
        this.f4918g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f4922i = true;
        }
        obtainStyledAttributes.recycle();
        C0459o c0459o = new C0459o(context, attributeSet, i5, i6);
        this.f4923i1 = c0459o;
        c0459o.setInputMethodMode(1);
    }
}
