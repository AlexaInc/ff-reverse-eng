package h3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c implements h3.e {

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.logging.Logger f24336f = java.util.logging.Logger.getLogger(b3.u.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private final i3.x f24337a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.Executor f24338b;

    /* renamed from: c, reason: collision with root package name */
    private final c3.e f24339c;

    /* renamed from: d, reason: collision with root package name */
    private final j3.InterfaceC2308d f24340d;

    /* renamed from: e, reason: collision with root package name */
    private final k3.InterfaceC2386b f24341e;

    public c(java.util.concurrent.Executor executor, c3.e eVar, i3.x xVar, j3.InterfaceC2308d interfaceC2308d, k3.InterfaceC2386b interfaceC2386b) {
        this.f24338b = executor;
        this.f24339c = eVar;
        this.f24337a = xVar;
        this.f24340d = interfaceC2308d;
        this.f24341e = interfaceC2386b;
    }

    public static /* synthetic */ java.lang.Object b(h3.c cVar, b3.p pVar, b3.i iVar) {
        cVar.f24340d.P0(pVar, iVar);
        cVar.f24337a.a(pVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final h3.c cVar, final b3.p pVar, Z2.j jVar, b3.i iVar) {
        cVar.getClass();
        try {
            c3.m a9 = cVar.f24339c.a(pVar.b());
            if (a9 == null) {
                java.lang.String format = java.lang.String.format("Transport backend '%s' is not registered", pVar.b());
                f24336f.warning(format);
                jVar.a(new java.lang.IllegalArgumentException(format));
            } else {
                final b3.i b9 = a9.b(iVar);
                cVar.f24341e.d(new k3.InterfaceC2386b.a() { // from class: h3.b
                    @Override // k3.InterfaceC2386b.a
                    public final java.lang.Object i() {
                        return h3.c.b(h3.c.this, pVar, b9);
                    }
                });
                jVar.a(null);
            }
        } catch (java.lang.Exception e9) {
            f24336f.warning("Error scheduling event " + e9.getMessage());
            jVar.a(e9);
        }
    }

    @Override // h3.e
    public void a(final b3.p pVar, final b3.i iVar, final Z2.j jVar) {
        this.f24338b.execute(new java.lang.Runnable() { // from class: h3.a
            @Override // java.lang.Runnable
            public final void run() {
                h3.c.c(h3.c.this, pVar, jVar, iVar);
            }
        });
    }
}
