package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import w3.i;
import x3.InterfaceC2477d;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a extends BasePendingResult implements InterfaceC2477d {

    /* renamed from: n, reason: collision with root package name */
    private final a.c f12751n;

    /* renamed from: o, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f12752o;

    protected a(com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.c cVar) {
        super((com.google.android.gms.common.api.c) AbstractC2546k.m(cVar, "GoogleApiClient must not be null"));
        AbstractC2546k.m(aVar, "Api must not be null");
        this.f12751n = aVar.b();
        this.f12752o = aVar;
    }

    private void q(RemoteException remoteException) {
        a(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    @Override // x3.InterfaceC2477d
    public final void a(Status status) {
        AbstractC2546k.b(!status.N2(), "Failed result must not be success");
        i e5 = e(status);
        h(e5);
        o(e5);
    }

    protected abstract void n(a.b bVar);

    public final void p(a.b bVar) {
        try {
            n(bVar);
        } catch (DeadObjectException e5) {
            q(e5);
            throw e5;
        } catch (RemoteException e6) {
            q(e6);
        }
    }

    protected void o(i iVar) {
    }
}
