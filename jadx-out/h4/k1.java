package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class k1 extends h4.b1 {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.TaskCompletionSource f24456g;

    k1(h4.l1 l1Var, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f24456g = taskCompletionSource;
    }

    @Override // h4.InterfaceC2035c
    public final void v1(com.google.android.gms.common.api.Status status, com.google.android.gms.internal.games_v2.zzaa zzaaVar) {
        if (zzaaVar == null) {
            this.f24456g.b(new w3.C3360a(status));
        } else {
            this.f24456g.c(zzaaVar);
        }
    }
}
