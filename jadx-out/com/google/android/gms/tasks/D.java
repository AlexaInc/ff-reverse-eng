package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class D implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.C f19881a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ java.util.concurrent.Callable f19882b;

    D(com.google.android.gms.tasks.C c9, java.util.concurrent.Callable callable) {
        this.f19881a = c9;
        this.f19882b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f19881a.b(this.f19882b.call());
        } catch (java.lang.Exception e9) {
            this.f19881a.a(e9);
        } catch (java.lang.Throwable th) {
            this.f19881a.a(new java.lang.RuntimeException(th));
        }
    }
}
