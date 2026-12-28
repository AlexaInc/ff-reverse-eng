package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Y4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f16077a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16078b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16079c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzr f16080d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f16081e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ C1301h5 f16082f;

    Y4(C1301h5 c1301h5, AtomicReference atomicReference, String str, String str2, String str3, zzr zzrVar, boolean z5) {
        this.f16077a = atomicReference;
        this.f16078b = str2;
        this.f16079c = str3;
        this.f16080d = zzrVar;
        this.f16081e = z5;
        this.f16082f = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C1301h5 c1301h5;
        InterfaceC2331f interfaceC2331f;
        AtomicReference atomicReference2 = this.f16077a;
        synchronized (atomicReference2) {
            try {
                try {
                    c1301h5 = this.f16082f;
                    interfaceC2331f = c1301h5.f16331d;
                } catch (RemoteException e5) {
                    this.f16082f.f16617a.b().r().d("(legacy) Failed to get user properties; remote exception", null, this.f16078b, e5);
                    this.f16077a.set(Collections.EMPTY_LIST);
                    atomicReference = this.f16077a;
                }
                if (interfaceC2331f == null) {
                    c1301h5.f16617a.b().r().d("(legacy) Failed to get user properties; not connected to service", null, this.f16078b, this.f16079c);
                    atomicReference2.set(Collections.EMPTY_LIST);
                    atomicReference2.notify();
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    zzr zzrVar = this.f16080d;
                    AbstractC2546k.l(zzrVar);
                    atomicReference2.set(interfaceC2331f.C(this.f16078b, this.f16079c, this.f16081e, zzrVar));
                } else {
                    atomicReference2.set(interfaceC2331f.z0(null, this.f16078b, this.f16079c, this.f16081e));
                }
                c1301h5.T();
                atomicReference = this.f16077a;
                atomicReference.notify();
            } catch (Throwable th) {
                this.f16077a.notify();
                throw th;
            }
        }
    }
}
