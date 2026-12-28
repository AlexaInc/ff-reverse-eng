package com.google.android.play.core.review;

import T4.t;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class h extends T4.g {

    /* renamed from: g, reason: collision with root package name */
    final T4.i f18222g;

    /* renamed from: h, reason: collision with root package name */
    final TaskCompletionSource f18223h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ j f18224i;

    h(j jVar, T4.i iVar, TaskCompletionSource taskCompletionSource) {
        this.f18224i = jVar;
        this.f18222g = iVar;
        this.f18223h = taskCompletionSource;
    }

    @Override // T4.h
    public void N0(Bundle bundle) {
        t tVar = this.f18224i.f18227a;
        if (tVar != null) {
            tVar.r(this.f18223h);
        }
        this.f18222g.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
