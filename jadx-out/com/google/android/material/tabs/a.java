package com.google.android.material.tabs;

/* loaded from: /home/user/ff_apk/classes.dex */
class a extends com.google.android.material.tabs.c {
    a() {
    }

    private static float e(float f9) {
        return (float) (1.0d - java.lang.Math.cos((f9 * 3.141592653589793d) / 2.0d));
    }

    private static float f(float f9) {
        return (float) java.lang.Math.sin((f9 * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.c
    void d(com.google.android.material.tabs.TabLayout tabLayout, android.view.View view, android.view.View view2, float f9, android.graphics.drawable.Drawable drawable) {
        float f10;
        float e9;
        android.graphics.RectF a9 = com.google.android.material.tabs.c.a(tabLayout, view);
        android.graphics.RectF a10 = com.google.android.material.tabs.c.a(tabLayout, view2);
        if (a9.left < a10.left) {
            f10 = e(f9);
            e9 = f(f9);
        } else {
            f10 = f(f9);
            e9 = e(f9);
        }
        drawable.setBounds(x4.AbstractC3444a.c((int) a9.left, (int) a10.left, f10), drawable.getBounds().top, x4.AbstractC3444a.c((int) a9.right, (int) a10.right, e9), drawable.getBounds().bottom);
    }
}
