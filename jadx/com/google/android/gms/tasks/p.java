package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class p implements w {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f16831a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f16832b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnCompleteListener f16833c;

    public p(Executor executor, OnCompleteListener onCompleteListener) {
        this.f16831a = executor;
        this.f16833c = onCompleteListener;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        synchronized (this.f16832b) {
            this.f16833c = null;
        }
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(Task task) {
        synchronized (this.f16832b) {
            try {
                if (this.f16833c == null) {
                    return;
                }
                this.f16831a.execute(new o(this, task));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
