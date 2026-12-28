package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import r4.AbstractBinderC2333h;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E4 extends AbstractBinderC2333h {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ AtomicReference f15781g;

    E4(C1301h5 c1301h5, AtomicReference atomicReference) {
        this.f15781g = atomicReference;
    }

    @Override // r4.InterfaceC2334i
    public final void h1(List list) {
        AtomicReference atomicReference = this.f15781g;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
