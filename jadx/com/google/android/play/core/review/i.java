package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class i extends h {

    /* renamed from: j, reason: collision with root package name */
    final String f18225j;

    i(j jVar, TaskCompletionSource taskCompletionSource, String str) {
        super(jVar, new T4.i("OnRequestInstallCallback"), taskCompletionSource);
        this.f18225j = str;
    }

    @Override // com.google.android.play.core.review.h, T4.h
    public final void N0(Bundle bundle) {
        super.N0(bundle);
        this.f18223h.e(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
