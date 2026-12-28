package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class W4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f15988a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15989b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f15990c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzr f15991d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15992e;

    W4(C1301h5 c1301h5, AtomicReference atomicReference, String str, String str2, String str3, zzr zzrVar) {
        this.f15988a = atomicReference;
        this.f15989b = str2;
        this.f15990c = str3;
        this.f15991d = zzrVar;
        this.f15992e = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C1301h5 c1301h5;
        InterfaceC2331f interfaceC2331f;
        AtomicReference atomicReference2 = this.f15988a;
        synchronized (atomicReference2) {
            try {
                try {
                    c1301h5 = this.f15992e;
                    interfaceC2331f = c1301h5.f16331d;
                } catch (RemoteException e5) {
                    this.f15992e.f16617a.b().r().d("(legacy) Failed to get conditional properties; remote exception", null, this.f15989b, e5);
                    this.f15988a.set(Collections.EMPTY_LIST);
                    atomicReference = this.f15988a;
                }
                if (interfaceC2331f == null) {
                    c1301h5.f16617a.b().r().d("(legacy) Failed to get conditional properties; not connected to service", null, this.f15989b, this.f15990c);
                    atomicReference2.set(Collections.EMPTY_LIST);
                    atomicReference2.notify();
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    zzr zzrVar = this.f15991d;
                    AbstractC2546k.l(zzrVar);
                    atomicReference2.set(interfaceC2331f.F1(this.f15989b, this.f15990c, zzrVar));
                } else {
                    atomicReference2.set(interfaceC2331f.c0(null, this.f15989b, this.f15990c));
                }
                c1301h5.T();
                atomicReference = this.f15988a;
                atomicReference.notify();
            } catch (Throwable th) {
                this.f15988a.notify();
                throw th;
            }
        }
    }
}
