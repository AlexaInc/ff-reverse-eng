package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class K3 {

    /* renamed from: a, reason: collision with root package name */
    java.lang.Object f18316a;

    /* renamed from: b, reason: collision with root package name */
    com.google.android.gms.internal.play_billing.O3 f18317b;

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.Q3 f18318c = com.google.android.gms.internal.play_billing.Q3.j();

    /* renamed from: d, reason: collision with root package name */
    private boolean f18319d;

    K3() {
    }

    final void a() {
        this.f18316a = null;
        this.f18317b = null;
        this.f18318c.e(null);
    }

    public final boolean b(java.lang.Object obj) {
        this.f18319d = true;
        com.google.android.gms.internal.play_billing.O3 o32 = this.f18317b;
        boolean z9 = o32 != null && o32.c(obj);
        if (z9) {
            this.f18316a = null;
            this.f18317b = null;
            this.f18318c = null;
        }
        return z9;
    }

    protected final void finalize() {
        com.google.android.gms.internal.play_billing.Q3 q32;
        com.google.android.gms.internal.play_billing.O3 o32 = this.f18317b;
        if (o32 != null && !o32.isDone()) {
            o32.d(new com.google.android.gms.internal.play_billing.L3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(java.lang.String.valueOf(this.f18316a))));
        }
        if (this.f18319d || (q32 = this.f18318c) == null) {
            return;
        }
        q32.e(null);
    }
}
