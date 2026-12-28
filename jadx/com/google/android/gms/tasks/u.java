package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import v4.C2430d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class u implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task f16844a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ v f16845b;

    u(v vVar, Task task) {
        this.f16844a = task;
        this.f16845b = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SuccessContinuation successContinuation;
        try {
            successContinuation = this.f16845b.f16847b;
            Task a5 = successContinuation.a(this.f16844a.getResult());
            if (a5 == null) {
                this.f16845b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            v vVar = this.f16845b;
            Executor executor = AbstractC1428b.f16803b;
            a5.addOnSuccessListener(executor, vVar);
            a5.addOnFailureListener(executor, this.f16845b);
            a5.addOnCanceledListener(executor, this.f16845b);
        } catch (CancellationException unused) {
            this.f16845b.onCanceled();
        } catch (C2430d e5) {
            if (e5.getCause() instanceof Exception) {
                this.f16845b.onFailure((Exception) e5.getCause());
            } else {
                this.f16845b.onFailure(e5);
            }
        } catch (Exception e6) {
            this.f16845b.onFailure(e6);
        }
    }
}
