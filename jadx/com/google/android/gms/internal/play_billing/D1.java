package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class D1 extends V0 {

    /* renamed from: a, reason: collision with root package name */
    private final F1 f15203a;

    /* renamed from: b, reason: collision with root package name */
    protected F1 f15204b;

    protected D1(F1 f12) {
        this.f15203a = f12;
        if (f12.B()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f15204b = f12.r();
    }

    private static void b(Object obj, Object obj2) {
        C1169i2.a().b(obj.getClass()).f(obj, obj2);
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final D1 clone() {
        D1 d12 = (D1) this.f15203a.i(5, null, null);
        d12.f15204b = e();
        return d12;
    }

    public final D1 f(F1 f12) {
        if (!this.f15203a.equals(f12)) {
            if (!this.f15204b.B()) {
                q();
            }
            b(this.f15204b, f12);
        }
        return this;
    }

    public final F1 g() {
        F1 e5 = e();
        if (e5.n()) {
            return e5;
        }
        throw new C1209q2(e5);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1129a2
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public F1 e() {
        if (!this.f15204b.B()) {
            return this.f15204b;
        }
        this.f15204b.x();
        return this.f15204b;
    }

    protected final void p() {
        if (this.f15204b.B()) {
            return;
        }
        q();
    }

    protected void q() {
        F1 r5 = this.f15203a.r();
        b(r5, this.f15204b);
        this.f15204b = r5;
    }
}
