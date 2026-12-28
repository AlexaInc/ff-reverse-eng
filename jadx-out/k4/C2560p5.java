package k4;

/* renamed from: k4.p5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2560p5 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final k4.C2560p5 f27127a = new k4.C2560p5();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f27128b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f27129c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f27130d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f27131e;

    /* renamed from: f, reason: collision with root package name */
    private static final G5.c f27132f;

    static {
        G5.c.b a9 = G5.c.a("xMin");
        k4.J0 j02 = new k4.J0();
        j02.a(1);
        f27128b = a9.b(j02.b()).a();
        G5.c.b a10 = G5.c.a("yMin");
        k4.J0 j03 = new k4.J0();
        j03.a(2);
        f27129c = a10.b(j03.b()).a();
        G5.c.b a11 = G5.c.a("xMax");
        k4.J0 j04 = new k4.J0();
        j04.a(3);
        f27130d = a11.b(j04.b()).a();
        G5.c.b a12 = G5.c.a("yMax");
        k4.J0 j05 = new k4.J0();
        j05.a(4);
        f27131e = a12.b(j05.b()).a();
        G5.c.b a13 = G5.c.a("confidenceScore");
        k4.J0 j06 = new k4.J0();
        j06.a(5);
        f27132f = a13.b(j06.b()).a();
    }

    private C2560p5() {
    }

    @Override // G5.d
    public final /* bridge */ /* synthetic */ void a(java.lang.Object obj, java.lang.Object obj2) {
        k4.AbstractC2661y8 abstractC2661y8 = (k4.AbstractC2661y8) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f27128b, abstractC2661y8.c());
        eVar.a(f27129c, abstractC2661y8.e());
        eVar.a(f27130d, abstractC2661y8.b());
        eVar.a(f27131e, abstractC2661y8.d());
        eVar.a(f27132f, abstractC2661y8.a());
    }
}
