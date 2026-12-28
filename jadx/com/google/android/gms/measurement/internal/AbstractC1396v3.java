package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.v3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1396v3 extends AbstractC1389u3 {

    /* renamed from: b, reason: collision with root package name */
    private boolean f16624b;

    AbstractC1396v3(X2 x22) {
        super(x22);
        this.f16617a.j();
    }

    protected void i() {
    }

    protected abstract boolean j();

    protected final void k() {
        if (!n()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void l() {
        if (this.f16624b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (j()) {
            return;
        }
        this.f16617a.i();
        this.f16624b = true;
    }

    public final void m() {
        if (this.f16624b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        i();
        this.f16617a.i();
        this.f16624b = true;
    }

    final boolean n() {
        return this.f16624b;
    }
}
