package B3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d extends com.google.android.gms.common.api.GoogleApi implements z3.o {

    /* renamed from: l, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.g f126l;

    /* renamed from: m, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0252a f127m;

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f128n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f129o = 0;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        f126l = gVar;
        B3.c cVar = new B3.c();
        f127m = cVar;
        f128n = new com.google.android.gms.common.api.a("ClientTelemetry.API", cVar, gVar);
    }

    public d(android.content.Context context, z3.p pVar) {
        super(context, f128n, pVar, com.google.android.gms.common.api.GoogleApi.a.f15793c);
    }

    @Override // z3.o
    public final com.google.android.gms.tasks.Task b(final com.google.android.gms.common.internal.TelemetryData telemetryData) {
        x3.AbstractC3433p.a a9 = x3.AbstractC3433p.a();
        a9.d(d4.d.f23314a);
        a9.c(false);
        a9.b(new x3.InterfaceC3429l() { // from class: B3.b
            @Override // x3.InterfaceC3429l
            public final void a(java.lang.Object obj, java.lang.Object obj2) {
                int i9 = B3.d.f129o;
                ((B3.a) ((B3.e) obj).D()).M1(com.google.android.gms.common.internal.TelemetryData.this);
                ((com.google.android.gms.tasks.TaskCompletionSource) obj2).c(null);
            }
        });
        return i(a9.a());
    }
}
