package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task f16839a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f16840b;

    s(t tVar, Task task) {
        this.f16839a = task;
        this.f16840b = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnSuccessListener onSuccessListener;
        OnSuccessListener onSuccessListener2;
        obj = this.f16840b.f16842b;
        synchronized (obj) {
            try {
                t tVar = this.f16840b;
                onSuccessListener = tVar.f16843c;
                if (onSuccessListener != null) {
                    onSuccessListener2 = tVar.f16843c;
                    onSuccessListener2.onSuccess(this.f16839a.getResult());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
