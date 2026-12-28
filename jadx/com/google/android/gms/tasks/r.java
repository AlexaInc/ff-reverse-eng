package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class r implements w {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f16836a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f16837b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnFailureListener f16838c;

    public r(Executor executor, OnFailureListener onFailureListener) {
        this.f16836a = executor;
        this.f16838c = onFailureListener;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        synchronized (this.f16837b) {
            this.f16838c = null;
        }
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(Task task) {
        if (task.isSuccessful() || task.isCanceled()) {
            return;
        }
        synchronized (this.f16837b) {
            try {
                if (this.f16838c == null) {
                    return;
                }
                this.f16836a.execute(new q(this, task));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
