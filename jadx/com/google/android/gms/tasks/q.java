package com.google.android.gms.tasks;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task f16834a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ r f16835b;

    q(r rVar, Task task) {
        this.f16834a = task;
        this.f16835b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnFailureListener onFailureListener;
        OnFailureListener onFailureListener2;
        obj = this.f16835b.f16837b;
        synchronized (obj) {
            try {
                r rVar = this.f16835b;
                onFailureListener = rVar.f16838c;
                if (onFailureListener != null) {
                    onFailureListener2 = rVar.f16838c;
                    onFailureListener2.onFailure((Exception) AbstractC2546k.l(this.f16834a.getException()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
