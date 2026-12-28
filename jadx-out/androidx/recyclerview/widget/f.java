package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class f {

    /* renamed from: b, reason: collision with root package name */
    int f11105b;

    /* renamed from: c, reason: collision with root package name */
    int f11106c;

    /* renamed from: d, reason: collision with root package name */
    int f11107d;

    /* renamed from: e, reason: collision with root package name */
    int f11108e;

    /* renamed from: h, reason: collision with root package name */
    boolean f11111h;

    /* renamed from: i, reason: collision with root package name */
    boolean f11112i;

    /* renamed from: a, reason: collision with root package name */
    boolean f11104a = true;

    /* renamed from: f, reason: collision with root package name */
    int f11109f = 0;

    /* renamed from: g, reason: collision with root package name */
    int f11110g = 0;

    f() {
    }

    boolean a(androidx.recyclerview.widget.RecyclerView.y yVar) {
        int i9 = this.f11106c;
        return i9 >= 0 && i9 < yVar.b();
    }

    android.view.View b(androidx.recyclerview.widget.RecyclerView.u uVar) {
        android.view.View o9 = uVar.o(this.f11106c);
        this.f11106c += this.f11107d;
        return o9;
    }

    public java.lang.String toString() {
        return "LayoutState{mAvailable=" + this.f11105b + ", mCurrentPosition=" + this.f11106c + ", mItemDirection=" + this.f11107d + ", mLayoutDirection=" + this.f11108e + ", mStartLine=" + this.f11109f + ", mEndLine=" + this.f11110g + '}';
    }
}
