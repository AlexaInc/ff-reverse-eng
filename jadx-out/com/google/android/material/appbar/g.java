package com.google.android.material.appbar;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class g extends androidx.coordinatorlayout.widget.CoordinatorLayout.c {

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.material.appbar.h f20012a;

    /* renamed from: b, reason: collision with root package name */
    private int f20013b;

    /* renamed from: c, reason: collision with root package name */
    private int f20014c;

    public g() {
        this.f20013b = 0;
        this.f20014c = 0;
    }

    public int E() {
        com.google.android.material.appbar.h hVar = this.f20012a;
        if (hVar != null) {
            return hVar.b();
        }
        return 0;
    }

    protected void F(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9) {
        coordinatorLayout.I(view, i9);
    }

    public boolean G(int i9) {
        com.google.android.material.appbar.h hVar = this.f20012a;
        if (hVar != null) {
            return hVar.e(i9);
        }
        this.f20013b = i9;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9) {
        F(coordinatorLayout, view, i9);
        if (this.f20012a == null) {
            this.f20012a = new com.google.android.material.appbar.h(view);
        }
        this.f20012a.c();
        this.f20012a.a();
        int i10 = this.f20013b;
        if (i10 != 0) {
            this.f20012a.e(i10);
            this.f20013b = 0;
        }
        int i11 = this.f20014c;
        if (i11 == 0) {
            return true;
        }
        this.f20012a.d(i11);
        this.f20014c = 0;
        return true;
    }

    public g(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20013b = 0;
        this.f20014c = 0;
    }
}
