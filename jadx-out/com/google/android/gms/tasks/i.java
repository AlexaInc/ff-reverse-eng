package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class i implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.Task f19898a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.j f19899b;

    i(com.google.android.gms.tasks.j jVar, com.google.android.gms.tasks.Task task) {
        this.f19898a = task;
        this.f19899b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.tasks.C c9;
        com.google.android.gms.tasks.C c10;
        com.google.android.gms.tasks.C c11;
        com.google.android.gms.tasks.Continuation continuation;
        com.google.android.gms.tasks.C c12;
        com.google.android.gms.tasks.C c13;
        if (this.f19898a.isCanceled()) {
            c13 = this.f19899b.f19902c;
            c13.c();
            return;
        }
        try {
            continuation = this.f19899b.f19901b;
            java.lang.Object then = continuation.then(this.f19898a);
            c12 = this.f19899b.f19902c;
            c12.b(then);
        } catch (v4.C3342d e9) {
            if (e9.getCause() instanceof java.lang.Exception) {
                c11 = this.f19899b.f19902c;
                c11.a((java.lang.Exception) e9.getCause());
            } else {
                c10 = this.f19899b.f19902c;
                c10.a(e9);
            }
        } catch (java.lang.Exception e10) {
            c9 = this.f19899b.f19902c;
            c9.a(e10);
        }
    }
}
