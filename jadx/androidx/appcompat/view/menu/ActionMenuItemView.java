package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.H;
import androidx.appcompat.widget.b0;
import s.InterfaceC2355e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements View.OnClickListener, k.a, ActionMenuView.a {

    /* renamed from: a, reason: collision with root package name */
    g f4446a;

    /* renamed from: b, reason: collision with root package name */
    private CharSequence f4447b;

    /* renamed from: c, reason: collision with root package name */
    private Drawable f4448c;

    /* renamed from: d, reason: collision with root package name */
    e.b f4449d;

    /* renamed from: e, reason: collision with root package name */
    private H f4450e;

    /* renamed from: f, reason: collision with root package name */
    b f4451f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4452g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4453h;

    /* renamed from: i, reason: collision with root package name */
    private int f4454i;

    /* renamed from: j, reason: collision with root package name */
    private int f4455j;

    /* renamed from: k, reason: collision with root package name */
    private int f4456k;

    private class a extends H {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.H
        public InterfaceC2355e b() {
            b bVar = ActionMenuItemView.this.f4451f;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.H
        protected boolean c() {
            InterfaceC2355e b5;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            e.b bVar = actionMenuItemView.f4449d;
            return bVar != null && bVar.a(actionMenuItemView.f4446a) && (b5 = b()) != null && b5.a();
        }
    }

    public static abstract class b {
        public abstract InterfaceC2355e a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (i5 < 480) {
            return (i5 >= 640 && i6 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    private void h() {
        boolean z5 = true;
        boolean z6 = !TextUtils.isEmpty(this.f4447b);
        if (this.f4448c != null && (!this.f4446a.B() || (!this.f4452g && !this.f4453h))) {
            z5 = false;
        }
        boolean z7 = z6 & z5;
        setText(z7 ? this.f4447b : null);
        CharSequence contentDescription = this.f4446a.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z7 ? null : this.f4446a.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f4446a.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            b0.a(this, z7 ? null : this.f4446a.getTitle());
        } else {
            b0.a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return f();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return f() && this.f4446a.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean d() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void e(g gVar, int i5) {
        this.f4446a = gVar;
        setIcon(gVar.getIcon());
        setTitle(gVar.i(this));
        setId(gVar.getItemId());
        setVisibility(gVar.isVisible() ? 0 : 8);
        setEnabled(gVar.isEnabled());
        if (gVar.hasSubMenu() && this.f4450e == null) {
            this.f4450e = new a();
        }
    }

    public boolean f() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f4446a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.b bVar = this.f4449d;
        if (bVar != null) {
            bVar.a(this.f4446a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f4452g = g();
        h();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i5, int i6) {
        int i7;
        boolean f5 = f();
        if (f5 && (i7 = this.f4455j) >= 0) {
            super.setPadding(i7, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i5, i6);
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int measuredWidth = getMeasuredWidth();
        int min = mode == Integer.MIN_VALUE ? Math.min(size, this.f4454i) : this.f4454i;
        if (mode != 1073741824 && this.f4454i > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i6);
        }
        if (f5 || this.f4448c == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f4448c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        H h5;
        if (this.f4446a.hasSubMenu() && (h5 = this.f4450e) != null && h5.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z5) {
    }

    public void setChecked(boolean z5) {
    }

    public void setExpandedFormat(boolean z5) {
        if (this.f4453h != z5) {
            this.f4453h = z5;
            g gVar = this.f4446a;
            if (gVar != null) {
                gVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f4448c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i5 = this.f4456k;
            if (intrinsicWidth > i5) {
                intrinsicHeight = (int) (intrinsicHeight * (i5 / intrinsicWidth));
                intrinsicWidth = i5;
            }
            if (intrinsicHeight > i5) {
                intrinsicWidth = (int) (intrinsicWidth * (i5 / intrinsicHeight));
            } else {
                i5 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i5);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(e.b bVar) {
        this.f4449d = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i5, int i6, int i7, int i8) {
        this.f4455j = i5;
        super.setPadding(i5, i6, i7, i8);
    }

    public void setPopupCallback(b bVar) {
        this.f4451f = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f4447b = charSequence;
        h();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        Resources resources = context.getResources();
        this.f4452g = g();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f22320v, i5, 0);
        this.f4454i = obtainStyledAttributes.getDimensionPixelSize(n.j.f22325w, 0);
        obtainStyledAttributes.recycle();
        this.f4456k = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f4455j = -1;
        setSaveEnabled(false);
    }
}
