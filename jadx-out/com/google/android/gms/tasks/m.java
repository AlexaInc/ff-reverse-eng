package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class m implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.n f19908a;

    m(com.google.android.gms.tasks.n nVar) {
        this.f19908a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Object obj;
        com.google.android.gms.tasks.OnCanceledListener onCanceledListener;
        com.google.android.gms.tasks.OnCanceledListener onCanceledListener2;
        obj = this.f19908a.f19910b;
        synchronized (obj) {
            try {
                com.google.android.gms.tasks.n nVar = this.f19908a;
                onCanceledListener = nVar.f19911c;
                if (onCanceledListener != null) {
                    onCanceledListener2 = nVar.f19911c;
                    onCanceledListener2.onCanceled();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
