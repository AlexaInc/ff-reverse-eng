package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class l1 extends com.google.android.gms.common.api.GoogleApi implements h4.h1 {

    /* renamed from: l, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.g f24458l;

    /* renamed from: m, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0252a f24459m;

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f24460n;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        f24458l = gVar;
        h4.j1 j1Var = new h4.j1();
        f24459m = j1Var;
        f24460n = new com.google.android.gms.common.api.a("GamesConnect.API", j1Var, gVar);
    }

    l1(android.content.Context context, h4.f1 f1Var) {
        super(context, f24460n, f1Var, com.google.android.gms.common.api.GoogleApi.a.f15793c);
    }

    @Override // h4.h1
    public final com.google.android.gms.tasks.Task c(final com.google.android.gms.internal.games_v2.zzy zzyVar, boolean z9) {
        x3.AbstractC3433p a9 = x3.AbstractC3433p.a().b(new x3.InterfaceC3429l() { // from class: h4.i1
            @Override // x3.InterfaceC3429l
            public final void a(java.lang.Object obj, java.lang.Object obj2) {
                ((h4.C2037d) ((h4.m1) obj).D()).M1(new h4.k1(h4.l1.this, (com.google.android.gms.tasks.TaskCompletionSource) obj2), zzyVar);
            }
        }).e(6737).c(z9).a();
        return z9 ? l(a9) : i(a9);
    }
}
