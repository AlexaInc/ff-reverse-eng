package com.google.android.gms.tasks;

import java.util.concurrent.Executor;
import v4.C2430d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task f16820a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ l f16821b;

    k(l lVar, Task task) {
        this.f16820a = task;
        this.f16821b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C c5;
        C c6;
        C c7;
        Continuation continuation;
        try {
            continuation = this.f16821b.f16823b;
            Task task = (Task) continuation.then(this.f16820a);
            if (task == null) {
                this.f16821b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            l lVar = this.f16821b;
            Executor executor = AbstractC1428b.f16803b;
            task.addOnSuccessListener(executor, lVar);
            task.addOnFailureListener(executor, this.f16821b);
            task.addOnCanceledListener(executor, this.f16821b);
        } catch (C2430d e5) {
            if (e5.getCause() instanceof Exception) {
                c7 = this.f16821b.f16824c;
                c7.a((Exception) e5.getCause());
            } else {
                c6 = this.f16821b.f16824c;
                c6.a(e5);
            }
        } catch (Exception e6) {
            c5 = this.f16821b.f16824c;
            c5.a(e6);
        }
    }
}
