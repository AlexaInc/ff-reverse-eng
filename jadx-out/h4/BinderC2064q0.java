package h4;

/* renamed from: h4.q0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class BinderC2064q0 extends h4.AbstractBinderC2069t0 {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.TaskCompletionSource f24468g;

    BinderC2064q0(h4.C2065r0 c2065r0, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f24468g = taskCompletionSource;
    }

    @Override // h4.InterfaceC2047i
    public final void W0(com.google.android.gms.common.api.Status status) {
        this.f24468g.b(new w3.C3360a(status));
    }

    @Override // h4.InterfaceC2047i
    public final void w(com.google.android.gms.internal.games_v2.zzau zzauVar) {
        this.f24468g.c(T3.k.b(zzauVar));
    }
}
