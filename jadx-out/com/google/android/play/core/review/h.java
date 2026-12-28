package com.google.android.play.core.review;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class h extends T4.g {

    /* renamed from: g, reason: collision with root package name */
    final T4.i f21305g;

    /* renamed from: h, reason: collision with root package name */
    final com.google.android.gms.tasks.TaskCompletionSource f21306h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.review.j f21307i;

    h(com.google.android.play.core.review.j jVar, T4.i iVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f21307i = jVar;
        this.f21305g = iVar;
        this.f21306h = taskCompletionSource;
    }

    @Override // T4.h
    public void N0(android.os.Bundle bundle) {
        T4.t tVar = this.f21307i.f21310a;
        if (tVar != null) {
            tVar.r(this.f21306h);
        }
        this.f21305g.d("onGetLaunchReviewFlowInfo", new java.lang.Object[0]);
    }
}
