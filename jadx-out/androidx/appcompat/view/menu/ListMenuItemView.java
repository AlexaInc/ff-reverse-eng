package androidx.appcompat.view.menu;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ListMenuItemView extends android.widget.LinearLayout implements android.widget.AbsListView.SelectionBoundsAdjuster, androidx.appcompat.view.menu.k.a {

    /* renamed from: W0, reason: collision with root package name */
    private boolean f7404W0;

    /* renamed from: a, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f7405a;

    /* renamed from: b, reason: collision with root package name */
    private android.widget.ImageView f7406b;

    /* renamed from: c, reason: collision with root package name */
    private android.widget.RadioButton f7407c;

    /* renamed from: d, reason: collision with root package name */
    private android.widget.TextView f7408d;

    /* renamed from: e, reason: collision with root package name */
    private android.widget.CheckBox f7409e;

    /* renamed from: f, reason: collision with root package name */
    private android.widget.TextView f7410f;

    /* renamed from: g, reason: collision with root package name */
    private android.widget.ImageView f7411g;

    /* renamed from: h, reason: collision with root package name */
    private android.widget.ImageView f7412h;

    /* renamed from: i, reason: collision with root package name */
    private android.widget.LinearLayout f7413i;

    /* renamed from: j, reason: collision with root package name */
    private android.graphics.drawable.Drawable f7414j;

    /* renamed from: k, reason: collision with root package name */
    private int f7415k;

    /* renamed from: l, reason: collision with root package name */
    private android.content.Context f7416l;

    /* renamed from: v, reason: collision with root package name */
    private boolean f7417v;

    /* renamed from: w, reason: collision with root package name */
    private android.graphics.drawable.Drawable f7418w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f7419x;

    /* renamed from: y, reason: collision with root package name */
    private android.view.LayoutInflater f7420y;

    public ListMenuItemView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28914A);
    }

    private void a(android.view.View view) {
        b(view, -1);
    }

    private void b(android.view.View view, int i9) {
        android.widget.LinearLayout linearLayout = this.f7413i;
        if (linearLayout != null) {
            linearLayout.addView(view, i9);
        } else {
            addView(view, i9);
        }
    }

    private void c() {
        android.widget.CheckBox checkBox = (android.widget.CheckBox) getInflater().inflate(n.AbstractC2966g.f29068h, (android.view.ViewGroup) this, false);
        this.f7409e = checkBox;
        a(checkBox);
    }

    private void f() {
        android.widget.ImageView imageView = (android.widget.ImageView) getInflater().inflate(n.AbstractC2966g.f29069i, (android.view.ViewGroup) this, false);
        this.f7406b = imageView;
        b(imageView, 0);
    }

    private void g() {
        android.widget.RadioButton radioButton = (android.widget.RadioButton) getInflater().inflate(n.AbstractC2966g.f29071k, (android.view.ViewGroup) this, false);
        this.f7407c = radioButton;
        a(radioButton);
    }

    private android.view.LayoutInflater getInflater() {
        if (this.f7420y == null) {
            this.f7420y = android.view.LayoutInflater.from(getContext());
        }
        return this.f7420y;
    }

    private void setSubMenuArrowVisible(boolean z9) {
        android.widget.ImageView imageView = this.f7411g;
        if (imageView != null) {
            imageView.setVisibility(z9 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(android.graphics.Rect rect) {
        android.widget.ImageView imageView = this.f7412h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        android.widget.LinearLayout.LayoutParams layoutParams = (android.widget.LinearLayout.LayoutParams) this.f7412h.getLayoutParams();
        rect.top += this.f7412h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(androidx.appcompat.view.menu.g gVar, int i9) {
        this.f7405a = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.g getItemData() {
        return this.f7405a;
    }

    public void h(boolean z9, char c9) {
        int i9 = (z9 && this.f7405a.A()) ? 0 : 8;
        if (i9 == 0) {
            this.f7410f.setText(this.f7405a.h());
        }
        if (this.f7410f.getVisibility() != i9) {
            this.f7410f.setVisibility(i9);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f7414j);
        android.widget.TextView textView = (android.widget.TextView) findViewById(n.AbstractC2965f.f29031M);
        this.f7408d = textView;
        int i9 = this.f7415k;
        if (i9 != -1) {
            textView.setTextAppearance(this.f7416l, i9);
        }
        this.f7410f = (android.widget.TextView) findViewById(n.AbstractC2965f.f29024F);
        android.widget.ImageView imageView = (android.widget.ImageView) findViewById(n.AbstractC2965f.f29027I);
        this.f7411g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f7418w);
        }
        this.f7412h = (android.widget.ImageView) findViewById(n.AbstractC2965f.f29052r);
        this.f7413i = (android.widget.LinearLayout) findViewById(n.AbstractC2965f.f29046l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i9, int i10) {
        if (this.f7406b != null && this.f7417v) {
            android.view.ViewGroup.LayoutParams layoutParams = getLayoutParams();
            android.widget.LinearLayout.LayoutParams layoutParams2 = (android.widget.LinearLayout.LayoutParams) this.f7406b.getLayoutParams();
            int i11 = layoutParams.height;
            if (i11 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i11;
            }
        }
        super.onMeasure(i9, i10);
    }

    public void setCheckable(boolean z9) {
        android.widget.CompoundButton compoundButton;
        android.view.View view;
        if (!z9 && this.f7407c == null && this.f7409e == null) {
            return;
        }
        if (this.f7405a.m()) {
            if (this.f7407c == null) {
                g();
            }
            compoundButton = this.f7407c;
            view = this.f7409e;
        } else {
            if (this.f7409e == null) {
                c();
            }
            compoundButton = this.f7409e;
            view = this.f7407c;
        }
        if (z9) {
            compoundButton.setChecked(this.f7405a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        android.widget.CheckBox checkBox = this.f7409e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        android.widget.RadioButton radioButton = this.f7407c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z9) {
        android.widget.CompoundButton compoundButton;
        if (this.f7405a.m()) {
            if (this.f7407c == null) {
                g();
            }
            compoundButton = this.f7407c;
        } else {
            if (this.f7409e == null) {
                c();
            }
            compoundButton = this.f7409e;
        }
        compoundButton.setChecked(z9);
    }

    public void setForceShowIcon(boolean z9) {
        this.f7404W0 = z9;
        this.f7417v = z9;
    }

    public void setGroupDividerEnabled(boolean z9) {
        android.widget.ImageView imageView = this.f7412h;
        if (imageView != null) {
            imageView.setVisibility((this.f7419x || !z9) ? 8 : 0);
        }
    }

    public void setIcon(android.graphics.drawable.Drawable drawable) {
        boolean z9 = this.f7405a.z() || this.f7404W0;
        if (z9 || this.f7417v) {
            android.widget.ImageView imageView = this.f7406b;
            if (imageView == null && drawable == null && !this.f7417v) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f7417v) {
                this.f7406b.setVisibility(8);
                return;
            }
            android.widget.ImageView imageView2 = this.f7406b;
            if (!z9) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f7406b.getVisibility() != 0) {
                this.f7406b.setVisibility(0);
            }
        }
    }

    public void setTitle(java.lang.CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f7408d.getVisibility() != 8) {
                this.f7408d.setVisibility(8);
            }
        } else {
            this.f7408d.setText(charSequence);
            if (this.f7408d.getVisibility() != 0) {
                this.f7408d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet);
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(getContext(), attributeSet, n.j.f29196T1, i9, 0);
        this.f7414j = v9.g(n.j.f29205V1);
        this.f7415k = v9.n(n.j.f29201U1, -1);
        this.f7417v = v9.a(n.j.f29209W1, false);
        this.f7416l = context;
        this.f7418w = v9.g(n.j.f29213X1);
        android.content.res.TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, n.AbstractC2960a.f28949x, 0);
        this.f7419x = obtainStyledAttributes.hasValue(0);
        v9.x();
        obtainStyledAttributes.recycle();
    }
}
