package com.google.android.gms.tasks;

import v4.C2430d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task f16815a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ j f16816b;

    i(j jVar, Task task) {
        this.f16815a = task;
        this.f16816b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C c5;
        C c6;
        C c7;
        Continuation continuation;
        C c8;
        C c9;
        if (this.f16815a.isCanceled()) {
            c9 = this.f16816b.f16819c;
            c9.c();
            return;
        }
        try {
            continuation = this.f16816b.f16818b;
            Object then = continuation.then(this.f16815a);
            c8 = this.f16816b.f16819c;
            c8.b(then);
        } catch (C2430d e5) {
            if (e5.getCause() instanceof Exception) {
                c7 = this.f16816b.f16819c;
                c7.a((Exception) e5.getCause());
            } else {
                c6 = this.f16816b.f16819c;
                c6.a(e5);
            }
        } catch (Exception e6) {
            c5 = this.f16816b.f16819c;
            c5.a(e6);
        }
    }
}
