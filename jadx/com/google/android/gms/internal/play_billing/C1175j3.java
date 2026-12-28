package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: com.google.android.gms.internal.play_billing.j3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1175j3 extends D0 {

    /* renamed from: a, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f15503a;

    /* renamed from: b, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f15504b;

    /* renamed from: c, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f15505c;

    /* renamed from: d, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f15506d;

    /* renamed from: e, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f15507e;

    C1175j3(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.f15503a = atomicReferenceFieldUpdater;
        this.f15504b = atomicReferenceFieldUpdater2;
        this.f15505c = atomicReferenceFieldUpdater3;
        this.f15506d = atomicReferenceFieldUpdater4;
        this.f15507e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void a(H3 h32, H3 h33) {
        this.f15504b.lazySet(h32, h33);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void b(H3 h32, Thread thread) {
        this.f15503a.lazySet(h32, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean c(J3 j32, C1199o2 c1199o2, C1199o2 c1199o22) {
        return I2.a(this.f15506d, j32, c1199o2, c1199o22);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean d(J3 j32, Object obj, Object obj2) {
        return I2.a(this.f15507e, j32, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean e(J3 j32, H3 h32, H3 h33) {
        return I2.a(this.f15505c, j32, h32, h33);
    }
}
