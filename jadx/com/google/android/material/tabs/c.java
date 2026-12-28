package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.v;
import com.google.android.material.tabs.TabLayout;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class c {
    c() {
    }

    static RectF a(TabLayout tabLayout, View view) {
        return view == null ? new RectF() : (tabLayout.q() || !(view instanceof TabLayout.h)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : b((TabLayout.h) view, 24);
    }

    static RectF b(TabLayout.h hVar, int i5) {
        int e5 = hVar.e();
        int d5 = hVar.d();
        int c5 = (int) v.c(hVar.getContext(), i5);
        if (e5 < c5) {
            e5 = c5;
        }
        int left = (hVar.getLeft() + hVar.getRight()) / 2;
        int top = (hVar.getTop() + hVar.getBottom()) / 2;
        int i6 = e5 / 2;
        return new RectF(left - i6, top - (d5 / 2), i6 + left, top + (left / 2));
    }

    void c(TabLayout tabLayout, View view, Drawable drawable) {
        RectF a5 = a(tabLayout, view);
        drawable.setBounds((int) a5.left, drawable.getBounds().top, (int) a5.right, drawable.getBounds().bottom);
    }

    void d(TabLayout tabLayout, View view, View view2, float f5, Drawable drawable) {
        RectF a5 = a(tabLayout, view);
        RectF a6 = a(tabLayout, view2);
        drawable.setBounds(AbstractC2500a.c((int) a5.left, (int) a6.left, f5), drawable.getBounds().top, AbstractC2500a.c((int) a5.right, (int) a6.right, f5), drawable.getBounds().bottom);
    }
}
