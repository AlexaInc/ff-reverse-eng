package com.google.android.play.agesignals;

import Q4.c;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import m4.C2175d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class o extends c.a {

    /* renamed from: g, reason: collision with root package name */
    final C2175d f18142g;

    /* renamed from: h, reason: collision with root package name */
    final TaskCompletionSource f18143h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ p f18144i;

    o(p pVar, TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(pVar);
        this.f18144i = pVar;
        this.f18142g = new C2175d("OnCheckAgeSignalsCallback");
        this.f18143h = taskCompletionSource;
    }

    @Override // Q4.c
    public final void b0(Bundle bundle) {
        m4.o oVar = this.f18144i.f18148c;
        TaskCompletionSource taskCompletionSource = this.f18143h;
        oVar.u(taskCompletionSource);
        this.f18142g.c("onCompleteCheckAgeSignals", new Object[0]);
        taskCompletionSource.e(g.h(bundle));
    }

    @Override // Q4.c
    public final void h(Bundle bundle) {
        m4.o oVar = this.f18144i.f18148c;
        TaskCompletionSource taskCompletionSource = this.f18143h;
        oVar.u(taskCompletionSource);
        int i5 = bundle.getInt("error.code");
        this.f18142g.a("onError(%d)", Integer.valueOf(i5));
        taskCompletionSource.d(new c(i5));
    }
}
