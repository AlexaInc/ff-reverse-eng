package com.google.android.play.agesignals;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import m4.AbstractRunnableC2176e;
import m4.C2175d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class l extends AbstractRunnableC2176e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18132b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ f f18133c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ p f18134d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l(p pVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, f fVar) {
        super(taskCompletionSource);
        this.f18132b = taskCompletionSource2;
        this.f18133c = fVar;
        Objects.requireNonNull(pVar);
        this.f18134d = pVar;
    }

    @Override // m4.AbstractRunnableC2176e
    public final void a(Exception exc) {
        if (exc instanceof m4.p) {
            super.a(new c(-5));
        } else {
            super.a(exc);
        }
    }

    @Override // m4.AbstractRunnableC2176e
    protected final void b() {
        C2175d c2175d;
        Context context;
        try {
            p pVar = this.f18134d;
            Q4.b bVar = (Q4.b) pVar.f18148c.e();
            context = pVar.f18147b;
            bVar.T(context.getPackageName(), p.b(), new o(pVar, this.f18132b));
        } catch (RemoteException e5) {
            f fVar = this.f18133c;
            c2175d = p.f18145d;
            c2175d.b(e5, "checkAgeSignals(%s)", fVar);
            this.f18132b.d(new c(-100));
        }
    }
}
