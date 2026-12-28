package androidx.appcompat.widget;

import W.AbstractC0387s;
import W.C0397x;
import W.InterfaceC0395w;
import W.InterfaceC0400z;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AbstractC0440a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.customview.view.AbsSavedState;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import n.AbstractC2186a;
import o.AbstractC2242a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0395w {

    /* renamed from: W0, reason: collision with root package name */
    private int f5116W0;

    /* renamed from: X0, reason: collision with root package name */
    private int f5117X0;

    /* renamed from: Y0, reason: collision with root package name */
    private int f5118Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private O f5119Z0;

    /* renamed from: a, reason: collision with root package name */
    ActionMenuView f5120a;

    /* renamed from: a1, reason: collision with root package name */
    private int f5121a1;

    /* renamed from: b, reason: collision with root package name */
    private TextView f5122b;

    /* renamed from: b1, reason: collision with root package name */
    private int f5123b1;

    /* renamed from: c, reason: collision with root package name */
    private TextView f5124c;

    /* renamed from: c1, reason: collision with root package name */
    private int f5125c1;

    /* renamed from: d, reason: collision with root package name */
    private ImageButton f5126d;

    /* renamed from: d1, reason: collision with root package name */
    private CharSequence f5127d1;

    /* renamed from: e, reason: collision with root package name */
    private ImageView f5128e;

    /* renamed from: e1, reason: collision with root package name */
    private CharSequence f5129e1;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f5130f;

    /* renamed from: f1, reason: collision with root package name */
    private ColorStateList f5131f1;

    /* renamed from: g, reason: collision with root package name */
    private CharSequence f5132g;

    /* renamed from: g1, reason: collision with root package name */
    private ColorStateList f5133g1;

    /* renamed from: h, reason: collision with root package name */
    ImageButton f5134h;

    /* renamed from: h1, reason: collision with root package name */
    private boolean f5135h1;

    /* renamed from: i, reason: collision with root package name */
    View f5136i;

    /* renamed from: i1, reason: collision with root package name */
    private boolean f5137i1;

    /* renamed from: j, reason: collision with root package name */
    private Context f5138j;

    /* renamed from: j1, reason: collision with root package name */
    private final ArrayList f5139j1;

    /* renamed from: k, reason: collision with root package name */
    private int f5140k;

    /* renamed from: k1, reason: collision with root package name */
    private final ArrayList f5141k1;

    /* renamed from: l, reason: collision with root package name */
    private int f5142l;

    /* renamed from: l1, reason: collision with root package name */
    private final int[] f5143l1;

    /* renamed from: m1, reason: collision with root package name */
    final C0397x f5144m1;

    /* renamed from: n1, reason: collision with root package name */
    private ArrayList f5145n1;

    /* renamed from: o1, reason: collision with root package name */
    private final ActionMenuView.e f5146o1;

    /* renamed from: p1, reason: collision with root package name */
    private a0 f5147p1;

    /* renamed from: q1, reason: collision with root package name */
    private ActionMenuPresenter f5148q1;

    /* renamed from: r1, reason: collision with root package name */
    private f f5149r1;

    /* renamed from: s1, reason: collision with root package name */
    private j.a f5150s1;

    /* renamed from: t1, reason: collision with root package name */
    e.a f5151t1;

    /* renamed from: u1, reason: collision with root package name */
    private boolean f5152u1;

    /* renamed from: v, reason: collision with root package name */
    private int f5153v;

    /* renamed from: v1, reason: collision with root package name */
    private OnBackInvokedCallback f5154v1;

    /* renamed from: w, reason: collision with root package name */
    int f5155w;

    /* renamed from: w1, reason: collision with root package name */
    private OnBackInvokedDispatcher f5156w1;

    /* renamed from: x, reason: collision with root package name */
    private int f5157x;

    /* renamed from: x1, reason: collision with root package name */
    private boolean f5158x1;

    /* renamed from: y, reason: collision with root package name */
    private int f5159y;

    /* renamed from: y1, reason: collision with root package name */
    private final Runnable f5160y1;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f5144m1.d(menuItem)) {
                return true;
            }
            Toolbar.this.getClass();
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.R();
        }
    }

    class c implements e.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e.a aVar = Toolbar.this.f5151t1;
            return aVar != null && aVar.a(eVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (!Toolbar.this.f5120a.J()) {
                Toolbar.this.f5144m1.e(eVar);
            }
            e.a aVar = Toolbar.this.f5151t1;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    static class e {
        static OnBackInvokedDispatcher a(@NonNull View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @NonNull
        static OnBackInvokedCallback b(@NonNull final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.Z
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class f implements androidx.appcompat.view.menu.j {

        /* renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.e f5167a;

        /* renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.g f5168b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.j
        public void c(boolean z5) {
            if (this.f5168b != null) {
                androidx.appcompat.view.menu.e eVar = this.f5167a;
                if (eVar != null) {
                    int size = eVar.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        if (this.f5167a.getItem(i5) == this.f5168b) {
                            return;
                        }
                    }
                }
                e(this.f5167a, this.f5168b);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f5136i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).f();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f5136i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f5134h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f5136i = null;
            toolbar3.a();
            this.f5168b = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            Toolbar.this.S();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f5134h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f5134h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f5134h);
            }
            Toolbar.this.f5136i = gVar.getActionView();
            this.f5168b = gVar;
            ViewParent parent2 = Toolbar.this.f5136i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f5136i);
                }
                g generateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                generateDefaultLayoutParams.f4332a = (toolbar4.f5155w & 112) | 8388611;
                generateDefaultLayoutParams.f5170b = 2;
                toolbar4.f5136i.setLayoutParams(generateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f5136i);
            }
            Toolbar.this.K();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f5136i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).c();
            }
            Toolbar.this.S();
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public void i(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f5167a;
            if (eVar2 != null && (gVar = this.f5168b) != null) {
                eVar2.f(gVar);
            }
            this.f5167a = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean k(androidx.appcompat.view.menu.m mVar) {
            return false;
        }
    }

    public interface h {
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2186a.f21917L);
    }

    private boolean B(View view) {
        return view.getParent() == this || this.f5141k1.contains(view);
    }

    private int E(View view, int i5, int[] iArr, int i6) {
        g gVar = (g) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int max = i5 + Math.max(0, i7);
        iArr[0] = Math.max(0, -i7);
        int r5 = r(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, r5, max + measuredWidth, view.getMeasuredHeight() + r5);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int F(View view, int i5, int[] iArr, int i6) {
        g gVar = (g) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int max = i5 - Math.max(0, i7);
        iArr[1] = Math.max(0, -i7);
        int r5 = r(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, r5, max, view.getMeasuredHeight() + r5);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int G(View view, int i5, int i6, int i7, int i8, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i9 = marginLayoutParams.leftMargin - iArr[0];
        int i10 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i9) + Math.max(0, i10);
        iArr[0] = Math.max(0, -i9);
        iArr[1] = Math.max(0, -i10);
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight() + max + i6, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i7, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i8, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private void H(View view, int i5, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i7, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i8, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i9 >= 0) {
            if (mode != 0) {
                i9 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i9);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void I() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f5144m1.b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f5145n1 = currentMenuItems2;
    }

    private void J() {
        removeCallbacks(this.f5160y1);
        post(this.f5160y1);
    }

    private boolean P() {
        if (!this.f5152u1) {
            return false;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (Q(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean Q(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List list, int i5) {
        boolean z5 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int b5 = AbstractC0387s.b(i5, getLayoutDirection());
        list.clear();
        if (!z5) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f5170b == 0 && Q(childAt) && q(gVar.f4332a) == b5) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i7 = childCount - 1; i7 >= 0; i7--) {
            View childAt2 = getChildAt(i7);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f5170b == 0 && Q(childAt2) && q(gVar2.f4332a) == b5) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        g generateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        generateDefaultLayoutParams.f5170b = 1;
        if (!z5 || this.f5136i == null) {
            addView(view, generateDefaultLayoutParams);
        } else {
            view.setLayoutParams(generateDefaultLayoutParams);
            this.f5141k1.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i5 = 0; i5 < menu.size(); i5++) {
            arrayList.add(menu.getItem(i5));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f5119Z0 == null) {
            this.f5119Z0 = new O();
        }
    }

    private void i() {
        if (this.f5128e == null) {
            this.f5128e = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f5120a.N() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f5120a.getMenu();
            if (this.f5149r1 == null) {
                this.f5149r1 = new f();
            }
            this.f5120a.setExpandedActionViewsExclusive(true);
            eVar.c(this.f5149r1, this.f5138j);
            S();
        }
    }

    private void k() {
        if (this.f5120a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f5120a = actionMenuView;
            actionMenuView.setPopupTheme(this.f5140k);
            this.f5120a.setOnMenuItemClickListener(this.f5146o1);
            this.f5120a.O(this.f5150s1, new c());
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f4332a = (this.f5155w & 112) | 8388613;
            this.f5120a.setLayoutParams(generateDefaultLayoutParams);
            c(this.f5120a, false);
        }
    }

    private void m() {
        if (this.f5126d == null) {
            this.f5126d = new C0456l(getContext(), null, AbstractC2186a.f21916K);
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f4332a = (this.f5155w & 112) | 8388611;
            this.f5126d.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    private int q(int i5) {
        int layoutDirection = getLayoutDirection();
        int b5 = AbstractC0387s.b(i5, layoutDirection) & 7;
        return (b5 == 1 || b5 == 3 || b5 == 5) ? b5 : layoutDirection == 1 ? 5 : 3;
    }

    private int r(View view, int i5) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i6 = i5 > 0 ? (measuredHeight - i5) / 2 : 0;
        int s5 = s(gVar.f4332a);
        if (s5 == 48) {
            return getPaddingTop() - i6;
        }
        if (s5 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i6;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i7 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (i7 < i8) {
            i7 = i8;
        } else {
            int i9 = (((height - paddingBottom) - measuredHeight) - i7) - paddingTop;
            int i10 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i9 < i10) {
                i7 = Math.max(0, i7 - (i10 - i9));
            }
        }
        return paddingTop + i7;
    }

    private int s(int i5) {
        int i6 = i5 & 112;
        return (i6 == 16 || i6 == 48 || i6 == 80) ? i6 : this.f5125c1 & 112;
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private int u(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int v(List list, int[] iArr) {
        int i5 = iArr[0];
        int i6 = iArr[1];
        int size = list.size();
        int i7 = 0;
        int i8 = 0;
        while (i7 < size) {
            View view = (View) list.get(i7);
            g gVar = (g) view.getLayoutParams();
            int i9 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i5;
            int i10 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i6;
            int max = Math.max(0, i9);
            int max2 = Math.max(0, i10);
            int max3 = Math.max(0, -i9);
            int max4 = Math.max(0, -i10);
            i8 += max + view.getMeasuredWidth() + max2;
            i7++;
            i6 = max4;
            i5 = max3;
        }
        return i8;
    }

    public void A() {
        ArrayList arrayList = this.f5145n1;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        I();
    }

    public boolean C() {
        ActionMenuView actionMenuView = this.f5120a;
        return actionMenuView != null && actionMenuView.I();
    }

    public boolean D() {
        ActionMenuView actionMenuView = this.f5120a;
        return actionMenuView != null && actionMenuView.J();
    }

    void K() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f5170b != 2 && childAt != this.f5120a) {
                removeViewAt(childCount);
                this.f5141k1.add(childAt);
            }
        }
    }

    public void L(int i5, int i6) {
        h();
        this.f5119Z0.g(i5, i6);
    }

    public void M(androidx.appcompat.view.menu.e eVar, ActionMenuPresenter actionMenuPresenter) {
        if (eVar == null && this.f5120a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e N5 = this.f5120a.N();
        if (N5 == eVar) {
            return;
        }
        if (N5 != null) {
            N5.P(this.f5148q1);
            N5.P(this.f5149r1);
        }
        if (this.f5149r1 == null) {
            this.f5149r1 = new f();
        }
        actionMenuPresenter.G(true);
        if (eVar != null) {
            eVar.c(actionMenuPresenter, this.f5138j);
            eVar.c(this.f5149r1, this.f5138j);
        } else {
            actionMenuPresenter.i(this.f5138j, null);
            this.f5149r1.i(this.f5138j, null);
            actionMenuPresenter.c(true);
            this.f5149r1.c(true);
        }
        this.f5120a.setPopupTheme(this.f5140k);
        this.f5120a.setPresenter(actionMenuPresenter);
        this.f5148q1 = actionMenuPresenter;
        S();
    }

    public void N(Context context, int i5) {
        this.f5153v = i5;
        TextView textView = this.f5124c;
        if (textView != null) {
            textView.setTextAppearance(context, i5);
        }
    }

    public void O(Context context, int i5) {
        this.f5142l = i5;
        TextView textView = this.f5122b;
        if (textView != null) {
            textView.setTextAppearance(context, i5);
        }
    }

    public boolean R() {
        ActionMenuView actionMenuView = this.f5120a;
        return actionMenuView != null && actionMenuView.P();
    }

    void S() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a5 = e.a(this);
            boolean z5 = x() && a5 != null && isAttachedToWindow() && this.f5158x1;
            if (z5 && this.f5156w1 == null) {
                if (this.f5154v1 == null) {
                    this.f5154v1 = e.b(new Runnable() { // from class: androidx.appcompat.widget.X
                        @Override // java.lang.Runnable
                        public final void run() {
                            Toolbar.this.e();
                        }
                    });
                }
                e.c(a5, this.f5154v1);
                this.f5156w1 = a5;
                return;
            }
            if (z5 || (onBackInvokedDispatcher = this.f5156w1) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f5154v1);
            this.f5156w1 = null;
        }
    }

    void a() {
        for (int size = this.f5141k1.size() - 1; size >= 0; size--) {
            addView((View) this.f5141k1.get(size));
        }
        this.f5141k1.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f5120a) != null && actionMenuView.K();
    }

    public void e() {
        f fVar = this.f5149r1;
        androidx.appcompat.view.menu.g gVar = fVar == null ? null : fVar.f5168b;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f5120a;
        if (actionMenuView != null) {
            actionMenuView.B();
        }
    }

    void g() {
        if (this.f5134h == null) {
            C0456l c0456l = new C0456l(getContext(), null, AbstractC2186a.f21916K);
            this.f5134h = c0456l;
            c0456l.setImageDrawable(this.f5130f);
            this.f5134h.setContentDescription(this.f5132g);
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f4332a = (this.f5155w & 112) | 8388611;
            generateDefaultLayoutParams.f5170b = 2;
            this.f5134h.setLayoutParams(generateDefaultLayoutParams);
            this.f5134h.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f5134h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f5134h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        O o5 = this.f5119Z0;
        if (o5 != null) {
            return o5.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i5 = this.f5123b1;
        return i5 != Integer.MIN_VALUE ? i5 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        O o5 = this.f5119Z0;
        if (o5 != null) {
            return o5.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        O o5 = this.f5119Z0;
        if (o5 != null) {
            return o5.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        O o5 = this.f5119Z0;
        if (o5 != null) {
            return o5.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i5 = this.f5121a1;
        return i5 != Integer.MIN_VALUE ? i5 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e N5;
        ActionMenuView actionMenuView = this.f5120a;
        return (actionMenuView == null || (N5 = actionMenuView.N()) == null || !N5.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f5123b1, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f5121a1, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f5128e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f5128e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f5120a.getMenu();
    }

    View getNavButtonView() {
        return this.f5126d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f5126d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f5126d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f5148q1;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f5120a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f5138j;
    }

    public int getPopupTheme() {
        return this.f5140k;
    }

    public CharSequence getSubtitle() {
        return this.f5129e1;
    }

    final TextView getSubtitleTextView() {
        return this.f5124c;
    }

    public CharSequence getTitle() {
        return this.f5127d1;
    }

    public int getTitleMarginBottom() {
        return this.f5118Y0;
    }

    public int getTitleMarginEnd() {
        return this.f5116W0;
    }

    public int getTitleMarginStart() {
        return this.f5159y;
    }

    public int getTitleMarginTop() {
        return this.f5117X0;
    }

    final TextView getTitleTextView() {
        return this.f5122b;
    }

    public D getWrapper() {
        if (this.f5147p1 == null) {
            this.f5147p1 = new a0(this, true);
        }
        return this.f5147p1;
    }

    @Override // W.InterfaceC0395w
    public void l(InterfaceC0400z interfaceC0400z) {
        this.f5144m1.a(interfaceC0400z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        S();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f5160y1);
        S();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f5137i1 = false;
        }
        if (!this.f5137i1) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f5137i1 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f5137i1 = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0298 A[LOOP:0: B:40:0x0296->B:41:0x0298, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02b6 A[LOOP:1: B:44:0x02b4->B:45:0x02b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02ec A[LOOP:2: B:53:0x02ea->B:54:0x02ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int[] iArr2 = this.f5143l1;
        boolean b5 = h0.b(this);
        int i14 = !b5 ? 1 : 0;
        if (Q(this.f5126d)) {
            H(this.f5126d, i5, 0, i6, 0, this.f5157x);
            i7 = this.f5126d.getMeasuredWidth() + t(this.f5126d);
            i8 = Math.max(0, this.f5126d.getMeasuredHeight() + u(this.f5126d));
            i9 = View.combineMeasuredStates(0, this.f5126d.getMeasuredState());
        } else {
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        if (Q(this.f5134h)) {
            H(this.f5134h, i5, 0, i6, 0, this.f5157x);
            i7 = this.f5134h.getMeasuredWidth() + t(this.f5134h);
            i8 = Math.max(i8, this.f5134h.getMeasuredHeight() + u(this.f5134h));
            i9 = View.combineMeasuredStates(i9, this.f5134h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i7);
        iArr2[b5 ? 1 : 0] = Math.max(0, currentContentInsetStart - i7);
        if (Q(this.f5120a)) {
            H(this.f5120a, i5, max, i6, 0, this.f5157x);
            i10 = this.f5120a.getMeasuredWidth() + t(this.f5120a);
            i8 = Math.max(i8, this.f5120a.getMeasuredHeight() + u(this.f5120a));
            i9 = View.combineMeasuredStates(i9, this.f5120a.getMeasuredState());
        } else {
            i10 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i10);
        iArr2[i14] = Math.max(0, currentContentInsetEnd - i10);
        if (Q(this.f5136i)) {
            iArr = iArr2;
            max2 += G(this.f5136i, i5, max2, i6, 0, iArr);
            i8 = Math.max(i8, this.f5136i.getMeasuredHeight() + u(this.f5136i));
            i9 = View.combineMeasuredStates(i9, this.f5136i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (Q(this.f5128e)) {
            max2 += G(this.f5128e, i5, max2, i6, 0, iArr);
            i8 = Math.max(i8, this.f5128e.getMeasuredHeight() + u(this.f5128e));
            i9 = View.combineMeasuredStates(i9, this.f5128e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (((g) childAt.getLayoutParams()).f5170b == 0 && Q(childAt)) {
                max2 += G(childAt, i5, max2, i6, 0, iArr);
                int max3 = Math.max(i8, childAt.getMeasuredHeight() + u(childAt));
                i9 = View.combineMeasuredStates(i9, childAt.getMeasuredState());
                i8 = max3;
            } else {
                max2 = max2;
            }
        }
        int i16 = max2;
        int i17 = this.f5117X0 + this.f5118Y0;
        int i18 = this.f5159y + this.f5116W0;
        if (Q(this.f5122b)) {
            G(this.f5122b, i5, i16 + i18, i6, i17, iArr);
            int measuredWidth = this.f5122b.getMeasuredWidth() + t(this.f5122b);
            int measuredHeight = this.f5122b.getMeasuredHeight() + u(this.f5122b);
            i12 = measuredWidth;
            i11 = View.combineMeasuredStates(i9, this.f5122b.getMeasuredState());
            i13 = measuredHeight;
        } else {
            i11 = i9;
            i12 = 0;
            i13 = 0;
        }
        if (Q(this.f5124c)) {
            i12 = Math.max(i12, G(this.f5124c, i5, i16 + i18, i6, i17 + i13, iArr));
            i13 += this.f5124c.getMeasuredHeight() + u(this.f5124c);
            i11 = View.combineMeasuredStates(i11, this.f5124c.getMeasuredState());
        }
        int max4 = Math.max(i8, i13);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i16 + i12 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i5, (-16777216) & i11), P() ? 0 : View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i6, i11 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.i());
        ActionMenuView actionMenuView = this.f5120a;
        androidx.appcompat.view.menu.e N5 = actionMenuView != null ? actionMenuView.N() : null;
        int i5 = savedState.f5161c;
        if (i5 != 0 && this.f5149r1 != null && N5 != null && (findItem = N5.findItem(i5)) != null) {
            findItem.expandActionView();
        }
        if (savedState.f5162d) {
            J();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i5) {
        super.onRtlPropertiesChanged(i5);
        h();
        this.f5119Z0.f(i5 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        f fVar = this.f5149r1;
        if (fVar != null && (gVar = fVar.f5168b) != null) {
            savedState.f5161c = gVar.getItemId();
        }
        savedState.f5162d = D();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5135h1 = false;
        }
        if (!this.f5135h1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f5135h1 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f5135h1 = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g ? new g((g) layoutParams) : layoutParams instanceof AbstractC0440a.C0079a ? new g((AbstractC0440a.C0079a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    public void setBackInvokedCallbackEnabled(boolean z5) {
        if (this.f5158x1 != z5) {
            this.f5158x1 = z5;
            S();
        }
    }

    public void setCollapseContentDescription(int i5) {
        setCollapseContentDescription(i5 != 0 ? getContext().getText(i5) : null);
    }

    public void setCollapseIcon(int i5) {
        setCollapseIcon(AbstractC2242a.b(getContext(), i5));
    }

    public void setCollapsible(boolean z5) {
        this.f5152u1 = z5;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i5) {
        if (i5 < 0) {
            i5 = Integer.MIN_VALUE;
        }
        if (i5 != this.f5123b1) {
            this.f5123b1 = i5;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i5) {
        if (i5 < 0) {
            i5 = Integer.MIN_VALUE;
        }
        if (i5 != this.f5121a1) {
            this.f5121a1 = i5;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i5) {
        setLogo(AbstractC2242a.b(getContext(), i5));
    }

    public void setLogoDescription(int i5) {
        setLogoDescription(getContext().getText(i5));
    }

    public void setNavigationContentDescription(int i5) {
        setNavigationContentDescription(i5 != 0 ? getContext().getText(i5) : null);
    }

    public void setNavigationIcon(int i5) {
        setNavigationIcon(AbstractC2242a.b(getContext(), i5));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m();
        this.f5126d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f5120a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i5) {
        if (this.f5140k != i5) {
            this.f5140k = i5;
            if (i5 == 0) {
                this.f5138j = getContext();
            } else {
                this.f5138j = new ContextThemeWrapper(getContext(), i5);
            }
        }
    }

    public void setSubtitle(int i5) {
        setSubtitle(getContext().getText(i5));
    }

    public void setSubtitleTextColor(int i5) {
        setSubtitleTextColor(ColorStateList.valueOf(i5));
    }

    public void setTitle(int i5) {
        setTitle(getContext().getText(i5));
    }

    public void setTitleMarginBottom(int i5) {
        this.f5118Y0 = i5;
        requestLayout();
    }

    public void setTitleMarginEnd(int i5) {
        this.f5116W0 = i5;
        requestLayout();
    }

    public void setTitleMarginStart(int i5) {
        this.f5159y = i5;
        requestLayout();
    }

    public void setTitleMarginTop(int i5) {
        this.f5117X0 = i5;
        requestLayout();
    }

    public void setTitleTextColor(int i5) {
        setTitleTextColor(ColorStateList.valueOf(i5));
    }

    @Override // W.InterfaceC0395w
    public void w(InterfaceC0400z interfaceC0400z) {
        this.f5144m1.f(interfaceC0400z);
    }

    public boolean x() {
        f fVar = this.f5149r1;
        return (fVar == null || fVar.f5168b == null) ? false : true;
    }

    public boolean y() {
        ActionMenuView actionMenuView = this.f5120a;
        return actionMenuView != null && actionMenuView.H();
    }

    public void z(int i5) {
        getMenuInflater().inflate(i5, getMenu());
    }

    public static class g extends AbstractC0440a.C0079a {

        /* renamed from: b, reason: collision with root package name */
        int f5170b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5170b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i5, int i6) {
            super(i5, i6);
            this.f5170b = 0;
            this.f4332a = 8388627;
        }

        public g(g gVar) {
            super((AbstractC0440a.C0079a) gVar);
            this.f5170b = 0;
            this.f5170b = gVar.f5170b;
        }

        public g(AbstractC0440a.C0079a c0079a) {
            super(c0079a);
            this.f5170b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5170b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5170b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f5125c1 = 8388627;
        this.f5139j1 = new ArrayList();
        this.f5141k1 = new ArrayList();
        this.f5143l1 = new int[2];
        this.f5144m1 = new C0397x(new Runnable() { // from class: androidx.appcompat.widget.Y
            @Override // java.lang.Runnable
            public final void run() {
                Toolbar.this.A();
            }
        });
        this.f5145n1 = new ArrayList();
        this.f5146o1 = new a();
        this.f5160y1 = new b();
        W v5 = W.v(getContext(), attributeSet, n.j.f22244f3, i5, 0);
        W.X.m0(this, context, n.j.f22244f3, attributeSet, v5.r(), i5, 0);
        this.f5142l = v5.n(n.j.f22130H3, 0);
        this.f5153v = v5.n(n.j.f22339y3, 0);
        this.f5125c1 = v5.l(n.j.f22249g3, this.f5125c1);
        this.f5155w = v5.l(n.j.f22254h3, 48);
        int e5 = v5.e(n.j.f22100B3, 0);
        e5 = v5.s(n.j.f22125G3) ? v5.e(n.j.f22125G3, e5) : e5;
        this.f5118Y0 = e5;
        this.f5117X0 = e5;
        this.f5116W0 = e5;
        this.f5159y = e5;
        int e6 = v5.e(n.j.f22115E3, -1);
        if (e6 >= 0) {
            this.f5159y = e6;
        }
        int e7 = v5.e(n.j.f22110D3, -1);
        if (e7 >= 0) {
            this.f5116W0 = e7;
        }
        int e8 = v5.e(n.j.f22120F3, -1);
        if (e8 >= 0) {
            this.f5117X0 = e8;
        }
        int e9 = v5.e(n.j.f22105C3, -1);
        if (e9 >= 0) {
            this.f5118Y0 = e9;
        }
        this.f5157x = v5.f(n.j.f22309s3, -1);
        int e10 = v5.e(n.j.f22289o3, Integer.MIN_VALUE);
        int e11 = v5.e(n.j.f22269k3, Integer.MIN_VALUE);
        int f5 = v5.f(n.j.f22279m3, 0);
        int f6 = v5.f(n.j.f22284n3, 0);
        h();
        this.f5119Z0.e(f5, f6);
        if (e10 != Integer.MIN_VALUE || e11 != Integer.MIN_VALUE) {
            this.f5119Z0.g(e10, e11);
        }
        this.f5121a1 = v5.e(n.j.f22294p3, Integer.MIN_VALUE);
        this.f5123b1 = v5.e(n.j.f22274l3, Integer.MIN_VALUE);
        this.f5130f = v5.g(n.j.f22264j3);
        this.f5132g = v5.p(n.j.f22259i3);
        CharSequence p5 = v5.p(n.j.f22095A3);
        if (!TextUtils.isEmpty(p5)) {
            setTitle(p5);
        }
        CharSequence p6 = v5.p(n.j.f22334x3);
        if (!TextUtils.isEmpty(p6)) {
            setSubtitle(p6);
        }
        this.f5138j = getContext();
        setPopupTheme(v5.n(n.j.f22329w3, 0));
        Drawable g5 = v5.g(n.j.f22324v3);
        if (g5 != null) {
            setNavigationIcon(g5);
        }
        CharSequence p7 = v5.p(n.j.f22319u3);
        if (!TextUtils.isEmpty(p7)) {
            setNavigationContentDescription(p7);
        }
        Drawable g6 = v5.g(n.j.f22299q3);
        if (g6 != null) {
            setLogo(g6);
        }
        CharSequence p8 = v5.p(n.j.f22304r3);
        if (!TextUtils.isEmpty(p8)) {
            setLogoDescription(p8);
        }
        if (v5.s(n.j.f22135I3)) {
            setTitleTextColor(v5.c(n.j.f22135I3));
        }
        if (v5.s(n.j.f22344z3)) {
            setSubtitleTextColor(v5.c(n.j.f22344z3));
        }
        if (v5.s(n.j.f22314t3)) {
            z(v5.n(n.j.f22314t3, 0));
        }
        v5.x();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f5134h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f5134h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f5134h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f5130f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!B(this.f5128e)) {
                c(this.f5128e, true);
            }
        } else {
            ImageView imageView = this.f5128e;
            if (imageView != null && B(imageView)) {
                removeView(this.f5128e);
                this.f5141k1.remove(this.f5128e);
            }
        }
        ImageView imageView2 = this.f5128e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f5128e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m();
        }
        ImageButton imageButton = this.f5126d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            b0.a(this.f5126d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m();
            if (!B(this.f5126d)) {
                c(this.f5126d, true);
            }
        } else {
            ImageButton imageButton = this.f5126d;
            if (imageButton != null && B(imageButton)) {
                removeView(this.f5126d);
                this.f5141k1.remove(this.f5126d);
            }
        }
        ImageButton imageButton2 = this.f5126d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f5124c;
            if (textView != null && B(textView)) {
                removeView(this.f5124c);
                this.f5141k1.remove(this.f5124c);
            }
        } else {
            if (this.f5124c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f5124c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f5124c.setEllipsize(TextUtils.TruncateAt.END);
                int i5 = this.f5153v;
                if (i5 != 0) {
                    this.f5124c.setTextAppearance(context, i5);
                }
                ColorStateList colorStateList = this.f5133g1;
                if (colorStateList != null) {
                    this.f5124c.setTextColor(colorStateList);
                }
            }
            if (!B(this.f5124c)) {
                c(this.f5124c, true);
            }
        }
        TextView textView2 = this.f5124c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f5129e1 = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f5133g1 = colorStateList;
        TextView textView = this.f5124c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f5122b;
            if (textView != null && B(textView)) {
                removeView(this.f5122b);
                this.f5141k1.remove(this.f5122b);
            }
        } else {
            if (this.f5122b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f5122b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f5122b.setEllipsize(TextUtils.TruncateAt.END);
                int i5 = this.f5142l;
                if (i5 != 0) {
                    this.f5122b.setTextAppearance(context, i5);
                }
                ColorStateList colorStateList = this.f5131f1;
                if (colorStateList != null) {
                    this.f5122b.setTextColor(colorStateList);
                }
            }
            if (!B(this.f5122b)) {
                c(this.f5122b, true);
            }
        }
        TextView textView2 = this.f5122b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f5127d1 = charSequence;
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f5131f1 = colorStateList;
        TextView textView = this.f5122b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        int f5161c;

        /* renamed from: d, reason: collision with root package name */
        boolean f5162d;

        class a implements Parcelable.ClassLoaderCreator {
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
            this.f5161c = parcel.readInt();
            this.f5162d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f5161c);
            parcel.writeInt(this.f5162d ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
