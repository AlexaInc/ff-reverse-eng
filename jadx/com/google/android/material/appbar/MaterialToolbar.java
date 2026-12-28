package com.google.android.material.appbar;

import W.X;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.t;
import w4.AbstractC2443a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: E1, reason: collision with root package name */
    private static final int f16901E1 = w4.i.f23526s;

    /* renamed from: F1, reason: collision with root package name */
    private static final ImageView.ScaleType[] f16902F1 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: A1, reason: collision with root package name */
    private boolean f16903A1;

    /* renamed from: B1, reason: collision with root package name */
    private boolean f16904B1;

    /* renamed from: C1, reason: collision with root package name */
    private ImageView.ScaleType f16905C1;

    /* renamed from: D1, reason: collision with root package name */
    private Boolean f16906D1;

    /* renamed from: z1, reason: collision with root package name */
    private Integer f16907z1;

    public MaterialToolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23303Z);
    }

    private Pair T(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i5 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i5 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i5 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void U(Context context) {
        Drawable background = getBackground();
        ColorStateList valueOf = background == null ? ColorStateList.valueOf(0) : com.google.android.material.drawable.f.f(background);
        if (valueOf != null) {
            M4.g gVar = new M4.g();
            gVar.U(valueOf);
            gVar.K(context);
            gVar.T(X.w(this));
            X.s0(this, gVar);
        }
    }

    private void V(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i5 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i6 = measuredWidth2 + i5;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i5, 0), Math.max(i6 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i5 += max;
            i6 -= max;
            view.measure(View.MeasureSpec.makeMeasureSpec(i6 - i5, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i5, view.getTop(), i6, view.getBottom());
    }

    private void W() {
        if (this.f16903A1 || this.f16904B1) {
            TextView e5 = t.e(this);
            TextView c5 = t.c(this);
            if (e5 == null && c5 == null) {
                return;
            }
            Pair T5 = T(e5, c5);
            if (this.f16903A1 && e5 != null) {
                V(e5, T5);
            }
            if (!this.f16904B1 || c5 == null) {
                return;
            }
            V(c5, T5);
        }
    }

    private Drawable X(Drawable drawable) {
        if (drawable == null || this.f16907z1 == null) {
            return drawable;
        }
        Drawable r5 = N.a.r(drawable.mutate());
        N.a.n(r5, this.f16907z1.intValue());
        return r5;
    }

    private void Y() {
        ImageView b5 = t.b(this);
        if (b5 != null) {
            Boolean bool = this.f16906D1;
            if (bool != null) {
                b5.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f16905C1;
            if (scaleType != null) {
                b5.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f16905C1;
    }

    public Integer getNavigationIconTint() {
        return this.f16907z1;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M4.h.e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        W();
        Y();
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        M4.h.d(this, f5);
    }

    public void setLogoAdjustViewBounds(boolean z5) {
        Boolean bool = this.f16906D1;
        if (bool == null || bool.booleanValue() != z5) {
            this.f16906D1 = Boolean.valueOf(z5);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f16905C1 != scaleType) {
            this.f16905C1 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(X(drawable));
    }

    public void setNavigationIconTint(int i5) {
        this.f16907z1 = Integer.valueOf(i5);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z5) {
        if (this.f16904B1 != z5) {
            this.f16904B1 = z5;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z5) {
        if (this.f16903A1 != z5) {
            this.f16903A1 = z5;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void z(int i5) {
        Menu menu = getMenu();
        boolean z5 = menu instanceof androidx.appcompat.view.menu.e;
        if (z5) {
            ((androidx.appcompat.view.menu.e) menu).e0();
        }
        super.z(i5);
        if (z5) {
            ((androidx.appcompat.view.menu.e) menu).d0();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaterialToolbar(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.appbar.MaterialToolbar.f16901E1
            android.content.Context r7 = P4.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            int[] r2 = w4.j.f23603M3
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.s.i(r0, r1, r2, r3, r4, r5)
            int r9 = w4.j.f23621P3
            boolean r9 = r8.hasValue(r9)
            r1 = -1
            if (r9 == 0) goto L2a
            int r9 = w4.j.f23621P3
            int r9 = r8.getColor(r9, r1)
            r6.setNavigationIconTint(r9)
        L2a:
            int r9 = w4.j.f23633R3
            boolean r9 = r8.getBoolean(r9, r7)
            r6.f16903A1 = r9
            int r9 = w4.j.f23627Q3
            boolean r9 = r8.getBoolean(r9, r7)
            r6.f16904B1 = r9
            int r9 = w4.j.f23615O3
            int r9 = r8.getInt(r9, r1)
            if (r9 < 0) goto L4b
            android.widget.ImageView$ScaleType[] r1 = com.google.android.material.appbar.MaterialToolbar.f16902F1
            int r2 = r1.length
            if (r9 >= r2) goto L4b
            r9 = r1[r9]
            r6.f16905C1 = r9
        L4b:
            int r9 = w4.j.f23609N3
            boolean r9 = r8.hasValue(r9)
            if (r9 == 0) goto L5f
            int r9 = w4.j.f23609N3
            boolean r7 = r8.getBoolean(r9, r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r6.f16906D1 = r7
        L5f:
            r8.recycle()
            r6.U(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.MaterialToolbar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
