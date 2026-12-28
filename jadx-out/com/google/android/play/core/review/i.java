package com.google.android.play.core.review;

/* loaded from: /home/user/ff_apk/classes.dex */
final class i extends com.google.android.play.core.review.h {

    /* renamed from: j, reason: collision with root package name */
    final java.lang.String f21308j;

    i(com.google.android.play.core.review.j jVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, java.lang.String str) {
        super(jVar, new T4.i("OnRequestInstallCallback"), taskCompletionSource);
        this.f21308j = str;
    }

    @Override // com.google.android.play.core.review.h, T4.h
    public final void N0(android.os.Bundle bundle) {
        super.N0(bundle);
        this.f21306h.e(new com.google.android.play.core.review.zza((android.app.PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
