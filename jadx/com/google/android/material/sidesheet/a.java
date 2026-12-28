package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    final SideSheetBehavior f17726a;

    a(SideSheetBehavior sideSheetBehavior) {
        this.f17726a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.c
    int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.c
    float b(int i5) {
        float d5 = d();
        return (i5 - d5) / (c() - d5);
    }

    @Override // com.google.android.material.sidesheet.c
    int c() {
        return Math.max(0, this.f17726a.f0() + this.f17726a.d0());
    }

    @Override // com.google.android.material.sidesheet.c
    int d() {
        return (-this.f17726a.Y()) - this.f17726a.d0();
    }

    @Override // com.google.android.material.sidesheet.c
    int e() {
        return this.f17726a.d0();
    }

    @Override // com.google.android.material.sidesheet.c
    int f() {
        return -this.f17726a.Y();
    }

    @Override // com.google.android.material.sidesheet.c
    int g(View view) {
        return view.getRight() + this.f17726a.d0();
    }

    @Override // com.google.android.material.sidesheet.c
    public int h(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.google.android.material.sidesheet.c
    int i() {
        return 1;
    }

    @Override // com.google.android.material.sidesheet.c
    boolean j(float f5) {
        return f5 > 0.0f;
    }

    @Override // com.google.android.material.sidesheet.c
    boolean k(View view) {
        return view.getRight() < (c() - d()) / 2;
    }

    @Override // com.google.android.material.sidesheet.c
    boolean l(float f5, float f6) {
        return d.a(f5, f6) && Math.abs(f5) > ((float) this.f17726a.h0());
    }

    @Override // com.google.android.material.sidesheet.c
    boolean m(View view, float f5) {
        return Math.abs(((float) view.getLeft()) + (f5 * this.f17726a.b0())) > this.f17726a.c0();
    }

    @Override // com.google.android.material.sidesheet.c
    void n(ViewGroup.MarginLayoutParams marginLayoutParams, int i5, int i6) {
        if (i5 <= this.f17726a.g0()) {
            marginLayoutParams.leftMargin = i6;
        }
    }
}
