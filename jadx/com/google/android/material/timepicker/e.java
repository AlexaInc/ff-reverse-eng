package com.google.android.material.timepicker;

import M4.g;
import M4.i;
import W.X;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w4.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class e extends ConstraintLayout {

    /* renamed from: d1, reason: collision with root package name */
    private final Runnable f18118d1;

    /* renamed from: e1, reason: collision with root package name */
    private int f18119e1;

    /* renamed from: f1, reason: collision with root package name */
    private g f18120f1;

    public e(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        LayoutInflater.from(context).inflate(w4.g.f23453f, this);
        X.s0(this, u());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f23747k4, i5, 0);
        this.f18119e1 = obtainStyledAttributes.getDimensionPixelSize(j.f23753l4, 0);
        this.f18118d1 = new Runnable() { // from class: com.google.android.material.timepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                e.this.z();
            }
        };
        obtainStyledAttributes.recycle();
    }

    private void A() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f18118d1);
            handler.post(this.f18118d1);
        }
    }

    private void t(List list, androidx.constraintlayout.widget.e eVar, int i5) {
        Iterator it = list.iterator();
        float f5 = 0.0f;
        while (it.hasNext()) {
            eVar.g(((View) it.next()).getId(), w4.e.f23422c, i5, f5);
            f5 += 360.0f / list.size();
        }
    }

    private Drawable u() {
        g gVar = new g();
        this.f18120f1 = gVar;
        gVar.S(new i(0.5f));
        this.f18120f1.U(ColorStateList.valueOf(-1));
        return this.f18120f1;
    }

    private static boolean y(View view) {
        return "skip".equals(view.getTag());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i5, layoutParams);
        if (view.getId() == -1) {
            view.setId(X.m());
        }
        A();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        z();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        A();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i5) {
        this.f18120f1.U(ColorStateList.valueOf(i5));
    }

    int v(int i5) {
        return i5 == 2 ? Math.round(this.f18119e1 * 0.66f) : this.f18119e1;
    }

    public int w() {
        return this.f18119e1;
    }

    public void x(int i5) {
        this.f18119e1 = i5;
        z();
    }

    protected void z() {
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
        eVar.f(this);
        HashMap hashMap = new HashMap();
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getId() != w4.e.f23422c && !y(childAt)) {
                int i6 = (Integer) childAt.getTag(w4.e.f23430k);
                if (i6 == null) {
                    i6 = 1;
                }
                if (!hashMap.containsKey(i6)) {
                    hashMap.put(i6, new ArrayList());
                }
                ((List) hashMap.get(i6)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            t((List) entry.getValue(), eVar, v(((Integer) entry.getKey()).intValue()));
        }
        eVar.c(this);
    }
}
