package com.google.android.material.appbar;

import W.X;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private final View f16932a;

    /* renamed from: b, reason: collision with root package name */
    private int f16933b;

    /* renamed from: c, reason: collision with root package name */
    private int f16934c;

    /* renamed from: d, reason: collision with root package name */
    private int f16935d;

    /* renamed from: e, reason: collision with root package name */
    private int f16936e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f16937f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f16938g = true;

    public h(View view) {
        this.f16932a = view;
    }

    void a() {
        View view = this.f16932a;
        X.Z(view, this.f16935d - (view.getTop() - this.f16933b));
        View view2 = this.f16932a;
        X.Y(view2, this.f16936e - (view2.getLeft() - this.f16934c));
    }

    public int b() {
        return this.f16935d;
    }

    void c() {
        this.f16933b = this.f16932a.getTop();
        this.f16934c = this.f16932a.getLeft();
    }

    public boolean d(int i5) {
        if (!this.f16938g || this.f16936e == i5) {
            return false;
        }
        this.f16936e = i5;
        a();
        return true;
    }

    public boolean e(int i5) {
        if (!this.f16937f || this.f16935d == i5) {
            return false;
        }
        this.f16935d = i5;
        a();
        return true;
    }
}
