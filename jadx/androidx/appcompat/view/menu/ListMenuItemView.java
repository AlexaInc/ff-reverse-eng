package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.W;
import n.AbstractC2186a;
import n.AbstractC2191f;
import n.AbstractC2192g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ListMenuItemView extends LinearLayout implements AbsListView.SelectionBoundsAdjuster, k.a {

    /* renamed from: W0, reason: collision with root package name */
    private boolean f4461W0;

    /* renamed from: a, reason: collision with root package name */
    private g f4462a;

    /* renamed from: b, reason: collision with root package name */
    private ImageView f4463b;

    /* renamed from: c, reason: collision with root package name */
    private RadioButton f4464c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f4465d;

    /* renamed from: e, reason: collision with root package name */
    private CheckBox f4466e;

    /* renamed from: f, reason: collision with root package name */
    private TextView f4467f;

    /* renamed from: g, reason: collision with root package name */
    private ImageView f4468g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f4469h;

    /* renamed from: i, reason: collision with root package name */
    private LinearLayout f4470i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable f4471j;

    /* renamed from: k, reason: collision with root package name */
    private int f4472k;

    /* renamed from: l, reason: collision with root package name */
    private Context f4473l;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4474v;

    /* renamed from: w, reason: collision with root package name */
    private Drawable f4475w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f4476x;

    /* renamed from: y, reason: collision with root package name */
    private LayoutInflater f4477y;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2186a.f21906A);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i5) {
        LinearLayout linearLayout = this.f4470i;
        if (linearLayout != null) {
            linearLayout.addView(view, i5);
        } else {
            addView(view, i5);
        }
    }

    private void c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(AbstractC2192g.f22060h, (ViewGroup) this, false);
        this.f4466e = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(AbstractC2192g.f22061i, (ViewGroup) this, false);
        this.f4463b = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(AbstractC2192g.f22063k, (ViewGroup) this, false);
        this.f4464c = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f4477y == null) {
            this.f4477y = LayoutInflater.from(getContext());
        }
        return this.f4477y;
    }

    private void setSubMenuArrowVisible(boolean z5) {
        ImageView imageView = this.f4468g;
        if (imageView != null) {
            imageView.setVisibility(z5 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f4469h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f4469h.getLayoutParams();
        rect.top += this.f4469h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(g gVar, int i5) {
        this.f4462a = gVar;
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
    public g getItemData() {
        return this.f4462a;
    }

    public void h(boolean z5, char c5) {
        int i5 = (z5 && this.f4462a.A()) ? 0 : 8;
        if (i5 == 0) {
            this.f4467f.setText(this.f4462a.h());
        }
        if (this.f4467f.getVisibility() != i5) {
            this.f4467f.setVisibility(i5);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f4471j);
        TextView textView = (TextView) findViewById(AbstractC2191f.f22023M);
        this.f4465d = textView;
        int i5 = this.f4472k;
        if (i5 != -1) {
            textView.setTextAppearance(this.f4473l, i5);
        }
        this.f4467f = (TextView) findViewById(AbstractC2191f.f22016F);
        ImageView imageView = (ImageView) findViewById(AbstractC2191f.f22019I);
        this.f4468g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f4475w);
        }
        this.f4469h = (ImageView) findViewById(AbstractC2191f.f22044r);
        this.f4470i = (LinearLayout) findViewById(AbstractC2191f.f22038l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        if (this.f4463b != null && this.f4474v) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f4463b.getLayoutParams();
            int i7 = layoutParams.height;
            if (i7 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i7;
            }
        }
        super.onMeasure(i5, i6);
    }

    public void setCheckable(boolean z5) {
        CompoundButton compoundButton;
        View view;
        if (!z5 && this.f4464c == null && this.f4466e == null) {
            return;
        }
        if (this.f4462a.m()) {
            if (this.f4464c == null) {
                g();
            }
            compoundButton = this.f4464c;
            view = this.f4466e;
        } else {
            if (this.f4466e == null) {
                c();
            }
            compoundButton = this.f4466e;
            view = this.f4464c;
        }
        if (z5) {
            compoundButton.setChecked(this.f4462a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f4466e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f4464c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z5) {
        CompoundButton compoundButton;
        if (this.f4462a.m()) {
            if (this.f4464c == null) {
                g();
            }
            compoundButton = this.f4464c;
        } else {
            if (this.f4466e == null) {
                c();
            }
            compoundButton = this.f4466e;
        }
        compoundButton.setChecked(z5);
    }

    public void setForceShowIcon(boolean z5) {
        this.f4461W0 = z5;
        this.f4474v = z5;
    }

    public void setGroupDividerEnabled(boolean z5) {
        ImageView imageView = this.f4469h;
        if (imageView != null) {
            imageView.setVisibility((this.f4476x || !z5) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z5 = this.f4462a.z() || this.f4461W0;
        if (z5 || this.f4474v) {
            ImageView imageView = this.f4463b;
            if (imageView == null && drawable == null && !this.f4474v) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.f4474v) {
                this.f4463b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f4463b;
            if (!z5) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f4463b.getVisibility() != 0) {
                this.f4463b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f4465d.getVisibility() != 8) {
                this.f4465d.setVisibility(8);
            }
        } else {
            this.f4465d.setText(charSequence);
            if (this.f4465d.getVisibility() != 0) {
                this.f4465d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet);
        W v5 = W.v(getContext(), attributeSet, n.j.f22188T1, i5, 0);
        this.f4471j = v5.g(n.j.f22197V1);
        this.f4472k = v5.n(n.j.f22193U1, -1);
        this.f4474v = v5.a(n.j.f22201W1, false);
        this.f4473l = context;
        this.f4475w = v5.g(n.j.f22205X1);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, AbstractC2186a.f21941x, 0);
        this.f4476x = obtainStyledAttributes.hasValue(0);
        v5.x();
        obtainStyledAttributes.recycle();
    }
}
