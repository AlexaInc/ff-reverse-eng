package k4;

import G5.c;

/* renamed from: k4.k3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1803k3 implements G5.d {

    /* renamed from: a, reason: collision with root package name */
    static final C1803k3 f20439a = new C1803k3();

    /* renamed from: b, reason: collision with root package name */
    private static final G5.c f20440b;

    /* renamed from: c, reason: collision with root package name */
    private static final G5.c f20441c;

    /* renamed from: d, reason: collision with root package name */
    private static final G5.c f20442d;

    /* renamed from: e, reason: collision with root package name */
    private static final G5.c f20443e;

    /* renamed from: f, reason: collision with root package name */
    private static final G5.c f20444f;

    /* renamed from: g, reason: collision with root package name */
    private static final G5.c f20445g;

    static {
        c.b a5 = G5.c.a("maxMs");
        J0 j02 = new J0();
        j02.a(1);
        f20440b = a5.b(j02.b()).a();
        c.b a6 = G5.c.a("minMs");
        J0 j03 = new J0();
        j03.a(2);
        f20441c = a6.b(j03.b()).a();
        c.b a7 = G5.c.a("avgMs");
        J0 j04 = new J0();
        j04.a(3);
        f20442d = a7.b(j04.b()).a();
        c.b a8 = G5.c.a("firstQuartileMs");
        J0 j05 = new J0();
        j05.a(4);
        f20443e = a8.b(j05.b()).a();
        c.b a9 = G5.c.a("medianMs");
        J0 j06 = new J0();
        j06.a(5);
        f20444f = a9.b(j06.b()).a();
        c.b a10 = G5.c.a("thirdQuartileMs");
        J0 j07 = new J0();
        j07.a(6);
        f20445g = a10.b(j07.b()).a();
    }

    private C1803k3() {
    }

    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        C1839n6 c1839n6 = (C1839n6) obj;
        G5.e eVar = (G5.e) obj2;
        eVar.a(f20440b, c1839n6.c());
        eVar.a(f20441c, c1839n6.e());
        eVar.a(f20442d, c1839n6.a());
        eVar.a(f20443e, c1839n6.b());
        eVar.a(f20444f, c1839n6.d());
        eVar.a(f20445g, c1839n6.f());
    }
}
