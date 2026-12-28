package com.google.android.material.appbar;

/* loaded from: /home/user/ff_apk/classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private final android.view.View f20015a;

    /* renamed from: b, reason: collision with root package name */
    private int f20016b;

    /* renamed from: c, reason: collision with root package name */
    private int f20017c;

    /* renamed from: d, reason: collision with root package name */
    private int f20018d;

    /* renamed from: e, reason: collision with root package name */
    private int f20019e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f20020f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f20021g = true;

    public h(android.view.View view) {
        this.f20015a = view;
    }

    void a() {
        android.view.View view = this.f20015a;
        W.X.Z(view, this.f20018d - (view.getTop() - this.f20016b));
        android.view.View view2 = this.f20015a;
        W.X.Y(view2, this.f20019e - (view2.getLeft() - this.f20017c));
    }

    public int b() {
        return this.f20018d;
    }

    void c() {
        this.f20016b = this.f20015a.getTop();
        this.f20017c = this.f20015a.getLeft();
    }

    public boolean d(int i9) {
        if (!this.f20021g || this.f20019e == i9) {
            return false;
        }
        this.f20019e = i9;
        a();
        return true;
    }

    public boolean e(int i9) {
        if (!this.f20020f || this.f20018d == i9) {
            return false;
        }
        this.f20018d = i9;
        a();
        return true;
    }
}
