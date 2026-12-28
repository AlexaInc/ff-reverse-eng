package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.j3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1535j3 extends com.google.android.gms.internal.play_billing.D0 {

    /* renamed from: a, reason: collision with root package name */
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18586a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18587b;

    /* renamed from: c, reason: collision with root package name */
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18588c;

    /* renamed from: d, reason: collision with root package name */
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18589d;

    /* renamed from: e, reason: collision with root package name */
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f18590e;

    C1535j3(java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.f18586a = atomicReferenceFieldUpdater;
        this.f18587b = atomicReferenceFieldUpdater2;
        this.f18588c = atomicReferenceFieldUpdater3;
        this.f18589d = atomicReferenceFieldUpdater4;
        this.f18590e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void a(com.google.android.gms.internal.play_billing.H3 h32, com.google.android.gms.internal.play_billing.H3 h33) {
        this.f18587b.lazySet(h32, h33);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void b(com.google.android.gms.internal.play_billing.H3 h32, java.lang.Thread thread) {
        this.f18586a.lazySet(h32, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean c(com.google.android.gms.internal.play_billing.J3 j32, com.google.android.gms.internal.play_billing.C1559o2 c1559o2, com.google.android.gms.internal.play_billing.C1559o2 c1559o22) {
        return com.google.android.gms.internal.play_billing.I2.a(this.f18589d, j32, c1559o2, c1559o22);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean d(com.google.android.gms.internal.play_billing.J3 j32, java.lang.Object obj, java.lang.Object obj2) {
        return com.google.android.gms.internal.play_billing.I2.a(this.f18590e, j32, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean e(com.google.android.gms.internal.play_billing.J3 j32, com.google.android.gms.internal.play_billing.H3 h32, com.google.android.gms.internal.play_billing.H3 h33) {
        return com.google.android.gms.internal.play_billing.I2.a(this.f18588c, j32, h32, h33);
    }
}
