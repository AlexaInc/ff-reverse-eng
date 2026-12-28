package com.google.android.material.tabs;

/* loaded from: /home/user/ff_apk/classes.dex */
class b extends com.google.android.material.tabs.c {
    b() {
    }

    @Override // com.google.android.material.tabs.c
    void d(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view, android.view.View view2, float f9, android.graphics.drawable.Drawable drawable) {
        if (f9 >= 0.5f) {
            view = view2;
        }
        android.graphics.RectF a9 = com.google.android.material.tabs.c.a(tabLayout, view);
        float b9 = f9 < 0.5f ? x4.AbstractC3444a.b(1.0f, 0.0f, 0.0f, 0.5f, f9) : x4.AbstractC3444a.b(0.0f, 1.0f, 0.5f, 1.0f, f9);
        drawable.setBounds((int) a9.left, drawable.getBounds().top, (int) a9.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (b9 * 255.0f));
    }
}
