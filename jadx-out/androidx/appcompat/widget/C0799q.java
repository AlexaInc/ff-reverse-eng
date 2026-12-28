package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0799q extends android.widget.RadioButton implements androidx.core.widget.l, androidx.core.widget.m {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.widget.C0789g f8248a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.widget.AppCompatBackgroundHelper f8249b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.appcompat.widget.AppCompatTextHelper f8250c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.appcompat.widget.AppCompatEmojiTextHelper f8251d;

    public C0799q(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28917D);
    }

    @androidx.annotation.NonNull
    private androidx.appcompat.widget.AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f8251d == null) {
            this.f8251d = new androidx.appcompat.widget.AppCompatEmojiTextHelper(this);
        }
        return this.f8251d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8249b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.b();
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f8250c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8249b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8249b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.d();
        }
        return null;
    }

    @Override // androidx.core.widget.l
    public android.content.res.ColorStateList getSupportButtonTintList() {
        androidx.appcompat.widget.C0789g c0789g = this.f8248a;
        if (c0789g != null) {
            return c0789g.b();
        }
        return null;
    }

    public android.graphics.PorterDuff.Mode getSupportButtonTintMode() {
        androidx.appcompat.widget.C0789g c0789g = this.f8248a;
        if (c0789g != null) {
            return c0789g.c();
        }
        return null;
    }

    public android.content.res.ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f8250c.j();
    }

    public android.graphics.PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f8250c.k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().d(z9);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8249b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8249b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.g(i9);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(android.graphics.drawable.Drawable drawable) {
        super.setButtonDrawable(drawable);
        androidx.appcompat.widget.C0789g c0789g = this.f8248a;
        if (c0789g != null) {
            c0789g.e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2, android.graphics.drawable.Drawable drawable3, android.graphics.drawable.Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f8250c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2, android.graphics.drawable.Drawable drawable3, android.graphics.drawable.Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f8250c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.p();
        }
    }

    public void setEmojiCompatEnabled(boolean z9) {
        getEmojiTextViewHelper().e(z9);
    }

    @Override // android.widget.TextView
    public void setFilters(@androidx.annotation.NonNull android.text.InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList colorStateList) {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8249b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode mode) {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f8249b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.j(mode);
        }
    }

    @Override // androidx.core.widget.l
    public void setSupportButtonTintList(android.content.res.ColorStateList colorStateList) {
        androidx.appcompat.widget.C0789g c0789g = this.f8248a;
        if (c0789g != null) {
            c0789g.f(colorStateList);
        }
    }

    @Override // androidx.core.widget.l
    public void setSupportButtonTintMode(android.graphics.PorterDuff.Mode mode) {
        androidx.appcompat.widget.C0789g c0789g = this.f8248a;
        if (c0789g != null) {
            c0789g.g(mode);
        }
    }

    @Override // androidx.core.widget.m
    public void setSupportCompoundDrawablesTintList(android.content.res.ColorStateList colorStateList) {
        this.f8250c.w(colorStateList);
        this.f8250c.b();
    }

    @Override // androidx.core.widget.m
    public void setSupportCompoundDrawablesTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f8250c.x(mode);
        this.f8250c.b();
    }

    public C0799q(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(androidx.appcompat.widget.T.b(context), attributeSet, i9);
        androidx.appcompat.widget.S.a(this, getContext());
        androidx.appcompat.widget.C0789g c0789g = new androidx.appcompat.widget.C0789g(this);
        this.f8248a = c0789g;
        c0789g.d(attributeSet, i9);
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = new androidx.appcompat.widget.AppCompatBackgroundHelper(this);
        this.f8249b = appCompatBackgroundHelper;
        appCompatBackgroundHelper.e(attributeSet, i9);
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = new androidx.appcompat.widget.AppCompatTextHelper(this);
        this.f8250c = appCompatTextHelper;
        appCompatTextHelper.m(attributeSet, i9);
        getEmojiTextViewHelper().c(attributeSet, i9);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i9) {
        setButtonDrawable(o.AbstractC3024a.b(getContext(), i9));
    }
}
