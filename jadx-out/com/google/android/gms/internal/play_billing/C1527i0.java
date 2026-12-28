package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.i0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1527i0 extends com.google.android.gms.internal.play_billing.AbstractC1522h0 {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18572a = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.C1542l0.class, java.lang.Thread.class, "a");

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18573b = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.C1542l0.class, com.google.android.gms.internal.play_billing.C1542l0.class, "b");

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18574c = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.AbstractC1547m0.class, com.google.android.gms.internal.play_billing.C1542l0.class, "c");

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18575d = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.AbstractC1547m0.class, com.google.android.gms.internal.play_billing.C1507e0.class, "b");

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18576e = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.android.gms.internal.play_billing.AbstractC1547m0.class, java.lang.Object.class, "a");

    /* synthetic */ C1527i0(com.google.android.gms.internal.play_billing.AbstractC1571r0 abstractC1571r0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final com.google.android.gms.internal.play_billing.C1507e0 a(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1507e0 c1507e0) {
        return (com.google.android.gms.internal.play_billing.C1507e0) f18575d.getAndSet(abstractC1547m0, c1507e0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final com.google.android.gms.internal.play_billing.C1542l0 b(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1542l0 c1542l0) {
        return (com.google.android.gms.internal.play_billing.C1542l0) f18574c.getAndSet(abstractC1547m0, c1542l0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final void c(com.google.android.gms.internal.play_billing.C1542l0 c1542l0, com.google.android.gms.internal.play_billing.C1542l0 c1542l02) {
        f18573b.lazySet(c1542l0, c1542l02);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    public final void d(com.google.android.gms.internal.play_billing.C1542l0 c1542l0, java.lang.Thread thread) {
        f18572a.lazySet(c1542l0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final boolean e(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1507e0 c1507e0, com.google.android.gms.internal.play_billing.C1507e0 c1507e02) {
        return com.google.android.gms.internal.play_billing.AbstractC1552n0.a(f18575d, abstractC1547m0, c1507e0, c1507e02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final boolean f(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, java.lang.Object obj, java.lang.Object obj2) {
        return com.google.android.gms.internal.play_billing.AbstractC1552n0.a(f18576e, abstractC1547m0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final boolean g(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1542l0 c1542l0, com.google.android.gms.internal.play_billing.C1542l0 c1542l02) {
        return com.google.android.gms.internal.play_billing.AbstractC1552n0.a(f18574c, abstractC1547m0, c1542l0, c1542l02);
    }
}
