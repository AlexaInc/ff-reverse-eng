package h4;

/* renamed from: h4.r0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2065r0 extends com.google.android.gms.common.api.GoogleApi implements T3.l {

    /* renamed from: m, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.g f24472m;

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0252a f24473n;

    /* renamed from: o, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f24474o;

    /* renamed from: l, reason: collision with root package name */
    private final h4.InterfaceC2068t f24475l;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        f24472m = gVar;
        h4.C2062p0 c2062p0 = new h4.C2062p0();
        f24473n = c2062p0;
        f24474o = new com.google.android.gms.common.api.a("Recall.API", c2062p0, gVar);
    }

    public C2065r0(android.content.Context context, h4.InterfaceC2068t interfaceC2068t) {
        super(context, f24474o, com.google.android.gms.common.api.a.d.f15816q, com.google.android.gms.common.api.GoogleApi.a.f15793c);
        this.f24475l = interfaceC2068t;
    }

    @Override // T3.l
    public final com.google.android.gms.tasks.Task d() {
        final x3.AbstractC3433p a9 = x3.AbstractC3433p.a().e(6742).c(false).d(T3.m.f4352e).b(new x3.InterfaceC3429l() { // from class: h4.n0
            @Override // x3.InterfaceC3429l
            public final void a(java.lang.Object obj, java.lang.Object obj2) {
                ((h4.InterfaceC2053l) ((h4.C2071u0) obj).D()).C1(new h4.BinderC2064q0(h4.C2065r0.this, (com.google.android.gms.tasks.TaskCompletionSource) obj2), "unusedServerClientId");
            }
        }).a();
        return this.f24475l.zza().onSuccessTask(new com.google.android.gms.tasks.SuccessContinuation() { // from class: h4.o0
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final com.google.android.gms.tasks.Task a(java.lang.Object obj) {
                return h4.C2065r0.this.j(a9);
            }
        });
    }
}
