package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class t implements w {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f16841a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f16842b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnSuccessListener f16843c;

    public t(Executor executor, OnSuccessListener onSuccessListener) {
        this.f16841a = executor;
        this.f16843c = onSuccessListener;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        synchronized (this.f16842b) {
            this.f16843c = null;
        }
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(Task task) {
        if (task.isSuccessful()) {
            synchronized (this.f16842b) {
                try {
                    if (this.f16843c == null) {
                        return;
                    }
                    this.f16841a.execute(new s(this, task));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
