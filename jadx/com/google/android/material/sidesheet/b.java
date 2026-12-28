package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b extends c {

    /* renamed from: a, reason: collision with root package name */
    final SideSheetBehavior f17727a;

    b(SideSheetBehavior sideSheetBehavior) {
        this.f17727a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.c
    int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.c
    float b(int i5) {
        float d5 = d();
        return (d5 - i5) / (d5 - c());
    }

    @Override // com.google.android.material.sidesheet.c
    int c() {
        return Math.max(0, (d() - this.f17727a.Y()) - this.f17727a.d0());
    }

    @Override // com.google.android.material.sidesheet.c
    int d() {
        return this.f17727a.g0();
    }

    @Override // com.google.android.material.sidesheet.c
    int e() {
        return this.f17727a.g0();
    }

    @Override // com.google.android.material.sidesheet.c
    int f() {
        return c();
    }

    @Override // com.google.android.material.sidesheet.c
    int g(View view) {
        return view.getLeft() - this.f17727a.d0();
    }

    @Override // com.google.android.material.sidesheet.c
    public int h(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // com.google.android.material.sidesheet.c
    int i() {
        return 0;
    }

    @Override // com.google.android.material.sidesheet.c
    boolean j(float f5) {
        return f5 < 0.0f;
    }

    @Override // com.google.android.material.sidesheet.c
    boolean k(View view) {
        return view.getLeft() > (d() + c()) / 2;
    }

    @Override // com.google.android.material.sidesheet.c
    boolean l(float f5, float f6) {
        return d.a(f5, f6) && Math.abs(f5) > ((float) this.f17727a.h0());
    }

    @Override // com.google.android.material.sidesheet.c
    boolean m(View view, float f5) {
        return Math.abs(((float) view.getRight()) + (f5 * this.f17727a.b0())) > this.f17727a.c0();
    }

    @Override // com.google.android.material.sidesheet.c
    void n(ViewGroup.MarginLayoutParams marginLayoutParams, int i5, int i6) {
        int g02 = this.f17727a.g0();
        if (i5 <= g02) {
            marginLayoutParams.rightMargin = g02 - i5;
        }
    }
}
