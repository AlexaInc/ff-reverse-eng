package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class n implements w {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f16826a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f16827b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnCanceledListener f16828c;

    public n(Executor executor, OnCanceledListener onCanceledListener) {
        this.f16826a = executor;
        this.f16828c = onCanceledListener;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        synchronized (this.f16827b) {
            this.f16828c = null;
        }
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(Task task) {
        if (task.isCanceled()) {
            synchronized (this.f16827b) {
                try {
                    if (this.f16828c == null) {
                        return;
                    }
                    this.f16826a.execute(new m(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
