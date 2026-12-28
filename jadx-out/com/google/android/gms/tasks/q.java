package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class q implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.Task f19917a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.r f19918b;

    q(com.google.android.gms.tasks.r rVar, com.google.android.gms.tasks.Task task) {
        this.f19917a = task;
        this.f19918b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Object obj;
        com.google.android.gms.tasks.OnFailureListener onFailureListener;
        com.google.android.gms.tasks.OnFailureListener onFailureListener2;
        obj = this.f19918b.f19920b;
        synchronized (obj) {
            try {
                com.google.android.gms.tasks.r rVar = this.f19918b;
                onFailureListener = rVar.f19921c;
                if (onFailureListener != null) {
                    onFailureListener2 = rVar.f19921c;
                    onFailureListener2.onFailure((java.lang.Exception) z3.AbstractC3519k.l(this.f19917a.getException()));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
