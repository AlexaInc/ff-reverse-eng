package com.google.firebase.installations;

/* loaded from: /home/user/ff_apk/classes3.dex */
class e implements com.google.firebase.installations.h {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.installations.i f22258a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.TaskCompletionSource f22259b;

    public e(com.google.firebase.installations.i iVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f22258a = iVar;
        this.f22259b = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(java.lang.Exception exc) {
        this.f22259b.d(exc);
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(N5.d dVar) {
        if (!dVar.k() || this.f22258a.f(dVar)) {
            return false;
        }
        this.f22259b.c(com.google.firebase.installations.g.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
        return true;
    }
}
