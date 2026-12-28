package com.google.android.material.chip;

import J4.d;
import J4.f;
import M4.k;
import M4.n;
import W.X;
import X.I;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.C0448d;
import b0.AbstractC0548a;
import com.google.android.material.chip.a;
import com.google.android.material.internal.s;
import com.google.android.material.internal.v;
import java.util.List;
import w4.AbstractC2443a;
import w4.h;
import w4.i;
import w4.j;
import x4.C2502c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Chip extends C0448d implements a.InterfaceC0188a, n, Checkable {

    /* renamed from: c1, reason: collision with root package name */
    private static final int f17248c1 = i.f23519l;

    /* renamed from: d1, reason: collision with root package name */
    private static final Rect f17249d1 = new Rect();

    /* renamed from: e1, reason: collision with root package name */
    private static final int[] f17250e1 = {R.attr.state_selected};

    /* renamed from: f1, reason: collision with root package name */
    private static final int[] f17251f1 = {R.attr.state_checkable};

    /* renamed from: W0, reason: collision with root package name */
    private CharSequence f17252W0;

    /* renamed from: X0, reason: collision with root package name */
    private final c f17253X0;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f17254Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private final Rect f17255Z0;

    /* renamed from: a1, reason: collision with root package name */
    private final RectF f17256a1;

    /* renamed from: b1, reason: collision with root package name */
    private final f f17257b1;

    /* renamed from: e, reason: collision with root package name */
    private com.google.android.material.chip.a f17258e;

    /* renamed from: f, reason: collision with root package name */
    private InsetDrawable f17259f;

    /* renamed from: g, reason: collision with root package name */
    private RippleDrawable f17260g;

    /* renamed from: h, reason: collision with root package name */
    private View.OnClickListener f17261h;

    /* renamed from: i, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17262i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f17263j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17264k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f17265l;

    /* renamed from: v, reason: collision with root package name */
    private boolean f17266v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f17267w;

    /* renamed from: x, reason: collision with root package name */
    private int f17268x;

    /* renamed from: y, reason: collision with root package name */
    private int f17269y;

    class a extends f {
        a() {
        }

        @Override // J4.f
        public void a(int i5) {
        }

        @Override // J4.f
        public void b(Typeface typeface, boolean z5) {
            Chip chip = Chip.this;
            chip.setText(chip.f17258e.H2() ? Chip.this.f17258e.c1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f17258e != null) {
                Chip.this.f17258e.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    private class c extends AbstractC0548a {
        c(Chip chip) {
            super(chip);
        }

        @Override // b0.AbstractC0548a
        protected int B(float f5, float f6) {
            return (Chip.this.n() && Chip.this.getCloseIconTouchBounds().contains(f5, f6)) ? 1 : 0;
        }

        @Override // b0.AbstractC0548a
        protected void C(List list) {
            list.add(0);
            if (Chip.this.n() && Chip.this.s() && Chip.this.f17261h != null) {
                list.add(1);
            }
        }

        @Override // b0.AbstractC0548a
        protected boolean J(int i5, int i6, Bundle bundle) {
            if (i6 != 16) {
                return false;
            }
            if (i5 == 0) {
                return Chip.this.performClick();
            }
            if (i5 == 1) {
                return Chip.this.t();
            }
            return false;
        }

        @Override // b0.AbstractC0548a
        protected void M(I i5) {
            i5.i0(Chip.this.r());
            i5.l0(Chip.this.isClickable());
            i5.k0(Chip.this.getAccessibilityClassName());
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                i5.G0(text);
            } else {
                i5.o0(text);
            }
        }

        @Override // b0.AbstractC0548a
        protected void N(int i5, I i6) {
            if (i5 != 1) {
                i6.o0("");
                i6.g0(Chip.f17249d1);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                i6.o0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                i6.o0(Chip.this.getContext().getString(h.f23492k, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            i6.g0(Chip.this.getCloseIconTouchBoundsInt());
            i6.b(I.a.f3353i);
            i6.p0(Chip.this.isEnabled());
        }

        @Override // b0.AbstractC0548a
        protected void O(int i5, boolean z5) {
            if (i5 == 1) {
                Chip.this.f17266v = z5;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23308e);
    }

    private void A() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f17258e) == null) {
            return;
        }
        int E02 = (int) (aVar.E0() + this.f17258e.e1() + this.f17258e.l0());
        int J02 = (int) (this.f17258e.J0() + this.f17258e.f1() + this.f17258e.h0());
        if (this.f17259f != null) {
            Rect rect = new Rect();
            this.f17259f.getPadding(rect);
            J02 += rect.left;
            E02 += rect.right;
        }
        X.C0(this, J02, getPaddingTop(), E02, getPaddingBottom());
    }

    private void B() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.n(getContext(), paint, this.f17257b1);
        }
    }

    private void C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    public static /* synthetic */ void b(Chip chip, CompoundButton compoundButton, boolean z5) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f17262i;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.f17256a1.setEmpty();
        if (n() && this.f17261h != null) {
            this.f17258e.T0(this.f17256a1);
        }
        return this.f17256a1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f17255Z0.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f17255Z0;
    }

    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.d1();
        }
        return null;
    }

    private void j(com.google.android.material.chip.a aVar) {
        aVar.k2(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    private int[] k() {
        ?? isEnabled = isEnabled();
        int i5 = isEnabled;
        if (this.f17266v) {
            i5 = isEnabled + 1;
        }
        int i6 = i5;
        if (this.f17265l) {
            i6 = i5 + 1;
        }
        int i7 = i6;
        if (this.f17264k) {
            i7 = i6 + 1;
        }
        int i8 = i7;
        if (isChecked()) {
            i8 = i7 + 1;
        }
        int[] iArr = new int[i8];
        int i9 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i9 = 1;
        }
        if (this.f17266v) {
            iArr[i9] = 16842908;
            i9++;
        }
        if (this.f17265l) {
            iArr[i9] = 16843623;
            i9++;
        }
        if (this.f17264k) {
            iArr[i9] = 16842919;
            i9++;
        }
        if (isChecked()) {
            iArr[i9] = 16842913;
        }
        return iArr;
    }

    private void m() {
        if (getBackgroundDrawable() == this.f17259f && this.f17258e.getCallback() == null) {
            this.f17258e.setCallback(this.f17259f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        com.google.android.material.chip.a aVar = this.f17258e;
        return (aVar == null || aVar.M0() == null) ? false : true;
    }

    private void o(Context context, AttributeSet attributeSet, int i5) {
        TypedArray i6 = s.i(context, attributeSet, j.f23761n0, i5, f17248c1, new int[0]);
        this.f17267w = i6.getBoolean(j.f23648U0, false);
        this.f17269y = (int) Math.ceil(i6.getDimension(j.f23576I0, (float) Math.ceil(v.c(getContext(), 48))));
        i6.recycle();
    }

    private void p() {
        setOutlineProvider(new b());
    }

    private void q(int i5, int i6, int i7, int i8) {
        this.f17259f = new InsetDrawable((Drawable) this.f17258e, i5, i6, i7, i8);
    }

    private void setCloseIconHovered(boolean z5) {
        if (this.f17265l != z5) {
            this.f17265l = z5;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z5) {
        if (this.f17264k != z5) {
            this.f17264k = z5;
            refreshDrawableState();
        }
    }

    private void u() {
        if (this.f17259f != null) {
            this.f17259f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            y();
        }
    }

    private void w(com.google.android.material.chip.a aVar) {
        if (aVar != null) {
            aVar.k2(null);
        }
    }

    private void x() {
        if (n() && s() && this.f17261h != null) {
            X.o0(this, this.f17253X0);
            this.f17254Y0 = true;
        } else {
            X.o0(this, null);
            this.f17254Y0 = false;
        }
    }

    private void y() {
        if (K4.b.f1173a) {
            z();
            return;
        }
        this.f17258e.G2(true);
        X.s0(this, getBackgroundDrawable());
        A();
        m();
    }

    private void z() {
        this.f17260g = new RippleDrawable(K4.b.e(this.f17258e.a1()), getBackgroundDrawable(), null);
        this.f17258e.G2(false);
        X.s0(this, this.f17260g);
        A();
    }

    @Override // com.google.android.material.chip.a.InterfaceC0188a
    public void a() {
        l(this.f17269y);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.f17254Y0 ? super.dispatchHoverEvent(motionEvent) : this.f17253X0.v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f17254Y0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f17253X0.w(keyEvent) || this.f17253X0.A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.C0448d, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f17258e;
        if ((aVar == null || !aVar.k1()) ? false : this.f17258e.g2(k())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f17252W0)) {
            return this.f17252W0;
        }
        if (!r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f17259f;
        return insetDrawable == null ? this.f17258e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.A0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.B0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.C0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return Math.max(0.0f, aVar.D0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f17258e;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.E0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.F0();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.G0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.H0();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.I0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.J0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.K0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.L0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.M0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.N0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.O0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.P0();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.Q0();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.S0();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.W0();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f17254Y0 && (this.f17253X0.A() == 1 || this.f17253X0.x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C2502c getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.X0();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.Y0();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.Z0();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.a1();
        }
        return null;
    }

    @NonNull
    public k getShapeAppearanceModel() {
        return this.f17258e.B();
    }

    public C2502c getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.b1();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.e1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            return aVar.f1();
        }
        return 0.0f;
    }

    public boolean l(int i5) {
        this.f17269y = i5;
        if (!v()) {
            if (this.f17259f != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int max = Math.max(0, i5 - this.f17258e.getIntrinsicHeight());
        int max2 = Math.max(0, i5 - this.f17258e.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            if (this.f17259f != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int i6 = max2 > 0 ? max2 / 2 : 0;
        int i7 = max > 0 ? max / 2 : 0;
        if (this.f17259f != null) {
            Rect rect = new Rect();
            this.f17259f.getPadding(rect);
            if (rect.top == i7 && rect.bottom == i7 && rect.left == i6 && rect.right == i6) {
                y();
                return true;
            }
        }
        if (getMinHeight() != i5) {
            setMinHeight(i5);
        }
        if (getMinWidth() != i5) {
            setMinWidth(i5);
        }
        q(i6, i7, i6, i7);
        y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M4.h.f(this, this.f17258e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i5) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i5 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f17250e1);
        }
        if (r()) {
            View.mergeDrawableStates(onCreateDrawableState, f17251f1);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z5, int i5, Rect rect) {
        super.onFocusChanged(z5, i5, rect);
        if (this.f17254Y0) {
            this.f17253X0.I(z5, i5, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(r());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i5) {
        PointerIcon systemIcon;
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return super.onResolvePointerIcon(motionEvent, i5);
        }
        systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
        return systemIcon;
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i5) {
        super.onRtlPropertiesChanged(i5);
        if (this.f17268x != i5) {
            this.f17268x = i5;
            A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L35
            goto L40
        L21:
            boolean r0 = r5.f17264k
            if (r0 == 0) goto L40
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = 1
            goto L41
        L2c:
            boolean r0 = r5.f17264k
            if (r0 == 0) goto L35
            r5.t()
            r0 = 1
            goto L36
        L35:
            r0 = 0
        L36:
            r5.setCloseIconPressed(r3)
            goto L41
        L3a:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r2)
            goto L2a
        L40:
            r0 = 0
        L41:
            if (r0 != 0) goto L4b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L4a
            goto L4b
        L4a:
            return r3
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean r() {
        com.google.android.material.chip.a aVar = this.f17258e;
        return aVar != null && aVar.j1();
    }

    public boolean s() {
        com.google.android.material.chip.a aVar = this.f17258e;
        return aVar != null && aVar.l1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f17252W0 = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f17260g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i5) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.C0448d, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f17260g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.C0448d, android.view.View
    public void setBackgroundResource(int i5) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.s1(z5);
        }
    }

    public void setCheckableResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.t1(i5);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar == null) {
            this.f17263j = z5;
        } else if (aVar.j1()) {
            super.setChecked(z5);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.u1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z5) {
        setCheckedIconVisible(z5);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i5) {
        setCheckedIconVisible(i5);
    }

    public void setCheckedIconResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.v1(i5);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.w1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.x1(i5);
        }
    }

    public void setCheckedIconVisible(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.y1(i5);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.A1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.B1(i5);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.C1(f5);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.D1(i5);
        }
    }

    public void setChipDrawable(@NonNull com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f17258e;
        if (aVar2 != aVar) {
            w(aVar2);
            this.f17258e = aVar;
            aVar.v2(false);
            j(this.f17258e);
            l(this.f17269y);
        }
    }

    public void setChipEndPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.E1(f5);
        }
    }

    public void setChipEndPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.F1(i5);
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.G1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z5) {
        setChipIconVisible(z5);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i5) {
        setChipIconVisible(i5);
    }

    public void setChipIconResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.H1(i5);
        }
    }

    public void setChipIconSize(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.I1(f5);
        }
    }

    public void setChipIconSizeResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.J1(i5);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.K1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.L1(i5);
        }
    }

    public void setChipIconVisible(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.M1(i5);
        }
    }

    public void setChipMinHeight(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.O1(f5);
        }
    }

    public void setChipMinHeightResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.P1(i5);
        }
    }

    public void setChipStartPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.Q1(f5);
        }
    }

    public void setChipStartPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.R1(i5);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.S1(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.T1(i5);
        }
    }

    public void setChipStrokeWidth(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.U1(f5);
        }
    }

    public void setChipStrokeWidthResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.V1(i5);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i5) {
        setText(getResources().getString(i5));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.X1(drawable);
        }
        x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.Y1(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z5) {
        setCloseIconVisible(z5);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i5) {
        setCloseIconVisible(i5);
    }

    public void setCloseIconEndPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.Z1(f5);
        }
    }

    public void setCloseIconEndPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.a2(i5);
        }
    }

    public void setCloseIconResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.b2(i5);
        }
        x();
    }

    public void setCloseIconSize(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.c2(f5);
        }
    }

    public void setCloseIconSizeResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.d2(i5);
        }
    }

    public void setCloseIconStartPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.e2(f5);
        }
    }

    public void setCloseIconStartPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.f2(i5);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.h2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.i2(i5);
        }
    }

    public void setCloseIconVisible(int i5) {
        setCloseIconVisible(getResources().getBoolean(i5));
    }

    @Override // androidx.appcompat.widget.C0448d, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.C0448d, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        if (i5 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i5, i6, i7, i8);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        if (i5 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i5, i6, i7, i8);
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.T(f5);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f17258e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.l2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z5) {
        this.f17267w = z5;
        l(this.f17269y);
    }

    @Override // android.widget.TextView
    public void setGravity(int i5) {
        if (i5 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i5);
        }
    }

    public void setHideMotionSpec(C2502c c2502c) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.m2(c2502c);
        }
    }

    public void setHideMotionSpecResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.n2(i5);
        }
    }

    public void setIconEndPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.o2(f5);
        }
    }

    public void setIconEndPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.p2(i5);
        }
    }

    public void setIconStartPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.q2(f5);
        }
    }

    public void setIconStartPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.r2(i5);
        }
    }

    public void setInternalOnCheckedChangeListener(com.google.android.material.internal.f fVar) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i5) {
        if (this.f17258e == null) {
            return;
        }
        super.setLayoutDirection(i5);
    }

    @Override // android.widget.TextView
    public void setLines(int i5) {
        if (i5 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i5);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i5) {
        if (i5 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i5);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i5) {
        super.setMaxWidth(i5);
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.s2(i5);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i5) {
        if (i5 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i5);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f17262i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f17261h = onClickListener;
        x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.t2(colorStateList);
        }
        if (this.f17258e.h1()) {
            return;
        }
        z();
    }

    public void setRippleColorResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.u2(i5);
            if (this.f17258e.h1()) {
                return;
            }
            z();
        }
    }

    @Override // M4.n
    public void setShapeAppearanceModel(@NonNull k kVar) {
        this.f17258e.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(C2502c c2502c) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.w2(c2502c);
        }
    }

    public void setShowMotionSpecResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.x2(i5);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z5) {
        if (!z5) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z5);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.H2() ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f17258e;
        if (aVar2 != null) {
            aVar2.y2(charSequence);
        }
    }

    public void setTextAppearance(d dVar) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.z2(dVar);
        }
        B();
    }

    public void setTextAppearanceResource(int i5) {
        setTextAppearance(getContext(), i5);
    }

    public void setTextEndPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.B2(f5);
        }
    }

    public void setTextEndPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.C2(i5);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i5, float f5) {
        super.setTextSize(i5, f5);
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.D2(TypedValue.applyDimension(i5, f5, getResources().getDisplayMetrics()));
        }
        B();
    }

    public void setTextStartPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.E2(f5);
        }
    }

    public void setTextStartPaddingResource(int i5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.F2(i5);
        }
    }

    public boolean t() {
        boolean z5 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f17261h;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z5 = true;
        }
        if (this.f17254Y0) {
            this.f17253X0.U(1, 1);
        }
        return z5;
    }

    public boolean v() {
        return this.f17267w;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Chip(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.chip.Chip.f17248c1
            android.content.Context r7 = P4.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r6.f17255Z0 = r7
            android.graphics.RectF r7 = new android.graphics.RectF
            r7.<init>()
            r6.f17256a1 = r7
            com.google.android.material.chip.Chip$a r7 = new com.google.android.material.chip.Chip$a
            r7.<init>()
            r6.f17257b1 = r7
            android.content.Context r0 = r6.getContext()
            r6.C(r8)
            com.google.android.material.chip.a r7 = com.google.android.material.chip.a.q0(r0, r8, r9, r4)
            r6.o(r0, r8, r9)
            r6.setChipDrawable(r7)
            float r1 = W.X.w(r6)
            r7.T(r1)
            int[] r2 = w4.j.f23761n0
            r1 = 0
            int[] r5 = new int[r1]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.s.i(r0, r1, r2, r3, r4, r5)
            int r9 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            if (r9 >= r1) goto L50
            int r9 = w4.j.f23779q0
            android.content.res.ColorStateList r9 = J4.c.a(r0, r8, r9)
            r6.setTextColor(r9)
        L50:
            int r9 = w4.j.f23678Z0
            boolean r9 = r8.hasValue(r9)
            r8.recycle()
            com.google.android.material.chip.Chip$c r8 = new com.google.android.material.chip.Chip$c
            r8.<init>(r6)
            r6.f17253X0 = r8
            r6.x()
            if (r9 != 0) goto L68
            r6.p()
        L68:
            boolean r8 = r6.f17263j
            r6.setChecked(r8)
            java.lang.CharSequence r8 = r7.c1()
            r6.setText(r8)
            android.text.TextUtils$TruncateAt r7 = r7.W0()
            r6.setEllipsize(r7)
            r6.B()
            com.google.android.material.chip.a r7 = r6.f17258e
            boolean r7 = r7.H2()
            if (r7 != 0) goto L8d
            r7 = 1
            r6.setLines(r7)
            r6.setHorizontallyScrolling(r7)
        L8d:
            r7 = 8388627(0x800013, float:1.175497E-38)
            r6.setGravity(r7)
            r6.A()
            boolean r7 = r6.v()
            if (r7 == 0) goto La1
            int r7 = r6.f17269y
            r6.setMinHeight(r7)
        La1:
            int r7 = W.X.C(r6)
            r6.f17268x = r7
            B4.b r7 = new B4.b
            r7.<init>()
            super.setOnCheckedChangeListener(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setCloseIconVisible(boolean z5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.j2(z5);
        }
        x();
    }

    public void setCheckedIconVisible(boolean z5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.z1(z5);
        }
    }

    public void setChipIconVisible(boolean z5) {
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.N1(z5);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.A2(i5);
        }
        B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i5) {
        super.setTextAppearance(i5);
        com.google.android.material.chip.a aVar = this.f17258e;
        if (aVar != null) {
            aVar.A2(i5);
        }
        B();
    }
}
