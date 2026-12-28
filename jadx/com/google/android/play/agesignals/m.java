package com.google.android.play.agesignals;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import m4.AbstractRunnableC2176e;
import m4.C2175d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class m extends AbstractRunnableC2176e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18135b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ a f18136c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ p f18137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(p pVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, a aVar) {
        super(taskCompletionSource);
        this.f18135b = taskCompletionSource2;
        this.f18136c = aVar;
        Objects.requireNonNull(pVar);
        this.f18137d = pVar;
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
            p pVar = this.f18137d;
            Q4.b bVar = (Q4.b) pVar.f18148c.e();
            context = pVar.f18147b;
            bVar.r1(context.getPackageName(), p.b(), new n(pVar, this.f18135b, this.f18136c.a()));
        } catch (RemoteException e5) {
            c2175d = p.f18145d;
            c2175d.b(e5, "requestAgeSignalsAccess failed.", new Object[0]);
            this.f18135b.d(new c(-100));
        }
    }
}
