package com.google.android.material.internal;

import W.C0352a;
import W.X;
import X.I;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.I;
import androidx.appcompat.widget.b0;
import n.AbstractC2186a;
import w4.AbstractC2445c;
import w4.AbstractC2446d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class NavigationMenuItemView extends d implements k.a {

    /* renamed from: m1, reason: collision with root package name */
    private static final int[] f17553m1 = {R.attr.state_checked};

    /* renamed from: b1, reason: collision with root package name */
    private int f17554b1;

    /* renamed from: c1, reason: collision with root package name */
    private boolean f17555c1;

    /* renamed from: d1, reason: collision with root package name */
    boolean f17556d1;

    /* renamed from: e1, reason: collision with root package name */
    boolean f17557e1;

    /* renamed from: f1, reason: collision with root package name */
    private final CheckedTextView f17558f1;

    /* renamed from: g1, reason: collision with root package name */
    private FrameLayout f17559g1;

    /* renamed from: h1, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f17560h1;

    /* renamed from: i1, reason: collision with root package name */
    private ColorStateList f17561i1;

    /* renamed from: j1, reason: collision with root package name */
    private boolean f17562j1;

    /* renamed from: k1, reason: collision with root package name */
    private Drawable f17563k1;

    /* renamed from: l1, reason: collision with root package name */
    private final C0352a f17564l1;

    class a extends C0352a {
        a() {
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            super.g(view, i5);
            i5.i0(NavigationMenuItemView.this.f17556d1);
        }
    }

    public NavigationMenuItemView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void B() {
        if (D()) {
            this.f17558f1.setVisibility(8);
            FrameLayout frameLayout = this.f17559g1;
            if (frameLayout != null) {
                I.a aVar = (I.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f17559g1.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f17558f1.setVisibility(0);
        FrameLayout frameLayout2 = this.f17559g1;
        if (frameLayout2 != null) {
            I.a aVar2 = (I.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f17559g1.setLayoutParams(aVar2);
        }
    }

    private StateListDrawable C() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(AbstractC2186a.f21937t, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f17553m1, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean D() {
        return this.f17560h1.getTitle() == null && this.f17560h1.getIcon() == null && this.f17560h1.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f17559g1 == null) {
                this.f17559g1 = (FrameLayout) ((ViewStub) findViewById(w4.e.f23424e)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f17559g1.removeAllViews();
            this.f17559g1.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(androidx.appcompat.view.menu.g gVar, int i5) {
        this.f17560h1 = gVar;
        if (gVar.getItemId() > 0) {
            setId(gVar.getItemId());
        }
        setVisibility(gVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            X.s0(this, C());
        }
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setTitle(gVar.getTitle());
        setIcon(gVar.getIcon());
        setActionView(gVar.getActionView());
        setContentDescription(gVar.getContentDescription());
        b0.a(this, gVar.getTooltipText());
        B();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.g getItemData() {
        return this.f17560h1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i5) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i5 + 1);
        androidx.appcompat.view.menu.g gVar = this.f17560h1;
        if (gVar != null && gVar.isCheckable() && this.f17560h1.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f17553m1);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z5) {
        refreshDrawableState();
        if (this.f17556d1 != z5) {
            this.f17556d1 = z5;
            this.f17564l1.l(this.f17558f1, 2048);
        }
    }

    public void setChecked(boolean z5) {
        refreshDrawableState();
        this.f17558f1.setChecked(z5);
        CheckedTextView checkedTextView = this.f17558f1;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z5 && this.f17557e1) ? 1 : 0);
    }

    public void setHorizontalPadding(int i5) {
        setPadding(i5, getPaddingTop(), i5, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f17562j1) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = N.a.r(drawable).mutate();
                N.a.o(drawable, this.f17561i1);
            }
            int i5 = this.f17554b1;
            drawable.setBounds(0, 0, i5, i5);
        } else if (this.f17555c1) {
            if (this.f17563k1 == null) {
                Drawable e5 = L.h.e(getResources(), AbstractC2446d.f23400j, getContext().getTheme());
                this.f17563k1 = e5;
                if (e5 != null) {
                    int i6 = this.f17554b1;
                    e5.setBounds(0, 0, i6, i6);
                }
            }
            drawable = this.f17563k1;
        }
        androidx.core.widget.i.i(this.f17558f1, drawable, null, null, null);
    }

    public void setIconPadding(int i5) {
        this.f17558f1.setCompoundDrawablePadding(i5);
    }

    public void setIconSize(int i5) {
        this.f17554b1 = i5;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f17561i1 = colorStateList;
        this.f17562j1 = colorStateList != null;
        androidx.appcompat.view.menu.g gVar = this.f17560h1;
        if (gVar != null) {
            setIcon(gVar.getIcon());
        }
    }

    public void setMaxLines(int i5) {
        this.f17558f1.setMaxLines(i5);
    }

    public void setNeedsEmptyIcon(boolean z5) {
        this.f17555c1 = z5;
    }

    public void setTextAppearance(int i5) {
        androidx.core.widget.i.o(this.f17558f1, i5);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f17558f1.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f17558f1.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f17557e1 = true;
        a aVar = new a();
        this.f17564l1 = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(w4.g.f23448a, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(AbstractC2445c.f23366c));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(w4.e.f23425f);
        this.f17558f1 = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        X.o0(checkedTextView, aVar);
    }
}
