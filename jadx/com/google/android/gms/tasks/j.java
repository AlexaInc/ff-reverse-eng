package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class j implements w {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f16817a;

    /* renamed from: b, reason: collision with root package name */
    private final Continuation f16818b;

    /* renamed from: c, reason: collision with root package name */
    private final C f16819c;

    public j(Executor executor, Continuation continuation, C c5) {
        this.f16817a = executor;
        this.f16818b = continuation;
        this.f16819c = c5;
    }

    @Override // com.google.android.gms.tasks.w
    public final void a() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.w
    public final void b(Task task) {
        this.f16817a.execute(new i(this, task));
    }
}
