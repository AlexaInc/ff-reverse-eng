package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class D implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C f16798a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Callable f16799b;

    D(C c5, Callable callable) {
        this.f16798a = c5;
        this.f16799b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f16798a.b(this.f16799b.call());
        } catch (Exception e5) {
            this.f16798a.a(e5);
        } catch (Throwable th) {
            this.f16798a.a(new RuntimeException(th));
        }
    }
}
