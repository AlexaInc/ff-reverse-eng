package com.google.android.material.textfield;

import W.X;
import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.C0447c;
import java.util.List;
import w4.AbstractC2443a;
import w4.AbstractC2445c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class w extends C0447c {

    /* renamed from: e, reason: collision with root package name */
    private final androidx.appcompat.widget.J f18038e;

    /* renamed from: f, reason: collision with root package name */
    private final AccessibilityManager f18039f;

    /* renamed from: g, reason: collision with root package name */
    private final Rect f18040g;

    /* renamed from: h, reason: collision with root package name */
    private final int f18041h;

    /* renamed from: i, reason: collision with root package name */
    private final float f18042i;

    /* renamed from: j, reason: collision with root package name */
    private ColorStateList f18043j;

    /* renamed from: k, reason: collision with root package name */
    private int f18044k;

    /* renamed from: l, reason: collision with root package name */
    private ColorStateList f18045l;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
            w wVar = w.this;
            w.this.l(i5 < 0 ? wVar.f18038e.v() : wVar.getAdapter().getItem(i5));
            AdapterView.OnItemClickListener onItemClickListener = w.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i5 < 0) {
                    view = w.this.f18038e.y();
                    i5 = w.this.f18038e.x();
                    j5 = w.this.f18038e.w();
                }
                onItemClickListener.onItemClick(w.this.f18038e.j(), view, i5, j5);
            }
            w.this.f18038e.dismiss();
        }
    }

    private class b extends ArrayAdapter {

        /* renamed from: a, reason: collision with root package name */
        private ColorStateList f18047a;

        /* renamed from: b, reason: collision with root package name */
        private ColorStateList f18048b;

        b(Context context, int i5, String[] strArr) {
            super(context, i5, strArr);
            f();
        }

        private ColorStateList a() {
            if (!c() || !d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{C4.a.j(w.this.f18044k, w.this.f18045l.getColorForState(iArr2, 0)), C4.a.j(w.this.f18044k, w.this.f18045l.getColorForState(iArr, 0)), w.this.f18044k});
        }

        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(w.this.f18044k);
            if (this.f18048b == null) {
                return colorDrawable;
            }
            N.a.o(colorDrawable, this.f18047a);
            return new RippleDrawable(this.f18048b, colorDrawable, null);
        }

        private boolean c() {
            return w.this.f18044k != 0;
        }

        private boolean d() {
            return w.this.f18045l != null;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{w.this.f18045l.getColorForState(iArr, 0), 0});
        }

        void f() {
            this.f18048b = e();
            this.f18047a = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i5, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i5, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                X.s0(textView, w.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23305b);
    }

    private TextInputLayout f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean g() {
        return i() || h();
    }

    private boolean h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f18039f;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f18039f.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean i() {
        AccessibilityManager accessibilityManager = this.f18039f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private int j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout f5 = f();
        int i5 = 0;
        if (adapter == null || f5 == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f18038e.x()) + 15);
        View view = null;
        int i6 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i5) {
                view = null;
                i5 = itemViewType;
            }
            view = adapter.getView(max, view, f5);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i6 = Math.max(i6, view.getMeasuredWidth());
        }
        Drawable g5 = this.f18038e.g();
        if (g5 != null) {
            g5.getPadding(this.f18040g);
            Rect rect = this.f18040g;
            i6 += rect.left + rect.right;
        }
        return i6 + f5.getEndIconView().getMeasuredWidth();
    }

    private void k() {
        TextInputLayout f5 = f();
        if (f5 != null) {
            f5.p0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (g()) {
            this.f18038e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f18043j;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout f5 = f();
        return (f5 == null || !f5.R()) ? super.getHint() : f5.getHint();
    }

    public float getPopupElevation() {
        return this.f18042i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f18044k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f18045l;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout f5 = f();
        if (f5 != null && f5.R() && super.getHint() == null && com.google.android.material.internal.e.d()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f18038e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        if (View.MeasureSpec.getMode(i5) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), j()), View.MeasureSpec.getSize(i5)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z5) {
        if (g()) {
            return;
        }
        super.onWindowFocusChanged(z5);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t5) {
        super.setAdapter(t5);
        this.f18038e.p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        androidx.appcompat.widget.J j5 = this.f18038e;
        if (j5 != null) {
            j5.k(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i5) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i5));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f18043j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof M4.g) {
            ((M4.g) dropDownBackground).U(this.f18043j);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f18038e.M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i5) {
        super.setRawInputType(i5);
        k();
    }

    public void setSimpleItemSelectedColor(int i5) {
        this.f18044k = i5;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f18045l = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItems(int i5) {
        setSimpleItems(getResources().getStringArray(i5));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (g()) {
            this.f18038e.h();
        } else {
            super.showDropDown();
        }
    }

    public w(Context context, AttributeSet attributeSet, int i5) {
        super(P4.a.c(context, attributeSet, i5, 0), attributeSet, i5);
        this.f18040g = new Rect();
        Context context2 = getContext();
        TypedArray i6 = com.google.android.material.internal.s.i(context2, attributeSet, w4.j.f23715f2, i5, w4.i.f23510c, new int[0]);
        if (i6.hasValue(w4.j.f23721g2) && i6.getInt(w4.j.f23721g2, 0) == 0) {
            setKeyListener(null);
        }
        this.f18041h = i6.getResourceId(w4.j.f23739j2, w4.g.f23457j);
        this.f18042i = i6.getDimensionPixelOffset(w4.j.f23727h2, AbstractC2445c.f23356U);
        if (i6.hasValue(w4.j.f23733i2)) {
            this.f18043j = ColorStateList.valueOf(i6.getColor(w4.j.f23733i2, 0));
        }
        this.f18044k = i6.getColor(w4.j.f23745k2, 0);
        this.f18045l = J4.c.a(context2, i6, w4.j.f23751l2);
        this.f18039f = (AccessibilityManager) context2.getSystemService("accessibility");
        androidx.appcompat.widget.J j5 = new androidx.appcompat.widget.J(context2);
        this.f18038e = j5;
        j5.J(true);
        j5.D(this);
        j5.I(2);
        j5.p(getAdapter());
        j5.L(new a());
        if (i6.hasValue(w4.j.f23757m2)) {
            setSimpleItems(i6.getResourceId(w4.j.f23757m2, 0));
        }
        i6.recycle();
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new b(getContext(), this.f18041h, strArr));
    }
}
