package com.google.android.gms.common.api.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a extends com.google.android.gms.common.api.internal.BasePendingResult implements x3.InterfaceC3421d {

    /* renamed from: n, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.c f15834n;

    /* renamed from: o, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f15835o;

    protected a(com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.c cVar) {
        super((com.google.android.gms.common.api.c) z3.AbstractC3519k.m(cVar, "GoogleApiClient must not be null"));
        z3.AbstractC3519k.m(aVar, "Api must not be null");
        this.f15834n = aVar.b();
        this.f15835o = aVar;
    }

    private void q(android.os.RemoteException remoteException) {
        a(new com.google.android.gms.common.api.Status(8, remoteException.getLocalizedMessage(), (android.app.PendingIntent) null));
    }

    @Override // x3.InterfaceC3421d
    public final void a(com.google.android.gms.common.api.Status status) {
        z3.AbstractC3519k.b(!status.N2(), "Failed result must not be success");
        w3.i e9 = e(status);
        h(e9);
        o(e9);
    }

    protected abstract void n(com.google.android.gms.common.api.a.b bVar);

    public final void p(com.google.android.gms.common.api.a.b bVar) {
        try {
            n(bVar);
        } catch (android.os.DeadObjectException e9) {
            q(e9);
            throw e9;
        } catch (android.os.RemoteException e10) {
            q(e10);
        }
    }

    protected void o(w3.i iVar) {
    }
}
