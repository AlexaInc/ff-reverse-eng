package com.google.android.gms.tasks;

import v4.AbstractC2427a;
import v4.InterfaceC2429c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class h extends AbstractC2427a {

    /* renamed from: a, reason: collision with root package name */
    private final C f16814a = new C();

    h() {
    }

    @Override // v4.AbstractC2427a
    public final boolean a() {
        return this.f16814a.isComplete();
    }

    @Override // v4.AbstractC2427a
    public final AbstractC2427a b(InterfaceC2429c interfaceC2429c) {
        this.f16814a.addOnSuccessListener(AbstractC1428b.f16802a, new C1430d(this, interfaceC2429c));
        return this;
    }

    public final void c() {
        this.f16814a.e(null);
    }
}
