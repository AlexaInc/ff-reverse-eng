package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class b extends c {
    b() {
    }

    @Override // com.google.android.material.tabs.c
    void d(TabLayout tabLayout, View view, View view2, float f5, Drawable drawable) {
        if (f5 >= 0.5f) {
            view = view2;
        }
        RectF a5 = c.a(tabLayout, view);
        float b5 = f5 < 0.5f ? AbstractC2500a.b(1.0f, 0.0f, 0.0f, 0.5f, f5) : AbstractC2500a.b(0.0f, 1.0f, 0.5f, 1.0f, f5);
        drawable.setBounds((int) a5.left, drawable.getBounds().top, (int) a5.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (b5 * 255.0f));
    }
}
