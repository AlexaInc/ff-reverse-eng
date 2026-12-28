package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class Z1 extends AbstractC1415y1 {

    /* renamed from: b, reason: collision with root package name */
    private boolean f16092b;

    Z1(X2 x22) {
        super(x22);
        this.f16617a.j();
    }

    protected final void i() {
        if (!m()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f16092b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (n()) {
            return;
        }
        this.f16617a.i();
        this.f16092b = true;
    }

    public final void k() {
        if (this.f16092b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.f16617a.i();
        this.f16092b = true;
    }

    protected void l() {
    }

    final boolean m() {
        return this.f16092b;
    }

    protected abstract boolean n();
}
