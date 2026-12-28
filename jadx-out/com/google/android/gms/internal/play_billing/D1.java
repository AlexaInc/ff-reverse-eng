package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class D1 extends com.google.android.gms.internal.play_billing.V0 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.F1 f18286a;

    /* renamed from: b, reason: collision with root package name */
    protected com.google.android.gms.internal.play_billing.F1 f18287b;

    protected D1(com.google.android.gms.internal.play_billing.F1 f12) {
        this.f18286a = f12;
        if (f12.B()) {
            throw new java.lang.IllegalArgumentException("Default instance must be immutable.");
        }
        this.f18287b = f12.r();
    }

    private static void b(java.lang.Object obj, java.lang.Object obj2) {
        com.google.android.gms.internal.play_billing.C1529i2.a().b(obj.getClass()).f(obj, obj2);
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final com.google.android.gms.internal.play_billing.D1 clone() {
        com.google.android.gms.internal.play_billing.D1 d12 = (com.google.android.gms.internal.play_billing.D1) this.f18286a.i(5, null, null);
        d12.f18287b = e();
        return d12;
    }

    public final com.google.android.gms.internal.play_billing.D1 f(com.google.android.gms.internal.play_billing.F1 f12) {
        if (!this.f18286a.equals(f12)) {
            if (!this.f18287b.B()) {
                q();
            }
            b(this.f18287b, f12);
        }
        return this;
    }

    public final com.google.android.gms.internal.play_billing.F1 g() {
        com.google.android.gms.internal.play_billing.F1 e9 = e();
        if (e9.n()) {
            return e9;
        }
        throw new com.google.android.gms.internal.play_billing.C1569q2(e9);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1489a2
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public com.google.android.gms.internal.play_billing.F1 e() {
        if (!this.f18287b.B()) {
            return this.f18287b;
        }
        this.f18287b.x();
        return this.f18287b;
    }

    protected final void p() {
        if (this.f18287b.B()) {
            return;
        }
        q();
    }

    protected void q() {
        com.google.android.gms.internal.play_billing.F1 r9 = this.f18286a.r();
        b(r9, this.f18287b);
        this.f18287b = r9;
    }
}
