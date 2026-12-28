package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.f2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1154f2 implements InterfaceC1184l2 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1134b2 f15482a;

    /* renamed from: b, reason: collision with root package name */
    private final AbstractC1213r2 f15483b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f15484c = false;

    /* renamed from: d, reason: collision with root package name */
    private final AbstractC1232w1 f15485d;

    private C1154f2(AbstractC1213r2 abstractC1213r2, AbstractC1232w1 abstractC1232w1, InterfaceC1134b2 interfaceC1134b2) {
        this.f15483b = abstractC1213r2;
        this.f15485d = abstractC1232w1;
        this.f15482a = interfaceC1134b2;
    }

    static C1154f2 j(AbstractC1213r2 abstractC1213r2, AbstractC1232w1 abstractC1232w1, InterfaceC1134b2 interfaceC1134b2) {
        return new C1154f2(abstractC1213r2, abstractC1232w1, interfaceC1134b2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final boolean a(Object obj) {
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final Object b() {
        InterfaceC1134b2 interfaceC1134b2 = this.f15482a;
        return interfaceC1134b2 instanceof F1 ? ((F1) interfaceC1134b2).r() : interfaceC1134b2.j().e();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final int c(Object obj) {
        int hashCode = ((F1) obj).zzc.hashCode();
        if (!this.f15484c) {
            return hashCode;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final int d(Object obj) {
        int b5 = ((F1) obj).zzc.b();
        if (!this.f15484c) {
            return b5;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final void e(Object obj) {
        this.f15483b.b(obj);
        this.f15485d.a(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final void f(Object obj, Object obj2) {
        AbstractC1194n2.u(this.f15483b, obj, obj2);
        if (this.f15484c) {
            AbstractC1194n2.t(this.f15485d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final boolean g(Object obj, Object obj2) {
        if (!((F1) obj).zzc.equals(((F1) obj2).zzc)) {
            return false;
        }
        if (!this.f15484c) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final void h(Object obj, C2 c22) {
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final void i(Object obj, byte[] bArr, int i5, int i6, Z0 z02) {
        F1 f12 = (F1) obj;
        if (f12.zzc == C1217s2.c()) {
            f12.zzc = C1217s2.f();
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }
}
