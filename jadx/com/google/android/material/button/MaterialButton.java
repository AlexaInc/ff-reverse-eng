package com.google.android.material.button;

import M4.h;
import M4.k;
import M4.n;
import W.X;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.b;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.customview.view.AbsSavedState;
import java.util.Iterator;
import java.util.LinkedHashSet;
import o.AbstractC2242a;
import w4.AbstractC2443a;
import w4.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MaterialButton extends AppCompatButton implements n, Checkable {

    /* renamed from: X0, reason: collision with root package name */
    private static final int[] f17094X0 = {R.attr.state_checkable};

    /* renamed from: Y0, reason: collision with root package name */
    private static final int[] f17095Y0 = {R.attr.state_checked};

    /* renamed from: Z0, reason: collision with root package name */
    private static final int f17096Z0 = i.f23518k;

    /* renamed from: W0, reason: collision with root package name */
    private int f17097W0;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.material.button.a f17098d;

    /* renamed from: e, reason: collision with root package name */
    private final LinkedHashSet f17099e;

    /* renamed from: f, reason: collision with root package name */
    private a f17100f;

    /* renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f17101g;

    /* renamed from: h, reason: collision with root package name */
    private ColorStateList f17102h;

    /* renamed from: i, reason: collision with root package name */
    private Drawable f17103i;

    /* renamed from: j, reason: collision with root package name */
    private String f17104j;

    /* renamed from: k, reason: collision with root package name */
    private int f17105k;

    /* renamed from: l, reason: collision with root package name */
    private int f17106l;

    /* renamed from: v, reason: collision with root package name */
    private int f17107v;

    /* renamed from: w, reason: collision with root package name */
    private int f17108w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f17109x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f17110y;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        boolean f17111c;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void l(Parcel parcel) {
            this.f17111c = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f17111c ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            l(parcel);
        }
    }

    interface a {
        void a(MaterialButton materialButton, boolean z5);
    }

    public MaterialButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23322s);
    }

    private boolean b() {
        int i5 = this.f17097W0;
        return i5 == 3 || i5 == 4;
    }

    private boolean c() {
        int i5 = this.f17097W0;
        return i5 == 1 || i5 == 2;
    }

    private boolean d() {
        int i5 = this.f17097W0;
        return i5 == 16 || i5 == 32;
    }

    private boolean e() {
        return X.C(this) == 1;
    }

    private boolean f() {
        com.google.android.material.button.a aVar = this.f17098d;
        return (aVar == null || aVar.o()) ? false : true;
    }

    private void g() {
        if (c()) {
            androidx.core.widget.i.i(this, this.f17103i, null, null, null);
        } else if (b()) {
            androidx.core.widget.i.i(this, null, null, this.f17103i, null);
        } else if (d()) {
            androidx.core.widget.i.i(this, null, this.f17103i, null, null);
        }
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f5 = 0.0f;
        for (int i5 = 0; i5 < lineCount; i5++) {
            f5 = Math.max(f5, getLayout().getLineWidth(i5));
        }
        return (int) Math.ceil(f5);
    }

    private void h(boolean z5) {
        Drawable drawable = this.f17103i;
        if (drawable != null) {
            Drawable mutate = N.a.r(drawable).mutate();
            this.f17103i = mutate;
            N.a.o(mutate, this.f17102h);
            PorterDuff.Mode mode = this.f17101g;
            if (mode != null) {
                N.a.p(this.f17103i, mode);
            }
            int i5 = this.f17105k;
            if (i5 == 0) {
                i5 = this.f17103i.getIntrinsicWidth();
            }
            int i6 = this.f17105k;
            if (i6 == 0) {
                i6 = this.f17103i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f17103i;
            int i7 = this.f17106l;
            int i8 = this.f17107v;
            drawable2.setBounds(i7, i8, i5 + i7, i6 + i8);
            this.f17103i.setVisible(true, z5);
        }
        if (z5) {
            g();
            return;
        }
        Drawable[] a5 = androidx.core.widget.i.a(this);
        Drawable drawable3 = a5[0];
        Drawable drawable4 = a5[1];
        Drawable drawable5 = a5[2];
        if ((!c() || drawable3 == this.f17103i) && ((!b() || drawable5 == this.f17103i) && (!d() || drawable4 == this.f17103i))) {
            return;
        }
        g();
    }

    private void i(int i5, int i6) {
        if (this.f17103i == null || getLayout() == null) {
            return;
        }
        if (!c() && !b()) {
            if (d()) {
                this.f17106l = 0;
                if (this.f17097W0 == 16) {
                    this.f17107v = 0;
                    h(false);
                    return;
                }
                int i7 = this.f17105k;
                if (i7 == 0) {
                    i7 = this.f17103i.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i6 - getTextHeight()) - getPaddingTop()) - i7) - this.f17108w) - getPaddingBottom()) / 2);
                if (this.f17107v != max) {
                    this.f17107v = max;
                    h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f17107v = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i8 = this.f17097W0;
        if (i8 == 1 || i8 == 3 || ((i8 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i8 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f17106l = 0;
            h(false);
            return;
        }
        int i9 = this.f17105k;
        if (i9 == 0) {
            i9 = this.f17103i.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i5 - getTextLayoutWidth()) - X.G(this)) - i9) - this.f17108w) - X.H(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (e() != (this.f17097W0 == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f17106l != textLayoutWidth) {
            this.f17106l = textLayoutWidth;
            h(false);
        }
    }

    public boolean a() {
        com.google.android.material.button.a aVar = this.f17098d;
        return aVar != null && aVar.p();
    }

    @NonNull
    String getA11yClassName() {
        if (TextUtils.isEmpty(this.f17104j)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f17104j;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (f()) {
            return this.f17098d.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f17103i;
    }

    public int getIconGravity() {
        return this.f17097W0;
    }

    public int getIconPadding() {
        return this.f17108w;
    }

    public int getIconSize() {
        return this.f17105k;
    }

    public ColorStateList getIconTint() {
        return this.f17102h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f17101g;
    }

    public int getInsetBottom() {
        return this.f17098d.c();
    }

    public int getInsetTop() {
        return this.f17098d.d();
    }

    public ColorStateList getRippleColor() {
        if (f()) {
            return this.f17098d.h();
        }
        return null;
    }

    @NonNull
    public k getShapeAppearanceModel() {
        if (f()) {
            return this.f17098d.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (f()) {
            return this.f17098d.j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (f()) {
            return this.f17098d.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return f() ? this.f17098d.l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return f() ? this.f17098d.m() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f17109x;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f()) {
            h.f(this, this.f17098d.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i5) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i5 + 2);
        if (a()) {
            View.mergeDrawableStates(onCreateDrawableState, f17094X0);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f17095Y0);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        com.google.android.material.button.a aVar;
        super.onLayout(z5, i5, i6, i7, i8);
        if (Build.VERSION.SDK_INT == 21 && (aVar = this.f17098d) != null) {
            aVar.J(i8 - i6, i7 - i5);
        }
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.i());
        setChecked(savedState.f17111c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f17111c = this.f17109x;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        super.onTextChanged(charSequence, i5, i6, i7);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f17098d.q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f17103i != null) {
            if (this.f17103i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    void setA11yClassName(String str) {
        this.f17104j = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i5) {
        if (f()) {
            this.f17098d.s(i5);
        } else {
            super.setBackgroundColor(i5);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!f()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f17098d.t();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i5) {
        setBackgroundDrawable(i5 != 0 ? AbstractC2242a.b(getContext(), i5) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z5) {
        if (f()) {
            this.f17098d.u(z5);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        if (a() && isEnabled() && this.f17109x != z5) {
            this.f17109x = z5;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m(this, this.f17109x);
            }
            if (this.f17110y) {
                return;
            }
            this.f17110y = true;
            Iterator it = this.f17099e.iterator();
            if (it.hasNext()) {
                b.a(it.next());
                throw null;
            }
            this.f17110y = false;
        }
    }

    public void setCornerRadius(int i5) {
        if (f()) {
            this.f17098d.v(i5);
        }
    }

    public void setCornerRadiusResource(int i5) {
        if (f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i5));
        }
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        if (f()) {
            this.f17098d.f().T(f5);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f17103i != drawable) {
            this.f17103i = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i5) {
        if (this.f17097W0 != i5) {
            this.f17097W0 = i5;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i5) {
        if (this.f17108w != i5) {
            this.f17108w = i5;
            setCompoundDrawablePadding(i5);
        }
    }

    public void setIconResource(int i5) {
        setIcon(i5 != 0 ? AbstractC2242a.b(getContext(), i5) : null);
    }

    public void setIconSize(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f17105k != i5) {
            this.f17105k = i5;
            h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f17102h != colorStateList) {
            this.f17102h = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f17101g != mode) {
            this.f17101g = mode;
            h(false);
        }
    }

    public void setIconTintResource(int i5) {
        setIconTint(AbstractC2242a.a(getContext(), i5));
    }

    public void setInsetBottom(int i5) {
        this.f17098d.w(i5);
    }

    public void setInsetTop(int i5) {
        this.f17098d.x(i5);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(a aVar) {
        this.f17100f = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z5) {
        a aVar = this.f17100f;
        if (aVar != null) {
            aVar.a(this, z5);
        }
        super.setPressed(z5);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (f()) {
            this.f17098d.y(colorStateList);
        }
    }

    public void setRippleColorResource(int i5) {
        if (f()) {
            setRippleColor(AbstractC2242a.a(getContext(), i5));
        }
    }

    @Override // M4.n
    public void setShapeAppearanceModel(@NonNull k kVar) {
        if (!f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f17098d.z(kVar);
    }

    void setShouldDrawSurfaceColorStroke(boolean z5) {
        if (f()) {
            this.f17098d.A(z5);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (f()) {
            this.f17098d.B(colorStateList);
        }
    }

    public void setStrokeColorResource(int i5) {
        if (f()) {
            setStrokeColor(AbstractC2242a.a(getContext(), i5));
        }
    }

    public void setStrokeWidth(int i5) {
        if (f()) {
            this.f17098d.C(i5);
        }
    }

    public void setStrokeWidthResource(int i5) {
        if (f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i5));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (f()) {
            this.f17098d.D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (f()) {
            this.f17098d.E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i5) {
        super.setTextAlignment(i5);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z5) {
        this.f17098d.F(z5);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f17109x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaterialButton(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.button.MaterialButton.f17096Z0
            android.content.Context r7 = P4.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            r6.f17099e = r7
            r7 = 0
            r6.f17109x = r7
            r6.f17110y = r7
            android.content.Context r0 = r6.getContext()
            int[] r2 = w4.j.f23763n2
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.s.i(r0, r1, r2, r3, r4, r5)
            int r9 = w4.j.f23530A2
            int r9 = r8.getDimensionPixelSize(r9, r7)
            r6.f17108w = r9
            int r9 = w4.j.f23548D2
            r2 = -1
            int r9 = r8.getInt(r9, r2)
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r9 = com.google.android.material.internal.v.i(r9, r2)
            r6.f17101g = r9
            android.content.Context r9 = r6.getContext()
            int r2 = w4.j.f23542C2
            android.content.res.ColorStateList r9 = J4.c.a(r9, r8, r2)
            r6.f17102h = r9
            android.content.Context r9 = r6.getContext()
            int r2 = w4.j.f23829y2
            android.graphics.drawable.Drawable r9 = J4.c.d(r9, r8, r2)
            r6.f17103i = r9
            int r9 = w4.j.f23835z2
            r2 = 1
            int r9 = r8.getInteger(r9, r2)
            r6.f17097W0 = r9
            int r9 = w4.j.f23536B2
            int r9 = r8.getDimensionPixelSize(r9, r7)
            r6.f17105k = r9
            M4.k$b r9 = M4.k.e(r0, r1, r3, r4)
            M4.k r9 = r9.m()
            com.google.android.material.button.a r0 = new com.google.android.material.button.a
            r0.<init>(r6, r9)
            r6.f17098d = r0
            r0.r(r8)
            r8.recycle()
            int r8 = r6.f17108w
            r6.setCompoundDrawablePadding(r8)
            android.graphics.drawable.Drawable r8 = r6.f17103i
            if (r8 == 0) goto L82
            r7 = 1
        L82:
            r6.h(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
