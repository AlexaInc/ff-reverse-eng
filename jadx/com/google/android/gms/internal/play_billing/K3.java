package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K3 {

    /* renamed from: a, reason: collision with root package name */
    Object f15233a;

    /* renamed from: b, reason: collision with root package name */
    O3 f15234b;

    /* renamed from: c, reason: collision with root package name */
    private Q3 f15235c = Q3.j();

    /* renamed from: d, reason: collision with root package name */
    private boolean f15236d;

    K3() {
    }

    final void a() {
        this.f15233a = null;
        this.f15234b = null;
        this.f15235c.e(null);
    }

    public final boolean b(Object obj) {
        this.f15236d = true;
        O3 o32 = this.f15234b;
        boolean z5 = o32 != null && o32.c(obj);
        if (z5) {
            this.f15233a = null;
            this.f15234b = null;
            this.f15235c = null;
        }
        return z5;
    }

    protected final void finalize() {
        Q3 q32;
        O3 o32 = this.f15234b;
        if (o32 != null && !o32.isDone()) {
            o32.d(new L3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f15233a))));
        }
        if (this.f15236d || (q32 = this.f15235c) == null) {
            return;
        }
        q32.e(null);
    }
}
