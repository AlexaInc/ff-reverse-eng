package k4;

import G5.c;

/* renamed from: k4.p5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1860p5 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final C1860p5 f20489a = new C1860p5();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f20490b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f20491c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f20492d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f20493e;

    /* renamed from: f, reason: collision with root package name */
    private static final G5.c f20494f;

    static {
        c.b a5 = G5.c.a("xMin");
        J0 j02 = new J0();
        j02.a(1);
        f20490b = a5.b(j02.b()).a();
        c.b a6 = G5.c.a("yMin");
        J0 j03 = new J0();
        j03.a(2);
        f20491c = a6.b(j03.b()).a();
        c.b a7 = G5.c.a("xMax");
        J0 j04 = new J0();
        j04.a(3);
        f20492d = a7.b(j04.b()).a();
        c.b a8 = G5.c.a("yMax");
        J0 j05 = new J0();
        j05.a(4);
        f20493e = a8.b(j05.b()).a();
        c.b a9 = G5.c.a("confidenceScore");
        J0 j06 = new J0();
        j06.a(5);
        f20494f = a9.b(j06.b()).a();
    }

    private C1860p5() {
    }

    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        AbstractC1961y8 abstractC1961y8 = (AbstractC1961y8) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f20490b, abstractC1961y8.c());
        eVar.a(f20491c, abstractC1961y8.e());
        eVar.a(f20492d, abstractC1961y8.b());
        eVar.a(f20493e, abstractC1961y8.d());
        eVar.a(f20494f, abstractC1961y8.a());
    }
}
