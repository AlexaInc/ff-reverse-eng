package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class u implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.Task f19927a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.v f19928b;

    u(com.google.android.gms.tasks.v vVar, com.google.android.gms.tasks.Task task) {
        this.f19927a = task;
        this.f19928b = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.tasks.SuccessContinuation successContinuation;
        try {
            successContinuation = this.f19928b.f19930b;
            com.google.android.gms.tasks.Task a9 = successContinuation.a(this.f19927a.getResult());
            if (a9 == null) {
                this.f19928b.onFailure(new java.lang.NullPointerException("Continuation returned null"));
                return;
            }
            com.google.android.gms.tasks.v vVar = this.f19928b;
            java.util.concurrent.Executor executor = com.google.android.gms.tasks.AbstractC1788b.f19886b;
            a9.addOnSuccessListener(executor, vVar);
            a9.addOnFailureListener(executor, this.f19928b);
            a9.addOnCanceledListener(executor, this.f19928b);
        } catch (java.util.concurrent.CancellationException unused) {
            this.f19928b.onCanceled();
        } catch (v4.C3342d e9) {
            if (e9.getCause() instanceof java.lang.Exception) {
                this.f19928b.onFailure((java.lang.Exception) e9.getCause());
            } else {
                this.f19928b.onFailure(e9);
            }
        } catch (java.lang.Exception e10) {
            this.f19928b.onFailure(e10);
        }
    }
}
