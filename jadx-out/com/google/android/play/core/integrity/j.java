package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_apk/classes.dex */
final class j extends V4.x {

    /* renamed from: g, reason: collision with root package name */
    private final V4.z f21274g = new V4.z("OnRequestIntegrityTokenCallback");

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.tasks.TaskCompletionSource f21275h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.integrity.k f21276i;

    j(com.google.android.play.core.integrity.k kVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f21276i = kVar;
        this.f21275h = taskCompletionSource;
    }

    @Override // V4.y
    public final void o0(android.os.Bundle bundle) {
        com.google.android.play.core.integrity.v vVar;
        java.lang.String str;
        this.f21276i.f21281e.v(this.f21275h);
        this.f21274g.c("onRequestIntegrityToken", new java.lang.Object[0]);
        vVar = this.f21276i.f21280d;
        w3.C3360a a9 = vVar.a(bundle);
        if (a9 != null) {
            this.f21275h.d(a9);
            return;
        }
        java.lang.String string = bundle.getString("token");
        if (string == null) {
            this.f21275h.d(new com.google.android.play.core.integrity.C1805a(-100, null));
            return;
        }
        long j9 = bundle.getLong("request.token.sid");
        str = this.f21276i.f21278b;
        com.google.android.play.core.integrity.i iVar = new com.google.android.play.core.integrity.i(this, str, j9);
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = this.f21275h;
        com.google.android.play.core.integrity.C1806b c1806b = new com.google.android.play.core.integrity.C1806b();
        c1806b.b(string);
        c1806b.a(iVar);
        taskCompletionSource.e(c1806b.c());
    }
}
