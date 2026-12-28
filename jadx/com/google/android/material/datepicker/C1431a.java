package com.google.android.material.datepicker;

import W.X;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;

/* renamed from: com.google.android.material.datepicker.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1431a {

    /* renamed from: a, reason: collision with root package name */
    private final Rect f17394a;

    /* renamed from: b, reason: collision with root package name */
    private final ColorStateList f17395b;

    /* renamed from: c, reason: collision with root package name */
    private final ColorStateList f17396c;

    /* renamed from: d, reason: collision with root package name */
    private final ColorStateList f17397d;

    /* renamed from: e, reason: collision with root package name */
    private final int f17398e;

    /* renamed from: f, reason: collision with root package name */
    private final M4.k f17399f;

    private C1431a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i5, M4.k kVar, Rect rect) {
        V.g.d(rect.left);
        V.g.d(rect.top);
        V.g.d(rect.right);
        V.g.d(rect.bottom);
        this.f17394a = rect;
        this.f17395b = colorStateList2;
        this.f17396c = colorStateList;
        this.f17397d = colorStateList3;
        this.f17398e = i5;
        this.f17399f = kVar;
    }

    static C1431a a(Context context, int i5) {
        V.g.b(i5 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i5, w4.j.f23668X2);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(w4.j.f23674Y2, 0), obtainStyledAttributes.getDimensionPixelOffset(w4.j.f23686a3, 0), obtainStyledAttributes.getDimensionPixelOffset(w4.j.f23680Z2, 0), obtainStyledAttributes.getDimensionPixelOffset(w4.j.f23692b3, 0));
        ColorStateList a5 = J4.c.a(context, obtainStyledAttributes, w4.j.f23698c3);
        ColorStateList a6 = J4.c.a(context, obtainStyledAttributes, w4.j.f23728h3);
        ColorStateList a7 = J4.c.a(context, obtainStyledAttributes, w4.j.f23716f3);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(w4.j.f23722g3, 0);
        M4.k m5 = M4.k.b(context, obtainStyledAttributes.getResourceId(w4.j.f23704d3, 0), obtainStyledAttributes.getResourceId(w4.j.f23710e3, 0)).m();
        obtainStyledAttributes.recycle();
        return new C1431a(a5, a6, a7, dimensionPixelSize, m5, rect);
    }

    int b() {
        return this.f17394a.bottom;
    }

    int c() {
        return this.f17394a.top;
    }

    void d(TextView textView) {
        e(textView, null, null);
    }

    void e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        M4.g gVar = new M4.g();
        M4.g gVar2 = new M4.g();
        gVar.setShapeAppearanceModel(this.f17399f);
        gVar2.setShapeAppearanceModel(this.f17399f);
        if (colorStateList == null) {
            colorStateList = this.f17396c;
        }
        gVar.U(colorStateList);
        gVar.Z(this.f17398e, this.f17397d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f17395b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f17395b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f17394a;
        X.s0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
