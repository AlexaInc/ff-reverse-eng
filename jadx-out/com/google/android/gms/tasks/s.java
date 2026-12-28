package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class s implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.Task f19922a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.t f19923b;

    s(com.google.android.gms.tasks.t tVar, com.google.android.gms.tasks.Task task) {
        this.f19922a = task;
        this.f19923b = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Object obj;
        com.google.android.gms.tasks.OnSuccessListener onSuccessListener;
        com.google.android.gms.tasks.OnSuccessListener onSuccessListener2;
        obj = this.f19923b.f19925b;
        synchronized (obj) {
            try {
                com.google.android.gms.tasks.t tVar = this.f19923b;
                onSuccessListener = tVar.f19926c;
                if (onSuccessListener != null) {
                    onSuccessListener2 = tVar.f19926c;
                    onSuccessListener2.onSuccess(this.f19922a.getResult());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
