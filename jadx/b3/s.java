package b3;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class s implements Z2.i {

    /* renamed from: a, reason: collision with root package name */
    private final p f9050a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9051b;

    /* renamed from: c, reason: collision with root package name */
    private final Z2.c f9052c;

    /* renamed from: d, reason: collision with root package name */
    private final Z2.h f9053d;

    /* renamed from: e, reason: collision with root package name */
    private final t f9054e;

    s(p pVar, String str, Z2.c cVar, Z2.h hVar, t tVar) {
        this.f9050a = pVar;
        this.f9051b = str;
        this.f9052c = cVar;
        this.f9053d = hVar;
        this.f9054e = tVar;
    }

    public static /* synthetic */ void c(Exception exc) {
    }

    @Override // Z2.i
    public void a(Z2.d dVar) {
        b(dVar, new Z2.j() { // from class: b3.r
            @Override // Z2.j
            public final void a(Exception exc) {
                s.c(exc);
            }
        });
    }

    @Override // Z2.i
    public void b(Z2.d dVar, Z2.j jVar) {
        this.f9054e.a(o.a().e(this.f9050a).c(dVar).f(this.f9051b).d(this.f9053d).b(this.f9052c).a(), jVar);
    }

    p d() {
        return this.f9050a;
    }
}
