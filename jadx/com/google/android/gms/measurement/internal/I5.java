package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class I5 extends D5 {

    /* renamed from: c, reason: collision with root package name */
    private boolean f15840c;

    I5(W5 w5) {
        super(w5);
        this.f15773b.c0();
    }

    protected final void i() {
        if (!k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f15840c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.f15773b.A();
        this.f15840c = true;
    }

    final boolean k() {
        return this.f15840c;
    }

    protected abstract boolean l();
}
