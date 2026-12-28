package com.google.android.material.checkbox;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.C0448d;
import androidx.appcompat.widget.W;
import androidx.core.widget.c;
import androidx.vectordrawable.graphics.drawable.b;
import androidx.vectordrawable.graphics.drawable.e;
import com.google.android.material.drawable.f;
import com.google.android.material.internal.v;
import java.util.Iterator;
import java.util.LinkedHashSet;
import n2.P;
import n2.Q;
import o.AbstractC2242a;
import w4.AbstractC2443a;
import w4.h;
import w4.i;
import w4.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MaterialCheckBox extends C0448d {

    /* renamed from: e1, reason: collision with root package name */
    private static final int f17221e1 = i.f23520m;

    /* renamed from: f1, reason: collision with root package name */
    private static final int[] f17222f1 = {AbstractC2443a.f23294Q};

    /* renamed from: g1, reason: collision with root package name */
    private static final int[] f17223g1;

    /* renamed from: h1, reason: collision with root package name */
    private static final int[][] f17224h1;

    /* renamed from: i1, reason: collision with root package name */
    private static final int f17225i1;

    /* renamed from: W0, reason: collision with root package name */
    private PorterDuff.Mode f17226W0;

    /* renamed from: X0, reason: collision with root package name */
    private int f17227X0;

    /* renamed from: Y0, reason: collision with root package name */
    private int[] f17228Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private boolean f17229Z0;

    /* renamed from: a1, reason: collision with root package name */
    private CharSequence f17230a1;

    /* renamed from: b1, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17231b1;

    /* renamed from: c1, reason: collision with root package name */
    private final e f17232c1;

    /* renamed from: d1, reason: collision with root package name */
    private final b f17233d1;

    /* renamed from: e, reason: collision with root package name */
    private final LinkedHashSet f17234e;

    /* renamed from: f, reason: collision with root package name */
    private final LinkedHashSet f17235f;

    /* renamed from: g, reason: collision with root package name */
    private ColorStateList f17236g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f17237h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f17238i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f17239j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f17240k;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f17241l;

    /* renamed from: v, reason: collision with root package name */
    private Drawable f17242v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f17243w;

    /* renamed from: x, reason: collision with root package name */
    ColorStateList f17244x;

    /* renamed from: y, reason: collision with root package name */
    ColorStateList f17245y;

    static class SavedState extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        int f17246a;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i5) {
                return new SavedState[i5];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        private String i() {
            int i5 = this.f17246a;
            return i5 != 1 ? i5 != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + i() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeValue(Integer.valueOf(this.f17246a));
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f17246a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    class a extends b {
        a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f17244x;
            if (colorStateList != null) {
                N.a.o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void c(Drawable drawable) {
            super.c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f17244x;
            if (colorStateList != null) {
                N.a.n(drawable, colorStateList.getColorForState(materialCheckBox.f17228Y0, MaterialCheckBox.this.f17244x.getDefaultColor()));
            }
        }
    }

    static {
        int i5 = AbstractC2443a.f23293P;
        f17223g1 = new int[]{i5};
        f17224h1 = new int[][]{new int[]{R.attr.state_enabled, i5}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f17225i1 = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23307d);
    }

    private boolean c(W w5) {
        return w5.n(j.f23746k3, 0) == f17225i1 && w5.n(j.f23752l3, 0) == 0;
    }

    private void e() {
        this.f17241l = f.c(this.f17241l, this.f17244x, c.c(this));
        this.f17242v = f.c(this.f17242v, this.f17245y, this.f17226W0);
        g();
        h();
        super.setButtonDrawable(f.a(this.f17241l, this.f17242v));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT < 30 || this.f17230a1 != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    private void g() {
        e eVar;
        if (this.f17243w) {
            e eVar2 = this.f17232c1;
            if (eVar2 != null) {
                eVar2.g(this.f17233d1);
                this.f17232c1.c(this.f17233d1);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.f17241l;
                if (!(drawable instanceof AnimatedStateListDrawable) || (eVar = this.f17232c1) == null) {
                    return;
                }
                ((AnimatedStateListDrawable) drawable).addTransition(w4.e.f23421b, w4.e.f23419S, eVar, false);
                ((AnimatedStateListDrawable) this.f17241l).addTransition(w4.e.f23427h, w4.e.f23419S, this.f17232c1, false);
            }
        }
    }

    @NonNull
    private String getButtonStateDescription() {
        int i5 = this.f17227X0;
        return i5 == 1 ? getResources().getString(h.f23489h) : i5 == 0 ? getResources().getString(h.f23491j) : getResources().getString(h.f23490i);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f17236g == null) {
            int[][] iArr = f17224h1;
            int[] iArr2 = new int[iArr.length];
            int d5 = C4.a.d(this, AbstractC2443a.f23309f);
            int d6 = C4.a.d(this, AbstractC2443a.f23311h);
            int d7 = C4.a.d(this, AbstractC2443a.f23315l);
            int d8 = C4.a.d(this, AbstractC2443a.f23312i);
            iArr2[0] = C4.a.k(d7, d6, 1.0f);
            iArr2[1] = C4.a.k(d7, d5, 1.0f);
            iArr2[2] = C4.a.k(d7, d8, 0.54f);
            iArr2[3] = C4.a.k(d7, d8, 0.38f);
            iArr2[4] = C4.a.k(d7, d8, 0.38f);
            this.f17236g = new ColorStateList(iArr, iArr2);
        }
        return this.f17236g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f17244x;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f17241l;
        if (drawable != null && (colorStateList2 = this.f17244x) != null) {
            N.a.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f17242v;
        if (drawable2 == null || (colorStateList = this.f17245y) == null) {
            return;
        }
        N.a.o(drawable2, colorStateList);
    }

    private void i() {
    }

    public boolean d() {
        return this.f17239j;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f17241l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f17242v;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f17245y;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f17226W0;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f17244x;
    }

    public int getCheckedState() {
        return this.f17227X0;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f17240k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f17227X0 == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f17237h && this.f17244x == null && this.f17245y == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i5) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i5 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, f17222f1);
        }
        if (d()) {
            View.mergeDrawableStates(onCreateDrawableState, f17223g1);
        }
        this.f17228Y0 = f.e(onCreateDrawableState);
        i();
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable a5;
        if (!this.f17238i || !TextUtils.isEmpty(getText()) || (a5 = c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - a5.getIntrinsicWidth()) / 2) * (v.h(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = a5.getBounds();
            N.a.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f17240k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.f17246a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f17246a = getCheckedState();
        return savedState;
    }

    @Override // androidx.appcompat.widget.C0448d, android.widget.CompoundButton
    public void setButtonDrawable(int i5) {
        setButtonDrawable(AbstractC2242a.b(getContext(), i5));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f17242v = drawable;
        e();
    }

    public void setButtonIconDrawableResource(int i5) {
        setButtonIconDrawable(AbstractC2242a.b(getContext(), i5));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f17245y == colorStateList) {
            return;
        }
        this.f17245y = colorStateList;
        e();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f17226W0 == mode) {
            return;
        }
        this.f17226W0 = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f17244x == colorStateList) {
            return;
        }
        this.f17244x = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z5) {
        this.f17238i = z5;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        setCheckedState(z5 ? 1 : 0);
    }

    public void setCheckedState(int i5) {
        Object systemService;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f17227X0 != i5) {
            this.f17227X0 = i5;
            super.setChecked(i5 == 1);
            refreshDrawableState();
            f();
            if (this.f17229Z0) {
                return;
            }
            this.f17229Z0 = true;
            LinkedHashSet linkedHashSet = this.f17235f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
            }
            if (this.f17227X0 != 2 && (onCheckedChangeListener = this.f17231b1) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                systemService = getContext().getSystemService((Class<Object>) P.a());
                AutofillManager a5 = Q.a(systemService);
                if (a5 != null) {
                    a5.notifyValueChanged(this);
                }
            }
            this.f17229Z0 = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f17240k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i5) {
        setErrorAccessibilityLabel(i5 != 0 ? getResources().getText(i5) : null);
    }

    public void setErrorShown(boolean z5) {
        if (this.f17239j == z5) {
            return;
        }
        this.f17239j = z5;
        refreshDrawableState();
        Iterator it = this.f17234e.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f17231b1 = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f17230a1 = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f17237h = z5;
        if (z5) {
            c.d(this, getMaterialThemeColorsTintList());
        } else {
            c.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaterialCheckBox(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.checkbox.MaterialCheckBox.f17221e1
            android.content.Context r8 = P4.a.c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.f17234e = r8
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            r7.f17235f = r8
            android.content.Context r8 = r7.getContext()
            int r0 = w4.AbstractC2446d.f23395e
            androidx.vectordrawable.graphics.drawable.e r8 = androidx.vectordrawable.graphics.drawable.e.a(r8, r0)
            r7.f17232c1 = r8
            com.google.android.material.checkbox.MaterialCheckBox$a r8 = new com.google.android.material.checkbox.MaterialCheckBox$a
            r8.<init>()
            r7.f17233d1 = r8
            android.content.Context r0 = r7.getContext()
            android.graphics.drawable.Drawable r8 = androidx.core.widget.c.a(r7)
            r7.f17241l = r8
            android.content.res.ColorStateList r8 = r7.getSuperButtonTintList()
            r7.f17244x = r8
            r8 = 0
            r7.setSupportButtonTintList(r8)
            int[] r2 = w4.j.f23740j3
            r6 = 0
            int[] r5 = new int[r6]
            r1 = r9
            r3 = r10
            androidx.appcompat.widget.W r9 = com.google.android.material.internal.s.j(r0, r1, r2, r3, r4, r5)
            int r10 = w4.j.f23758m3
            android.graphics.drawable.Drawable r10 = r9.g(r10)
            r7.f17242v = r10
            android.graphics.drawable.Drawable r10 = r7.f17241l
            r1 = 1
            if (r10 == 0) goto L7b
            boolean r10 = com.google.android.material.internal.s.g(r0)
            if (r10 == 0) goto L7b
            boolean r10 = r7.c(r9)
            if (r10 == 0) goto L7b
            super.setButtonDrawable(r8)
            int r8 = w4.AbstractC2446d.f23394d
            android.graphics.drawable.Drawable r8 = o.AbstractC2242a.b(r0, r8)
            r7.f17241l = r8
            r7.f17243w = r1
            android.graphics.drawable.Drawable r8 = r7.f17242v
            if (r8 != 0) goto L7b
            int r8 = w4.AbstractC2446d.f23396f
            android.graphics.drawable.Drawable r8 = o.AbstractC2242a.b(r0, r8)
            r7.f17242v = r8
        L7b:
            int r8 = w4.j.f23764n3
            android.content.res.ColorStateList r8 = J4.c.b(r0, r9, r8)
            r7.f17245y = r8
            int r8 = w4.j.f23770o3
            r10 = -1
            int r8 = r9.k(r8, r10)
            android.graphics.PorterDuff$Mode r10 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r8 = com.google.android.material.internal.v.i(r8, r10)
            r7.f17226W0 = r8
            int r8 = w4.j.f23800t3
            boolean r8 = r9.a(r8, r6)
            r7.f17237h = r8
            int r8 = w4.j.f23776p3
            boolean r8 = r9.a(r8, r1)
            r7.f17238i = r8
            int r8 = w4.j.f23794s3
            boolean r8 = r9.a(r8, r6)
            r7.f17239j = r8
            int r8 = w4.j.f23788r3
            java.lang.CharSequence r8 = r9.p(r8)
            r7.f17240k = r8
            int r8 = w4.j.f23782q3
            boolean r8 = r9.s(r8)
            if (r8 == 0) goto Lc3
            int r8 = w4.j.f23782q3
            int r8 = r9.k(r8, r6)
            r7.setCheckedState(r8)
        Lc3:
            r9.x()
            r7.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.checkbox.MaterialCheckBox.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // androidx.appcompat.widget.C0448d, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f17241l = drawable;
        this.f17243w = false;
        e();
    }
}
