package com.google.firebase.installations;

/* loaded from: /home/user/ff_apk/classes3.dex */
class f implements com.google.firebase.installations.h {

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.tasks.TaskCompletionSource f22260a;

    public f(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f22260a = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(java.lang.Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(N5.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f22260a.e(dVar.d());
        return true;
    }
}
