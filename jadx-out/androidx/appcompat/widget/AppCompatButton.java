package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AppCompatButton extends android.widget.Button implements androidx.core.widget.m {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.widget.AppCompatBackgroundHelper f7705a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.widget.AppCompatTextHelper f7706b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.appcompat.widget.AppCompatEmojiTextHelper f7707c;

    public AppCompatButton(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28939n);
    }

    @androidx.annotation.NonNull
    private androidx.appcompat.widget.AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f7707c == null) {
            this.f7707c = new androidx.appcompat.widget.AppCompatEmojiTextHelper(this);
        }
        return this.f7707c;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7705a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.b();
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (androidx.appcompat.widget.h0.f8221c) {
            return super.getAutoSizeMaxTextSize();
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (androidx.appcompat.widget.h0.f8221c) {
            return super.getAutoSizeMinTextSize();
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (androidx.appcompat.widget.h0.f8221c) {
            return super.getAutoSizeStepGranularity();
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (androidx.appcompat.widget.h0.f8221c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        return appCompatTextHelper != null ? appCompatTextHelper.h() : new int[0];
    }

    @Override // android.widget.TextView
    @android.annotation.SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (androidx.appcompat.widget.h0.f8221c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public android.view.ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.q(super.getCustomSelectionActionModeCallback());
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7705a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7705a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.d();
        }
        return null;
    }

    public android.content.res.ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f7706b.j();
    }

    public android.graphics.PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f7706b.k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(android.widget.Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(android.widget.Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        super.onLayout(z9, i9, i10, i11, i12);
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.o(z9, i9, i10, i11, i12);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
        super.onTextChanged(charSequence, i9, i10, i11);
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper == null || androidx.appcompat.widget.h0.f8221c || !appCompatTextHelper.l()) {
            return;
        }
        this.f7706b.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().d(z9);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i9, int i10, int i11, int i12) {
        if (androidx.appcompat.widget.h0.f8221c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i9, i10, i11, i12);
            return;
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.t(i9, i10, i11, i12);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i9) {
        if (androidx.appcompat.widget.h0.f8221c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i9);
            return;
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.u(iArr, i9);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i9) {
        if (androidx.appcompat.widget.h0.f8221c) {
            super.setAutoSizeTextTypeWithDefaults(i9);
            return;
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.v(i9);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7705a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7705a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.g(i9);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(android.view.ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z9) {
        getEmojiTextViewHelper().e(z9);
    }

    @Override // android.widget.TextView
    public void setFilters(@androidx.annotation.NonNull android.text.InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z9) {
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.s(z9);
        }
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList colorStateList) {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7705a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode mode) {
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = this.f7705a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.j(mode);
        }
    }

    @Override // androidx.core.widget.m
    public void setSupportCompoundDrawablesTintList(android.content.res.ColorStateList colorStateList) {
        this.f7706b.w(colorStateList);
        this.f7706b.b();
    }

    @Override // androidx.core.widget.m
    public void setSupportCompoundDrawablesTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f7706b.x(mode);
        this.f7706b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(android.content.Context context, int i9) {
        super.setTextAppearance(context, i9);
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.q(context, i9);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i9, float f9) {
        if (androidx.appcompat.widget.h0.f8221c) {
            super.setTextSize(i9, f9);
            return;
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = this.f7706b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.A(i9, f9);
        }
    }

    public AppCompatButton(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(androidx.appcompat.widget.T.b(context), attributeSet, i9);
        androidx.appcompat.widget.S.a(this, getContext());
        androidx.appcompat.widget.AppCompatBackgroundHelper appCompatBackgroundHelper = new androidx.appcompat.widget.AppCompatBackgroundHelper(this);
        this.f7705a = appCompatBackgroundHelper;
        appCompatBackgroundHelper.e(attributeSet, i9);
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = new androidx.appcompat.widget.AppCompatTextHelper(this);
        this.f7706b = appCompatTextHelper;
        appCompatTextHelper.m(attributeSet, i9);
        appCompatTextHelper.b();
        getEmojiTextViewHelper().c(attributeSet, i9);
    }
}
