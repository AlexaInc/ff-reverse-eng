package androidx.appcompat.widget;

import W.C0363f0;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import n.AbstractC2186a;
import n.AbstractC2191f;
import n.AbstractC2192g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActionBarContextView extends AbstractC0445a {

    /* renamed from: W0, reason: collision with root package name */
    private int f4654W0;

    /* renamed from: X0, reason: collision with root package name */
    private int f4655X0;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f4656Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private int f4657Z0;

    /* renamed from: i, reason: collision with root package name */
    private CharSequence f4658i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f4659j;

    /* renamed from: k, reason: collision with root package name */
    private View f4660k;

    /* renamed from: l, reason: collision with root package name */
    private View f4661l;

    /* renamed from: v, reason: collision with root package name */
    private View f4662v;

    /* renamed from: w, reason: collision with root package name */
    private LinearLayout f4663w;

    /* renamed from: x, reason: collision with root package name */
    private TextView f4664x;

    /* renamed from: y, reason: collision with root package name */
    private TextView f4665y;

    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f4666a;

        a(androidx.appcompat.view.b bVar) {
            this.f4666a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f4666a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f4663w == null) {
            LayoutInflater.from(getContext()).inflate(AbstractC2192g.f22053a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f4663w = linearLayout;
            this.f4664x = (TextView) linearLayout.findViewById(AbstractC2191f.f22031e);
            this.f4665y = (TextView) this.f4663w.findViewById(AbstractC2191f.f22030d);
            if (this.f4654W0 != 0) {
                this.f4664x.setTextAppearance(getContext(), this.f4654W0);
            }
            if (this.f4655X0 != 0) {
                this.f4665y.setTextAppearance(getContext(), this.f4655X0);
            }
        }
        this.f4664x.setText(this.f4658i);
        this.f4665y.setText(this.f4659j);
        boolean isEmpty = TextUtils.isEmpty(this.f4658i);
        boolean isEmpty2 = TextUtils.isEmpty(this.f4659j);
        this.f4665y.setVisibility(!isEmpty2 ? 0 : 8);
        this.f4663w.setVisibility((isEmpty && isEmpty2) ? 8 : 0);
        if (this.f4663w.getParent() == null) {
            addView(this.f4663w);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0445a
    public /* bridge */ /* synthetic */ C0363f0 f(int i5, long j5) {
        return super.f(i5, j5);
    }

    public void g() {
        if (this.f4660k == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC0445a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0445a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f4659j;
    }

    public CharSequence getTitle() {
        return this.f4658i;
    }

    public void h(androidx.appcompat.view.b bVar) {
        View view = this.f4660k;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f4657Z0, (ViewGroup) this, false);
            this.f4660k = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f4660k);
        }
        View findViewById = this.f4660k.findViewById(AbstractC2191f.f22035i);
        this.f4661l = findViewById;
        findViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) bVar.e();
        ActionMenuPresenter actionMenuPresenter = this.f5189d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.y();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f5189d = actionMenuPresenter2;
        actionMenuPresenter2.J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eVar.c(this.f5189d, this.f5187b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f5189d.o(this);
        this.f5188c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f5188c, layoutParams);
    }

    public boolean j() {
        return this.f4656Y0;
    }

    public void k() {
        removeAllViews();
        this.f4662v = null;
        this.f5188c = null;
        this.f5189d = null;
        View view = this.f4661l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        ActionMenuPresenter actionMenuPresenter = this.f5189d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f5189d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.B();
            this.f5189d.C();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0445a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        boolean b5 = h0.b(this);
        int paddingRight = b5 ? (i7 - i5) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i8 - i6) - getPaddingTop()) - getPaddingBottom();
        View view = this.f4660k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f4660k.getLayoutParams();
            int i9 = b5 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i10 = b5 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int d5 = AbstractC0445a.d(paddingRight, i9, b5);
            paddingRight = AbstractC0445a.d(d5 + e(this.f4660k, d5, paddingTop, paddingTop2, b5), i10, b5);
        }
        int i11 = paddingRight;
        LinearLayout linearLayout = this.f4663w;
        if (linearLayout != null && this.f4662v == null && linearLayout.getVisibility() != 8) {
            i11 += e(this.f4663w, i11, paddingTop, paddingTop2, b5);
        }
        View view2 = this.f4662v;
        if (view2 != null) {
            e(view2, i11, paddingTop, paddingTop2, b5);
        }
        int paddingLeft = b5 ? getPaddingLeft() : (i7 - i5) - getPaddingRight();
        ActionMenuView actionMenuView = this.f5188c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !b5);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        if (View.MeasureSpec.getMode(i5) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i6) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i5);
        int i7 = this.f5190e;
        if (i7 <= 0) {
            i7 = View.MeasureSpec.getSize(i6);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i8 = i7 - paddingTop;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
        View view = this.f4660k;
        if (view != null) {
            int c5 = c(view, paddingLeft, makeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f4660k.getLayoutParams();
            paddingLeft = c5 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f5188c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f5188c, paddingLeft, makeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f4663w;
        if (linearLayout != null && this.f4662v == null) {
            if (this.f4656Y0) {
                this.f4663w.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f4663w.getMeasuredWidth();
                boolean z5 = measuredWidth <= paddingLeft;
                if (z5) {
                    paddingLeft -= measuredWidth;
                }
                this.f4663w.setVisibility(z5 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, makeMeasureSpec, 0);
            }
        }
        View view2 = this.f4662v;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i9 = layoutParams.width;
            int i10 = i9 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i9 >= 0) {
                paddingLeft = Math.min(i9, paddingLeft);
            }
            int i11 = layoutParams.height;
            int i12 = i11 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i11 >= 0) {
                i8 = Math.min(i11, i8);
            }
            this.f4662v.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i10), View.MeasureSpec.makeMeasureSpec(i8, i12));
        }
        if (this.f5190e > 0) {
            setMeasuredDimension(size, i7);
            return;
        }
        int childCount = getChildCount();
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            int measuredHeight = getChildAt(i14).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i13) {
                i13 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i13);
    }

    @Override // androidx.appcompat.widget.AbstractC0445a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0445a
    public void setContentHeight(int i5) {
        this.f5190e = i5;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f4662v;
        if (view2 != null) {
            removeView(view2);
        }
        this.f4662v = view;
        if (view != null && (linearLayout = this.f4663w) != null) {
            removeView(linearLayout);
            this.f4663w = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f4659j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f4658i = charSequence;
        i();
        W.X.r0(this, charSequence);
    }

    public void setTitleOptional(boolean z5) {
        if (z5 != this.f4656Y0) {
            requestLayout();
        }
        this.f4656Y0 = z5;
    }

    @Override // androidx.appcompat.widget.AbstractC0445a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i5) {
        super.setVisibility(i5);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2186a.f21924g);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        W v5 = W.v(context, attributeSet, n.j.f22335y, i5, 0);
        setBackground(v5.g(n.j.f22340z));
        this.f4654W0 = v5.n(n.j.f22106D, 0);
        this.f4655X0 = v5.n(n.j.f22101C, 0);
        this.f5190e = v5.m(n.j.f22096B, 0);
        this.f4657Z0 = v5.n(n.j.f22091A, AbstractC2192g.f22056d);
        v5.x();
    }
}
