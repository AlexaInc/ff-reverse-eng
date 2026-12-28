package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class g extends CoordinatorLayout.c {

    /* renamed from: a, reason: collision with root package name */
    private h f16929a;

    /* renamed from: b, reason: collision with root package name */
    private int f16930b;

    /* renamed from: c, reason: collision with root package name */
    private int f16931c;

    public g() {
        this.f16930b = 0;
        this.f16931c = 0;
    }

    public int E() {
        h hVar = this.f16929a;
        if (hVar != null) {
            return hVar.b();
        }
        return 0;
    }

    protected void F(CoordinatorLayout coordinatorLayout, View view, int i5) {
        coordinatorLayout.I(view, i5);
    }

    public boolean G(int i5) {
        h hVar = this.f16929a;
        if (hVar != null) {
            return hVar.e(i5);
        }
        this.f16930b = i5;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i5) {
        F(coordinatorLayout, view, i5);
        if (this.f16929a == null) {
            this.f16929a = new h(view);
        }
        this.f16929a.c();
        this.f16929a.a();
        int i6 = this.f16930b;
        if (i6 != 0) {
            this.f16929a.e(i6);
            this.f16930b = 0;
        }
        int i7 = this.f16931c;
        if (i7 == 0) {
            return true;
        }
        this.f16929a.d(i7);
        this.f16931c = 0;
        return true;
    }

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16930b = 0;
        this.f16931c = 0;
    }
}
