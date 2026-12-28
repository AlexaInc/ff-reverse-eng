package b3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class s implements Z2.i {

    /* renamed from: a, reason: collision with root package name */
    private final b3.p f12016a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f12017b;

    /* renamed from: c, reason: collision with root package name */
    private final Z2.c f12018c;

    /* renamed from: d, reason: collision with root package name */
    private final Z2.h f12019d;

    /* renamed from: e, reason: collision with root package name */
    private final b3.t f12020e;

    s(b3.p pVar, java.lang.String str, Z2.c cVar, Z2.h hVar, b3.t tVar) {
        this.f12016a = pVar;
        this.f12017b = str;
        this.f12018c = cVar;
        this.f12019d = hVar;
        this.f12020e = tVar;
    }

    public static /* synthetic */ void c(java.lang.Exception exc) {
    }

    @Override // Z2.i
    public void a(Z2.d dVar) {
        b(dVar, new Z2.j() { // from class: b3.r
            @Override // Z2.j
            public final void a(java.lang.Exception exc) {
                b3.s.c(exc);
            }
        });
    }

    @Override // Z2.i
    public void b(Z2.d dVar, Z2.j jVar) {
        this.f12020e.a(b3.o.a().e(this.f12016a).c(dVar).f(this.f12017b).d(this.f12019d).b(this.f12018c).a(), jVar);
    }

    b3.p d() {
        return this.f12016a;
    }
}
