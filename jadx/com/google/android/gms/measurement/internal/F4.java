package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
import r4.AbstractBinderC2336k;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F4 extends AbstractBinderC2336k {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ AtomicReference f15790g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15791h;

    F4(C1301h5 c1301h5, AtomicReference atomicReference) {
        this.f15790g = atomicReference;
        this.f15791h = c1301h5;
    }

    @Override // r4.InterfaceC2337l
    public final void q0(zzpe zzpeVar) {
        AtomicReference atomicReference = this.f15790g;
        synchronized (atomicReference) {
            this.f15791h.f16617a.b().v().b("[sgtm] Got upload batches from service. count", Integer.valueOf(zzpeVar.f16734a.size()));
            atomicReference.set(zzpeVar);
            atomicReference.notifyAll();
        }
    }
}
