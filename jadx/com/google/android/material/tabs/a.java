package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class a extends c {
    a() {
    }

    private static float e(float f5) {
        return (float) (1.0d - Math.cos((f5 * 3.141592653589793d) / 2.0d));
    }

    private static float f(float f5) {
        return (float) Math.sin((f5 * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.c
    void d(TabLayout tabLayout, View view, View view2, float f5, Drawable drawable) {
        float f6;
        float e5;
        RectF a5 = c.a(tabLayout, view);
        RectF a6 = c.a(tabLayout, view2);
        if (a5.left < a6.left) {
            f6 = e(f5);
            e5 = f(f5);
        } else {
            f6 = f(f5);
            e5 = e(f5);
        }
        drawable.setBounds(AbstractC2500a.c((int) a5.left, (int) a6.left, f6), drawable.getBounds().top, AbstractC2500a.c((int) a5.right, (int) a6.right, e5), drawable.getBounds().bottom);
    }
}
