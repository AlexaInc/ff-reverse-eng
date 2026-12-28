package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class o implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.Task f19912a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.p f19913b;

    o(com.google.android.gms.tasks.p pVar, com.google.android.gms.tasks.Task task) {
        this.f19912a = task;
        this.f19913b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Object obj;
        com.google.android.gms.tasks.OnCompleteListener onCompleteListener;
        com.google.android.gms.tasks.OnCompleteListener onCompleteListener2;
        obj = this.f19913b.f19915b;
        synchronized (obj) {
            try {
                com.google.android.gms.tasks.p pVar = this.f19913b;
                onCompleteListener = pVar.f19916c;
                if (onCompleteListener != null) {
                    onCompleteListener2 = pVar.f19916c;
                    onCompleteListener2.onComplete(this.f19912a);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
