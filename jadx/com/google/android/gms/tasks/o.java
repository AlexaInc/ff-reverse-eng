package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task f16829a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ p f16830b;

    o(p pVar, Task task) {
        this.f16829a = task;
        this.f16830b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnCompleteListener onCompleteListener;
        OnCompleteListener onCompleteListener2;
        obj = this.f16830b.f16832b;
        synchronized (obj) {
            try {
                p pVar = this.f16830b;
                onCompleteListener = pVar.f16833c;
                if (onCompleteListener != null) {
                    onCompleteListener2 = pVar.f16833c;
                    onCompleteListener2.onComplete(this.f16829a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
