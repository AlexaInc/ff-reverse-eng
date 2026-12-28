package b3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class u implements b3.t {

    /* renamed from: e, reason: collision with root package name */
    private static volatile b3.v f12021e;

    /* renamed from: a, reason: collision with root package name */
    private final l3.InterfaceC2712a f12022a;

    /* renamed from: b, reason: collision with root package name */
    private final l3.InterfaceC2712a f12023b;

    /* renamed from: c, reason: collision with root package name */
    private final h3.e f12024c;

    /* renamed from: d, reason: collision with root package name */
    private final i3.r f12025d;

    u(l3.InterfaceC2712a interfaceC2712a, l3.InterfaceC2712a interfaceC2712a2, h3.e eVar, i3.r rVar, i3.v vVar) {
        this.f12022a = interfaceC2712a;
        this.f12023b = interfaceC2712a2;
        this.f12024c = eVar;
        this.f12025d = rVar;
        vVar.c();
    }

    private b3.i b(b3.o oVar) {
        b3.i.a g9 = b3.i.a().i(this.f12022a.a()).o(this.f12023b.a()).n(oVar.g()).h(new b3.h(oVar.b(), oVar.d())).g(oVar.c().a());
        if (oVar.c().e() != null && oVar.c().e().a() != null) {
            g9.l(oVar.c().e().a());
        }
        oVar.c().b();
        return g9.d();
    }

    public static b3.u c() {
        b3.v vVar = f12021e;
        if (vVar != null) {
            return vVar.b();
        }
        throw new java.lang.IllegalStateException("Not initialized!");
    }

    private static java.util.Set d(b3.f fVar) {
        return fVar instanceof b3.g ? j$.util.DesugarCollections.unmodifiableSet(((b3.g) fVar).a()) : java.util.Collections.singleton(Z2.c.b("proto"));
    }

    public static void f(android.content.Context context) {
        if (f12021e == null) {
            synchronized (b3.u.class) {
                try {
                    if (f12021e == null) {
                        f12021e = b3.AbstractC0898e.a().a(context).build();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // b3.t
    public void a(b3.o oVar, Z2.j jVar) {
        this.f12024c.a(oVar.f().f(oVar.c().d()), b(oVar), jVar);
    }

    public i3.r e() {
        return this.f12025d;
    }

    public com.google.android.datatransport.TransportFactory g(b3.f fVar) {
        return new b3.q(d(fVar), b3.p.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
