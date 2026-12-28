package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: com.google.android.gms.internal.play_billing.i0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1167i0 extends AbstractC1162h0 {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f15489a = AtomicReferenceFieldUpdater.newUpdater(C1182l0.class, Thread.class, "a");

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f15490b = AtomicReferenceFieldUpdater.newUpdater(C1182l0.class, C1182l0.class, "b");

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f15491c = AtomicReferenceFieldUpdater.newUpdater(AbstractC1187m0.class, C1182l0.class, "c");

    /* renamed from: d, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f15492d = AtomicReferenceFieldUpdater.newUpdater(AbstractC1187m0.class, C1147e0.class, "b");

    /* renamed from: e, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f15493e = AtomicReferenceFieldUpdater.newUpdater(AbstractC1187m0.class, Object.class, "a");

    /* synthetic */ C1167i0(AbstractC1211r0 abstractC1211r0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final C1147e0 a(AbstractC1187m0 abstractC1187m0, C1147e0 c1147e0) {
        return (C1147e0) f15492d.getAndSet(abstractC1187m0, c1147e0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final C1182l0 b(AbstractC1187m0 abstractC1187m0, C1182l0 c1182l0) {
        return (C1182l0) f15491c.getAndSet(abstractC1187m0, c1182l0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final void c(C1182l0 c1182l0, C1182l0 c1182l02) {
        f15490b.lazySet(c1182l0, c1182l02);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    public final void d(C1182l0 c1182l0, Thread thread) {
        f15489a.lazySet(c1182l0, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final boolean e(AbstractC1187m0 abstractC1187m0, C1147e0 c1147e0, C1147e0 c1147e02) {
        return AbstractC1192n0.a(f15492d, abstractC1187m0, c1147e0, c1147e02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final boolean f(AbstractC1187m0 abstractC1187m0, Object obj, Object obj2) {
        return AbstractC1192n0.a(f15493e, abstractC1187m0, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final boolean g(AbstractC1187m0 abstractC1187m0, C1182l0 c1182l0, C1182l0 c1182l02) {
        return AbstractC1192n0.a(f15491c, abstractC1187m0, c1182l0, c1182l02);
    }
}
