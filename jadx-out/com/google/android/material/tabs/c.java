package com.google.android.material.tabs;

/* loaded from: /home/user/ff_apk/classes.dex */
class c {
    c() {
    }

    static android.graphics.RectF a(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view) {
        return view == null ? new android.graphics.RectF() : (tabLayout.q() || !(view instanceof com.google.android.material.tabs.TabLayout.h)) ? new android.graphics.RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : b((com.google.android.material.tabs.TabLayout.h) view, 24);
    }

    static android.graphics.RectF b(com.google.android.material.tabs.TabLayout.h hVar, int i9) {
        int e9 = hVar.e();
        int d9 = hVar.d();
        int c9 = (int) com.google.android.material.internal.v.c(hVar.getContext(), i9);
        if (e9 < c9) {
            e9 = c9;
        }
        int left = (hVar.getLeft() + hVar.getRight()) / 2;
        int top = (hVar.getTop() + hVar.getBottom()) / 2;
        int i10 = e9 / 2;
        return new android.graphics.RectF(left - i10, top - (d9 / 2), i10 + left, top + (left / 2));
    }

    void c(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view, android.graphics.drawable.Drawable drawable) {
        android.graphics.RectF a9 = a(tabLayout, view);
        drawable.setBounds((int) a9.left, drawable.getBounds().top, (int) a9.right, drawable.getBounds().bottom);
    }

    void d(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view, android.view.View view2, float f9, android.graphics.drawable.Drawable drawable) {
        android.graphics.RectF a9 = a(tabLayout, view);
        android.graphics.RectF a10 = a(tabLayout, view2);
        drawable.setBounds(x4.AbstractC3444a.c((int) a9.left, (int) a10.left, f9), drawable.getBounds().top, x4.AbstractC3444a.c((int) a9.right, (int) a10.right, f9), drawable.getBounds().bottom);
    }
}
