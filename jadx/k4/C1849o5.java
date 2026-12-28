package k4;

import G5.c;

/* renamed from: k4.o5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1849o5 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final C1849o5 f20478a = new C1849o5();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f20479b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f20480c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f20481d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f20482e;

    /* renamed from: f, reason: collision with root package name */
    private static final G5.c f20483f;

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f20484g;

    static {
        c.b a5 = G5.c.a("appName");
        J0 j02 = new J0();
        j02.a(1);
        f20479b = a5.b(j02.b()).a();
        c.b a6 = G5.c.a("sessionId");
        J0 j03 = new J0();
        j03.a(2);
        f20480c = a6.b(j03.b()).a();
        c.b a7 = G5.c.a("startZoomLevel");
        J0 j04 = new J0();
        j04.a(3);
        f20481d = a7.b(j04.b()).a();
        c.b a8 = G5.c.a("endZoomLevel");
        J0 j05 = new J0();
        j05.a(4);
        f20482e = a8.b(j05.b()).a();
        c.b a9 = G5.c.a("durationMs");
        J0 j06 = new J0();
        j06.a(5);
        f20483f = a9.b(j06.b()).a();
        c.b a10 = G5.c.a("predictedArea");
        J0 j07 = new J0();
        j07.a(6);
        f20484g = a10.b(j07.b()).a();
    }

    private C1849o5() {
    }

    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        AbstractC1972z8 abstractC1972z8 = (AbstractC1972z8) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f20479b, abstractC1972z8.e());
        eVar.a(f20480c, abstractC1972z8.f());
        eVar.a(f20481d, abstractC1972z8.c());
        eVar.a(f20482e, abstractC1972z8.b());
        eVar.a(f20483f, abstractC1972z8.d());
        eVar.a(f20484g, abstractC1972z8.a());
    }
}
