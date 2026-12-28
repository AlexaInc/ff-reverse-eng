package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f16825a;

    m(n nVar) {
        this.f16825a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnCanceledListener onCanceledListener;
        OnCanceledListener onCanceledListener2;
        obj = this.f16825a.f16827b;
        synchronized (obj) {
            try {
                n nVar = this.f16825a;
                onCanceledListener = nVar.f16828c;
                if (onCanceledListener != null) {
                    onCanceledListener2 = nVar.f16828c;
                    onCanceledListener2.onCanceled();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
