package com.google.android.play.agesignals;

import Q4.a;
import android.app.Activity;
import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.agesignals.b;
import j$.util.Objects;
import m4.C2175d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class n extends a.AbstractBinderC0040a {

    /* renamed from: g, reason: collision with root package name */
    final C2175d f18138g;

    /* renamed from: h, reason: collision with root package name */
    final TaskCompletionSource f18139h;

    /* renamed from: i, reason: collision with root package name */
    final Activity f18140i;

    /* renamed from: j, reason: collision with root package name */
    final /* synthetic */ p f18141j;

    n(p pVar, TaskCompletionSource taskCompletionSource, Activity activity) {
        Objects.requireNonNull(pVar);
        this.f18141j = pVar;
        this.f18138g = new C2175d("OnAgeSignalsAccessCallback");
        this.f18139h = taskCompletionSource;
        this.f18140i = activity;
    }

    @Override // Q4.a
    public final void S(Bundle bundle) {
        PendingIntent pendingIntent;
        Object parcelable;
        C2175d c2175d = this.f18138g;
        c2175d.c("onCompleteRequestAgeSignalsAccess", new Object[0]);
        p pVar = this.f18141j;
        m4.o oVar = pVar.f18148c;
        TaskCompletionSource taskCompletionSource = this.f18139h;
        oVar.u(taskCompletionSource);
        if (!bundle.containsKey("age.sharing.consent.intent")) {
            pendingIntent = null;
        } else if (Build.VERSION.SDK_INT >= 33) {
            parcelable = bundle.getParcelable("age.sharing.consent.intent", PendingIntent.class);
            pendingIntent = (PendingIntent) parcelable;
        } else {
            pendingIntent = (PendingIntent) bundle.getParcelable("age.sharing.consent.intent");
        }
        if (pendingIntent != null) {
            c2175d.c("In-app age sharing consent", new Object[0]);
            p.g(pVar, pendingIntent, this.f18140i, taskCompletionSource);
        } else {
            b.a b5 = b.b();
            b5.b(bundle.containsKey("age.signals.status") ? Integer.valueOf(bundle.getInt("age.signals.status")) : null);
            taskCompletionSource.e(b5.a());
        }
    }

    @Override // Q4.a
    public final void h(Bundle bundle) {
        m4.o oVar = this.f18141j.f18148c;
        TaskCompletionSource taskCompletionSource = this.f18139h;
        oVar.u(taskCompletionSource);
        int i5 = bundle.getInt("error.code");
        this.f18138g.a("onError(%d)", Integer.valueOf(i5));
        taskCompletionSource.d(new c(i5));
    }
}
